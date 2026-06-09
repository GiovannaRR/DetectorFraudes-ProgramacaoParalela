import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // 1. Gerar Dados de Teste: 1.000 transações
        List<Transacao> transacoes = gerarTransacoes(1000);

        System.out.println("Inicio do Processamento");
        System.out.println("Total de transacoes a processar: " + transacoes.size());

        // 2. Processamento Sequencial
        System.out.println("\nProcessamento Sequencial");
        long inicioSeq = System.currentTimeMillis(); //salva o horario
        
        List<Transacao> suspeitasSeq = transacoes.stream()
                .filter(ValidadorFraude::ehSuspeita)
                .collect(Collectors.toList());
                
        long fimSeq = System.currentTimeMillis();
        System.out.println("Transacoes suspeitas encontradas: " + suspeitasSeq.size());
        System.out.println("Tempo Sequencial: " + (fimSeq - inicioSeq) + " ms");

        // 3. Processamento Paralelo
        System.out.println("\nProcessamento Paralelo");
        long inicioPar = System.currentTimeMillis();
        
        List<Transacao> suspeitasPar = transacoes.parallelStream()
                .filter(ValidadorFraude::ehSuspeita)
                .collect(Collectors.toList());
                
        long fimPar = System.currentTimeMillis();
        System.out.println("Transacoes suspeitas encontradas: " + suspeitasPar.size());
        System.out.println("Tempo Paralelo: " + (fimPar - inicioPar) + " ms");
        
        // Faz a comparação de tempo entre um e outro
        System.out.println("\nComparacao: Paralelo foi " + ((fimSeq - inicioSeq) - (fimPar - inicioPar)) + " ms mais rapido!");


        // Desafio extra (opcional)
        System.out.println("\nDesafio Extra");
        
        List<Transacao> listaNaoThreadSafe = new ArrayList<>();
        
        try {
            // Isso causará perda de dados ou ArrayIndexOutOfBoundsException
            transacoes.parallelStream()
                .filter(t -> t.getValor() > 5000 && t.getCpfCliente().startsWith("000"))// filtra apenas as suspeitas
                .forEach(t -> listaNaoThreadSafe.add(t)); // Várias threads tentam fazer isso ao mesmo tempo
            
            System.out.println("Tamanho da lista nao thread-safe (esperado " + suspeitasPar.size() + "): " + listaNaoThreadSafe.size());
            if (listaNaoThreadSafe.size() != suspeitasPar.size()) {
                System.out.println("A lista nao thread-safe perdeu elementos por concorrencia");
            }
        } catch (Exception e) {
            System.out.println("Erro de concorrência na lista não thread-safe: " + e.getMessage());
        }

        System.out.println("\nSolucao correta usando .collect():");
        List<Transacao> listaSegura = transacoes.parallelStream() 
                .filter(t -> t.getValor() > 5000 && t.getCpfCliente().startsWith("000"))
                .collect(Collectors.toList()); //cria listas temporárias para cada thread depois são combinados
        
        System.out.println("Tamanho da lista segura (esperado " + suspeitasPar.size() + "): " + listaSegura.size());
        System.out.println("o .collect() resolveu o problema de concorrencia com seguranca.");
    }

    private static List<Transacao> gerarTransacoes(int quantidade) {
        List<Transacao> lista = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < quantidade; i++) {
            String id = UUID.randomUUID().toString();
            // 10% de chance de ter valor > 5000 e 20% de chance de CPF começar com 000
            double valor = random.nextDouble() < 0.1 ? 5001 + random.nextInt(5000) : random.nextInt(4000);
            String cpf = random.nextDouble() < 0.2 ? "000" + (10000000 + random.nextInt(90000000)) : String.valueOf(10000000000L + (long)(random.nextDouble() * 89999999999L));
            
            lista.add(new Transacao(id, valor, cpf));
        }

        return lista;
    }
}


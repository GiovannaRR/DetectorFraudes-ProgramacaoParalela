# 🔍 Sistema de Detecção de Fraudes

Este é um projeto desenvolvido em Java para simular um sistema de detecção de fraudes em transações financeiras utilizando processamento sequencial e processamento paralelo com Streams da linguagem Java.

O objetivo é demonstrar os ganhos de desempenho obtidos com o uso de paralelismo e apresentar problemas de concorrência que podem ocorrer ao utilizar estruturas não thread-safe.

---

## 🚀 Funcionalidades

✅ Geração automática de 1.000 transações para testes.

✅ Identificação de transações suspeitas com base em regras de fraude.

✅ Processamento sequencial utilizando `stream()`.

✅ Processamento paralelo utilizando `parallelStream()`.

✅ Comparação de desempenho entre execução sequencial e paralela.

✅ Demonstração de problemas de concorrência em listas não thread-safe.

✅ Solução segura utilizando `collect(Collectors.toList())`.

---

## 🧠 Regra de Detecção de Fraude

Uma transação é considerada suspeita quando:

* O valor da transação é maior que R$ 5.000,00;
* O CPF do cliente inicia com `"000"`.

Além disso, cada análise simula um processamento pesado utilizando:

```java
Thread.sleep(20);
```

---

## 🧩 Estrutura do Projeto

```text
├── src/
│   ├── Main.java
│   ├── Transacao.java
│   └── ValidadorFraude.java
```

---

## 📋 Classes do Projeto

### Main

Classe responsável por:

* Gerar os dados de teste;
* Executar o processamento sequencial;
* Executar o processamento paralelo;
* Comparar os tempos de execução;
* Demonstrar problemas de concorrência;
* Exibir os resultados.

---

### Transacao

Representa uma transação financeira.

#### Atributos

| Atributo   | Descrição                        |
| ---------- | -------------------------------- |
| id         | Identificador único da transação |
| valor      | Valor da transação               |
| status     | Status atual da transação        |
| cpfCliente | CPF do cliente                   |

---

### ValidadorFraude

Classe responsável pela validação das transações.

#### Método

| Método                  | Descrição                                                |
| ----------------------- | -------------------------------------------------------- |
| ehSuspeita(Transacao t) | Verifica se uma transação atende aos critérios de fraude |

---

## ⚡ Processamento Paralelo

O projeto utiliza:

```java
parallelStream()
```

para distribuir o processamento entre múltiplas threads, reduzindo o tempo total de execução quando comparado ao processamento sequencial.

---

## ⚠️ Demonstração de Concorrência

O sistema demonstra um erro comum ao utilizar listas não thread-safe:

```java
List<Transacao> listaNaoThreadSafe = new ArrayList<>();
```

Quando múltiplas threads tentam adicionar elementos simultaneamente, podem ocorrer:

* Perda de dados;
* Resultados inconsistentes;
* Exceções de concorrência.

A solução correta utilizada no projeto é:

```java
.collect(Collectors.toList())
```

que realiza a coleta dos dados de forma segura em ambientes paralelos.

---

## ▶️ Exemplo de Saída

```text
Inicio do Processamento
Total de transacoes a processar: 1000

Processamento Sequencial
Transacoes suspeitas encontradas: 20
Tempo Sequencial: 20145 ms

Processamento Paralelo
Transacoes suspeitas encontradas: 20
Tempo Paralelo: 10412 ms

Comparacao: Paralelo foi 9733 ms mais rapido!
```

---

## 👨‍💻 Objetivo Acadêmico

Este projeto foi desenvolvido para demonstrar conceitos de:

* Programação Paralela;
* Concorrência;
* Streams em Java;
* Processamento de grandes volumes de dados;
* Problemas de thread safety e suas soluções.

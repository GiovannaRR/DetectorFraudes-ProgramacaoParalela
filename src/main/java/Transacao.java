public class Transacao {
    private String id;
    private double valor;
    private String status;
    private String CpfCliente;

    public Transacao(String id, double valor, String cpfCliente) {
        this.id = id;
        this.valor = valor;
        this.status = "PROCESSANDO";
        this.CpfCliente = cpfCliente;
    }

    public String getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCpfCliente() {
        return CpfCliente;
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "id='" + id + '\'' +
                ", valor=" + valor +
                ", status='" + status + '\'' +
                ", cpfCliente='" + CpfCliente + '\'' +
                '}';
    }
}

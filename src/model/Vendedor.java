package model;

/**
 * Classe que representa um Vendedor do sistema
 */
public class Vendedor extends Usuario {
    private double totalVendas;
    private int numeroVendas;
    
    public Vendedor(String nome, String cpf, String email, String senha) {
        super(nome, cpf, email, senha);
        this.totalVendas = 0.0;
        this.numeroVendas = 0;
    }
    
    public double getTotalVendas() {
        return totalVendas;
    }
    
    public int getNumeroVendas() {
        return numeroVendas;
    }
    
    /**
     * Registra uma nova venda
     */
    public void registrarVenda(double valor) {
        if (valor > 0) {
            totalVendas += valor;
            numeroVendas++;
        }
    }
    
    /**
     * Calcula o ticket médio do vendedor
     */
    public double calcularTicketMedio() {
        return numeroVendas > 0 ? totalVendas / numeroVendas : 0.0;
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               ", Total Vendas: R$ " + String.format("%.2f", totalVendas) +
               ", Número de Vendas: " + numeroVendas +
               ", Ticket Médio: R$ " + String.format("%.2f", calcularTicketMedio());
    }
}

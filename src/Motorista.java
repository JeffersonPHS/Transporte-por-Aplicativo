public abstract class Motorista {
 private String nome;
 private int valorCorrida;
 private double valorTotal;


 public Motorista(String nome, int valorCorrida, double valorTotal) {
     this.nome = nome;
     this.valorCorrida = valorCorrida;
     this.valorTotal = valorTotal;
 }

  public abstract double calcularPagamento();

 public int getValorCorrida() {
    return valorCorrida;
 }
 public double getValorTotal() {
     return valorTotal;
 }


    public String getNome() {
        return nome;
    }
}


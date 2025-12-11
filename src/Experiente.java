public class Experiente extends Motorista {
    private  double notaMedia;



    public Experiente(String nome, int valorCorrida, double valorTotal, double notaMedia) {
        super(nome, valorCorrida, valorTotal);
        this.notaMedia = notaMedia;

    }



    public double calcularPagamento() {
        return getValorCorrida() *  0.75;
    }



    public double bonusExperiente() {
        if(notaMedia >= 4.6) {
            return calcularPagamento() * 0.05;
        }
      return 0;
    }



    public String toString(){
        return "[Experiente]\n" + "Nome: "+ getNome() + " " + "Valor da Corrida:" + " " + calcularPagamento() + " " + "Seu bonus: " + " " + bonusExperiente();
    }
}

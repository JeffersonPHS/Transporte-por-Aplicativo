public abstract class Elite extends Motorista {
    private  double notaMedia;
    private int numCorridaPremium;

    public Elite(String nome, int valorCorrida, double valorTotal, double notaMedia,  int numCorridaPremium) {
        super(nome, valorCorrida, valorTotal);
        this.notaMedia = notaMedia;
        this.numCorridaPremium = numCorridaPremium;

    }

    public double calcularPagamento() {
        return getValorCorrida() * 0.80;
    }

    public double bonusElite() {
        if(notaMedia >= 4.6) {
            return calcularPagamento() * 0.80;
        }
        return 0;
    }
   public int numCorridaPremium() {
        if(numCorridaPremium > 0) {
            return 1;
        }
           return 0;
           }


    public String toString(){
        return "[Elite]\n" + "Nome: "+ getNome() + " " + "Valor da Corrida:" + " " + calcularPagamento() + " " + "Seu bonus: " + " " + bonusElite() + " " + " " + "Numero de Corrida Premium:" + " " +  numCorridaPremium;
    }


}

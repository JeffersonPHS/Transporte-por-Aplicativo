public class Iniciante extends Motorista {

    public Iniciante(String nome,  int valorCorrida, double valorTotal) {

        super(nome, valorCorrida, valorTotal);
    }

    public double calcularPagamento() {
        return getValorCorrida() * 0.70;
    };

    public double calcularValorTotal() {
        return getValorCorrida() +  calcularPagamento();
    }


    public String toString(){
        return "Nome: " + getNome() + " " + "Valor da Corrida:" + " " + "Valor Bruto: " + getValorCorrida() + " " + "Valor Calculado em Porcentagem: " + calcularPagamento() + " " +  "Valor total: "  + calcularValorTotal() + "\n";
    }
}

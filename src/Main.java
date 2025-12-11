public class Main {
    public static void main(String[] args) {
        EmpresaTransporte m = new EmpresaTransporte();
        m.cadastrarMotorista(new Iniciante("jefferson",2,4.6));
        m.cadastrarMotorista(new Iniciante("Lucas",3,4.6));
        m.cadastrarMotorista(new Iniciante("MATHUES",4,4.6));
        m.cadastrarMotorista(new Iniciante("isabelly",5,4.6));

        m.gerarRelatorioMotoristas();



    }
}

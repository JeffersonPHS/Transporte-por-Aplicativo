public class EmpresaTransporte {
private Motorista[] m =  new Motorista[5];
private int tamanho;




  public void  cadastrarMotorista(Motorista motorista) {
    if( tamanho < m.length ) {
     m[tamanho] = motorista;
     tamanho++;
    }
  }




  public void pesquisarMotoristaPeloNome(String nome) {
      if(tamanho < m.length) {
          for(int i = 0; i < tamanho; i++) {
              if(m[i].getNome().equals(nome)){
                  System.out.println(m[i].getNome());
              }
          }
      }
  }







   public void  excluirMotoristaPeloNome(String nome) {
      if(tamanho < m.length) {
          for(int i = 0; i < tamanho; i++) {
            if(m[i].getNome().equals(nome)) {

                System.out.println("Foi removido com sucesso: " + m[i].getNome());

                m[tamanho - 1] = null;

            }
          }
      }
   }

   public double calcularPagamentoTotal() {
      if(tamanho < m.length) {
          for(int i = 0; i < tamanho; i++) {
              return m[i].calcularPagamento();
          }
      }
      return 0;
   }



   public void gerarRelatorioMotoristas() {
    for(int i = 0; i < tamanho; i++) {
        System.out.print(m[i].toString());
    }
   }

}

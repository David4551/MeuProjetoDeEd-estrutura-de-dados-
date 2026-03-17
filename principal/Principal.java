package principal;

/*
*  Professor Gerson Risso
*/
public class Principal {
 
    public static void main(String[] args) {
      //Instanciar a classe Array
      Array array=new Array();
      
      //Instanciar a classe Pet
      Pet pet1=new Pet("SRD","Mel",12);
      Pet pet2=new Pet("SRD","Gaia",7);
      Pet pet3=new Pet("SRD","Julie",15);
      
      array.inserir(pet1);
      array.inserir(pet2);
      array.inserir(pet3);
      
      //exibir o array
      array.exibir();

        System.out.println("=== Remover ===");

        if (array.remover(3)){
            System.out.println("Removido com sucesso!");
        } else {
            System.out.println("Não removido!");
        }

        System.out.println("=== após atualização da idade ===");

        if(array.atualizar(2)){
            System.out.println("Idade atualizada!");
        }else{
            System.out.println("Pet não encontrado!");
        }

        array.exibir();
     
    }
}

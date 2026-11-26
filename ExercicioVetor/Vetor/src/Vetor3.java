import java.util.Scanner;

public class Vetor3 {
    public static void main(String[] args) {
           Scanner ler = new Scanner(System.in); 
         double[] salarios= new double[5];
       

          for (int i = 0; i < salarios.length; i++) {
            System.out.println("Salários " + (i + 1)+ ":");
              salarios[i]= ler.nextDouble();
            }

            for (int i = 0; i < salarios.length; i++) {
                if (salarios[i]<2000) {
                    System.out.println("Salário: "+(salarios[i]*1.10));
                }else{
                    System.out.println("Salário: "+ salarios[i]); 
                }
            }
        
       ler.close();
    }

}

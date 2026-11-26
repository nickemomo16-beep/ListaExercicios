import java.util.Scanner;

public class Vetor2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in); 
        int[] notas= new int[5];
        int aprovados= 0, reprovados=0, media=0;

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota: " + (i + 1));
              notas[i]= ler.nextInt();
            }

            for (int i= 0; i< notas.length; i++) {
                if (notas[i]>=7) {
                    aprovados++;
                }
                 else{
                    reprovados++;
                 }
                  media+=((notas[i])/5);
            }
        System.out.println("Media da turma: "+media);
        System.out.println("Aprovados: "+aprovados);
        System.out.println("Reprovados: "+reprovados);
        ler.close();
    }

}

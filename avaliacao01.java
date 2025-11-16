import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Médias bimestrais
        double[] bi = new double[4];
        bi[0] = (notas[0] + notas[1]) / 2;
        bi[1] = (notas[2] + notas[3]) / 2;
        bi[2] = (notas[4] + notas[5]) / 2;
        bi[3] = (notas[6] + notas[7]) / 2;

        // Médias semestrais
        double semestre1 = (bi[0] + bi[1]) / 2;
        double semestre2 = (bi[2] + bi[3]) / 2;

        // Média final
        double mediaFinal = (semestre1 + semestre2) / 2;

        // Saída
        System.out.println("\n--- Resultados ---");
        System.out.println("Médias bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Bimestre " + (i + 1) + ": " + bi[i]);
        }

        System.out.println("\nMédia do 1º semestre: " + semestre1);
        System.out.println("Média do 2º semestre: " + semestre2);
        System.out.println("\nMédia final: " + mediaFinal);

        sc.close();
    }
}

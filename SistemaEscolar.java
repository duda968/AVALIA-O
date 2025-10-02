import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //ENTRADA DAS 4 NOTAS
        System.out.println("6,0: ");
        double n1 = input.nextDouble();

        System.out.println("7,0: ");
        double n2 = input.nextDouble();

        System.out.println("8,0: ");
        double n3 = input.nextDouble();

        System.out.println("9,0: ");
        double n4 = input.nextDouble();

        //CÁLCULOS
        double semestre1 = (n1 + n2) /2;
        double semestre2 = (n3 + n4) /2;
        double mediaFinal = (semestre1 + semestre2) /2;

        //SAÍDA FORMATADA
        System.out.println("1° Bimestre: " + n1);
        System.out.println("2° Bimestre: " + n2);
        System.out.println("1° Semestre: " + semestre1);

        System.out.println("3° Bimestre: " + n3);
        System.out.println("4° Bimestre: " + n4);
        System.out.println("2° Semestre: " + semestre2);

        System.out.println("Média Final: " + mediaFinal);

        input.close();
    }
}

package constante;

import java.util.Scanner;

public class notasanuais {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print(" nota 1: " );
        double nota1 = sc.nextDouble();

        System.out.print("nota 2: " );
        double nota2 = sc.nextDouble();

        System.out.print("nota 3: " );
        double nota3 = sc.nextDouble();

        System.out.print("nota 4: ");
        double nota4 = sc.nextDouble();

        System.out.print("nota 5: ");
        double nota5 = sc.nextDouble();

        System.out.print("nota 6: ");
        double nota6 = sc.nextDouble();

        System.out.print("nota 7: ");
        double nota7 = sc.nextDouble();

        System.out.print("digite 8: ");
        double nota8 = sc.nextDouble();

        double b1 = (nota1+nota2)/2;
        double b2 = (nota3+nota4)/2;

        double s1 = (b1+b2);

        double b3 = (nota5+nota6)/2;
        double b4 = (nota7+nota8)/2;

        double s2 = (b3+b4);


        double Mediafinal = (s1+s2)/2;
        System.out.println(nome+" sua media do 1° bimestre é:"+ b1);
        System.out.println(nome+" sua media do 2° bimestre é:"+ b2);
        System.out.println(nome+" sua media do 1° semestre é:"+ s1);


        System.out.println(nome+" sua media do 3° bimestre é:"+ b3);
        System.out.println(nome+" sua media do 4° bimestre é:"+ b4);
        System.out.println(nome+" sua media do 2° semestre é:"+ b2);

        System.out.println("sua media é:" + Mediafinal);




    }
    }




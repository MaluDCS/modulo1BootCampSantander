import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // var do primeiro e quarto exercicio
        String nome1, nome2;
        int idade1, idade2;

        //var para exercicios 2 e 3
        double area, base, altura;


        System.out.println("Primeiro exercicio");
        System.out.println(" ");
        System.out.print("Insira seu nome: ");
        nome1 = sc.nextLine();
        System.out.print("Insira sua idade: ");
        idade1 = sc.nextInt();
        System.out.printf("Olá, %s! Você tem %s anos.\n", nome1, idade1);

        System.out.println(" ");
        System.out.println("Segundo exercicio");
        System.out.println(" ");
        System.out.print("Qual o tamanho do lado do quadrado? ");
        altura = sc.nextDouble();
        area = altura*altura;
        System.out.println("A área do quadrado é igual á " + area);

        System.out.println(" ");
        System.out.println("Terceiro exercicio");
        System.out.println(" ");
        System.out.print("Digite o valor da base do retângulo: ");
        base = sc.nextDouble();
        System.out.print("Digite o valor da altura do retângulo: ");
        altura = sc.nextDouble();
        area = base*altura;
        System.out.println("A área do retângulo é igual á " + area);

        System.out.println(" ");
        System.out.println("Quarta exercicio");
        System.out.println(" ");
        System.out.print("Nome da primeira pessoa: ");
        nome1 = sc.nextLine();
        System.out.print("Idade da primeira pessoa: ");
        idade1 = sc.nextInt();
        System.out.print("Nome da segunda pessoa: ");
        nome2 = sc.nextLine();
        System.out.print("Idade da segunda pessoa: ");
        idade2 = sc.nextInt();
        System.out.println("A diferença de idades é" + (idade1 - idade2));

        sc.close();
    }
}
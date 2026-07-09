import java.util.Scanner;

public class AtividadePrimeiraAula {
    public static void main(String[] args){
        String nome = "Regys Wendell Lopes de Sousa";
        int idade, altura, tempo;
        String cargo;

        Scanner leia = new Scanner(System.in);

        System.out.println("Qual o seu nome?");
        nome = leia.nextLine();
        System.out.println(nome);

        System.out.println("Qual a sua idade?");
        idade = leia.nextInt();
        System.out.println(idade);

        System.out.println("Qual a sua altura?");
        altura = leia.nextInt();
        System.out.println(altura);

        System.out.println("Qual o seu tempo?");
        tempo = leia.nextInt();
        leia.nextLine();
        System.out.println(altura);

        System.out.println("Qual o seu cargo?");
        cargo = leia.nextLine();
        System.out.println(cargo);


    }

}

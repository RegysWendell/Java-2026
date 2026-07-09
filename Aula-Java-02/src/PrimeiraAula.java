import java.util.Scanner;

public class PrimeiraAula {
    public static void main(String[] args){
        String nome = "João";
        int idade = 22;
        boolean professor = true;
        int anoNascimento = 2004 - idade;

        System.out.println(nome);
        System.out.println(idade);
        System.out.println(professor);
        System.out.println(anoNascimento);

        Scanner entrada = new Scanner((System.in));

        nome = entrada.nextLine();
        System.out.println(nome);

    }
}



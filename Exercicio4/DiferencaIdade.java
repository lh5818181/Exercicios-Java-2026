import java.util.Scanner;
public class DiferencaIdade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome da primeira pessoa: ");
        String nome1 = scanner.next();
        System.out.print("Digite a idade de " + nome1 + ": ");
        int idade1 = scanner.nextInt();
    
        System.out.print("Digite o nome da segunda pessoa: ");
        String nome2 = scanner.next();
        System.out.print("Digite a idade de " + nome2 + ": ");
        int idade2 = scanner.nextInt();
        
        int diferenca = Math.abs(idade1 - idade2); 
        System.out.println("A diferença de idade entre " + nome1 + " e " + nome2 + " é de " + diferenca + " anos.");
        System.out.println("A pessoa mais velha é: " + (idade1 > idade2 ? nome1 : nome2));


    }
}
import java.util.Scanner; // Importa a classe Scanner para leitura de entrada do usuário

public class AreaRetangulo { // Declaração da classe AreaRetangulo
    public static void main(String[] args) { // Método principal onde a execução do programa começa
        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner para ler a entrada do usuário
        System.out.print("Digite a base do retangulo: ");  // Imprime uma mensagem para o usuário
        double base = scanner.nextDouble(); // Lê o valor da base do retangulo fornecido pelo usuário
        System.out.print("Digite a altura do retangulo:"); // Imprime uma mensagem para o usuário
        double altura = scanner.nextDouble(); // Lê o valor da altura do retangulo fornecido pelo usuário
        double area = base * altura; // Calcula a área do retangulo
        System.out.println("Área do retangulo: " + area);   // Imprime a área do retangulo
    };
};
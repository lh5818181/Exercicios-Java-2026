import java.util.Scanner; // Importa a classe Scanner para leitura de entrada do usuário
public class AreaQuadrado { // Declaração da classe AreaQuadrado
    public static void main(String[] args) { // Método principal onde a execução do programa começa
        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner para ler a entrada do usuário
        System.out.print("Digite o tamanho do lado do quadrado: "); // Imprime uma mensagem para o usuário
        double lado = scanner.nextDouble(); // Lê o valor do lado do quadrado fornecido pelo usuário
        double area = lado * lado; // Calcula a área do quadrado
        System.out.println("Áresa do quadrado: " + area); // Imprime a área do quadrado
    }
    
}

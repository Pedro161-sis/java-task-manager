import java.util.Scanner; // Importa a ferramenta do Java que Lê o teclado
import java.util.ArrayList; // Importa a lista dinâmica

public class Main {
    public static void main(String[] args) {
        // Cria o leitor de teclado ligado à entrada padrão do sistema (System.in)
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>(); // Cria uma lista vazia para guardar textos (String
        //Variável que guarda a opção escolhida pelo usuário (começa diferente de 0)
        int option = -1;

        System.out.println("===JAVA TASK MANAGER ===");

        // Enquanto a opção for diferente (!=) de 0, o menu continua repetindo
        while (option != 0) {
            System.out.println("\nChoose an option:");
            System.out.println("1 - Add task (Adicionar tarefa)");
            System.out.println("2 - List tasks (Listar tarefas)");
            System.out.println("0 - Exit (Sair)");
            System.out.print("Your choice: ");

            // Lê o número inteiro que você digitou no console
            option = scanner.nextInt();
            scanner.nextLine(); // Limpa o "Enter" que sobra na memória do teclado

            // verifica qual número foi escolhido
            if (option == 1) {
                System.out.print("Enter task name: ");
                String taskName = scanner.nextLine(); // Lê o texto completo que você digitou
                tasks.add(taskName); // Guarda a tarefa dentro da lista
                System.out.println("Task added successfully!");

            } else if (option == 2) {
                if (tasks.isEmpty()) { // Verifica se a lista está vazia
                    System.out.println("No tasks found. The list is empty!");
                } else {
                    System.out.println("\n--- YOUR TASK ---");
                    // Percorre a lista do índice 0 até o tamanho total (tasks.size())
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                }
            } else if (option == 0) {
                System.out.println("Closing system... Bye!");

            } else {
                System.out.println("Invalid option! Try 1, 2 or 0.");
            }
        } // <-- Está chave fecha o while
            // Fecha o leitor de teclado para liberar memória
            scanner.close();
    } // <-- Esta chave fecha o main
} // <-- Esta chave fecha a class Main
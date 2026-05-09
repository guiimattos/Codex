import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();

        while (true) {
            exibirMenu();
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    cadastrar(scanner, userService);
                    break;
                case "2":
                    listar(userService);
                    break;
                case "3":
                    buscar(scanner, userService);
                    break;
                case "4":
                    atualizar(scanner, userService);
                    break;
                case "5":
                    remover(scanner, userService);
                    break;
                case "0":
                    System.out.println("Encerrando sistema...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== Sistema de Cadastro de Usuários ===");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Buscar usuário por CPF");
        System.out.println("4 - Atualizar usuário");
        System.out.println("5 - Remover usuário");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrar(Scanner scanner, UserService userService) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        if (!userService.emailValido(email)) {
            System.out.println("E-mail inválido.");
            return;
        }

        if (userService.cpfDuplicado(cpf)) {
            System.out.println("CPF já cadastrado.");
            return;
        }

        boolean cadastrado = userService.cadastrarUsuario(nome, email, cpf);
        System.out.println(cadastrado ? "Usuário cadastrado com sucesso." : "Não foi possível cadastrar usuário.");
    }

    private static void listar(UserService userService) {
        List<User> usuarios = userService.listarUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\n--- Usuários Cadastrados ---");
        for (User usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    private static void buscar(Scanner scanner, UserService userService) {
        System.out.print("Informe o CPF: ");
        String cpf = scanner.nextLine();

        User usuario = userService.buscarPorCpf(cpf);
        if (usuario == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }

        System.out.println("Usuário encontrado: " + usuario);
    }

    private static void atualizar(Scanner scanner, UserService userService) {
        System.out.print("CPF do usuário que deseja atualizar: ");
        String cpf = scanner.nextLine();

        User existente = userService.buscarPorCpf(cpf);
        if (existente == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }

        System.out.print("Novo nome: ");
        String novoNome = scanner.nextLine();
        System.out.print("Novo e-mail: ");
        String novoEmail = scanner.nextLine();

        boolean atualizado = userService.atualizarUsuario(cpf, novoNome, novoEmail);
        System.out.println(atualizado ? "Usuário atualizado com sucesso." : "Falha ao atualizar (e-mail inválido).");
    }

    private static void remover(Scanner scanner, UserService userService) {
        System.out.print("CPF do usuário que deseja remover: ");
        String cpf = scanner.nextLine();

        boolean removido = userService.removerUsuario(cpf);
        System.out.println(removido ? "Usuário removido com sucesso." : "Usuário não encontrado.");
    }
}

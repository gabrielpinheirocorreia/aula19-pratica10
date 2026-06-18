
import java.util.Scanner;

public class TesteLogin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaLogin sistema = new SistemaLogin();

        System.out.println("=== SISTEMA DE LOGIN ===");

        try {
            System.out.print("Digite o usuário: ");
            String usuario = scanner.nextLine();

            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine();

            sistema.fazerLogin(usuario, senha);

        } catch (LoginInvalidoException e) {
            System.out.println("Acesso Negado: Credenciais incorretas");
            System.out.println("Detalhe: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String senhaCorreta = "123456";
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite sua senha: ");
        String tentativaSenha = leitura.nextLine();

        leitura.close();

        if (tentativaSenha.equals(senhaCorreta)){
            System.out.println("Acesso permitido!");
        } else {
            System.out.println("Acesso negado!");
        }




    }
}
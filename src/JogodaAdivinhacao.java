import java.util.Random;
import java.util.Scanner;

public class JogodaAdivinhacao {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;
        int numGerado = new Random().nextInt(100);
        int tentativas = 0;

        while(tentativas < 5){
            System.out.println("Digite um número entre 0 a 100: ");
            num = ler.nextInt();
            tentativas++;

            if (numGerado == num){
                System.out.println("Parabéns você acertou o número! ");
                break;
            } if (numGerado > num){
                System.out.println("O número sorteado é maior");
            } else {
                System.out.println("O número sorteado é menor");
            }

            if (tentativas == 5 && numGerado != num){
                System.out.println("Você chegou em 5 tentativas e não acertou...Perdeu");
                break;
            }
        }
    }
}

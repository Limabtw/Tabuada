import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        calculotabuada();
        continuacaoUser();
    }

    public static void calculotabuada(){
        Scanner scan = new Scanner(System.in);
        Integer numeroUser = 0;
        Integer multiplicador = 0;
        Integer resultado = 0;
        System.out.println("Bem-vindo a tabuada!");
        while (true){
            System.out.print("Digite o número que você quer ver a tabuada: ");
            if (!scan.hasNextInt()){
                System.out.println("Número inválido!");
                scan.next();
            }else{
                numeroUser = scan.nextInt();
                break;
            }
        }

        while (multiplicador <= 10){
            resultado = numeroUser * multiplicador;
            System.out.println(numeroUser + " x " + multiplicador + " = " + resultado);
            multiplicador++;
        }

        System.out.println("tabuada de " + numeroUser + " exibida");

    }

    public static void continuacaoUser(){
        Scanner scan = new Scanner(System.in);
        Integer respotaUser = 0;
        do {
            //Validação
            while (true){
                System.out.println("Opção 1: Continuar.");
                System.out.println("Opção 2: Sair.");
                if(!scan.hasNextInt()){
                    System.out.println("Resposta inválida");
                    scan.next();
                } else{
                    respotaUser= scan.nextInt();
                    if (respotaUser <= 0 || respotaUser >= 3){
                        System.out.println("Resposta inválida");
                    }else{
                        break;
                    }
                }
            }

            if (respotaUser == 1){
                scan.nextLine(); //LIMPAR BUFFER
                System.out.print("Escreva uma frase ou palavra de sua escolha: ");
                String fraseUser = scan.nextLine();
                System.out.println(fraseUser);
                break;
            }else {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
                break;
            }


        }while (true);
    }
}
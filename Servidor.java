import java.io.*;
import java.net.*;

public class Servidor {

    public static void main(String[] args) {

        try {
            ServerSocket servidor = new ServerSocket(5000);

            System.out.println("================================");
            System.out.println("       CHATREDEAPS - SERVIDOR");
            System.out.println("================================");
            System.out.println("Servidor iniciado!");
            System.out.println("Aguardando conexão...");

            Socket cliente = servidor.accept();

            System.out.println("Cliente conectado!");

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(cliente.getInputStream())
            );

            PrintWriter saida = new PrintWriter(
                    cliente.getOutputStream(), true
            );

            String mensagem;

            while ((mensagem = entrada.readLine()) != null) {

                System.out.println("Cliente: " + mensagem);

                String resposta;

                if (mensagem.equalsIgnoreCase("oi")
                        || mensagem.equalsIgnoreCase("olá")
                        || mensagem.equalsIgnoreCase("ola")) {

                    resposta = "Olá! Seja bem-vindo ao ChatRedeAPS!";

                } else if (mensagem.equalsIgnoreCase("tudo bem?")) {

                    resposta = "Tudo bem! E com você?";

                } else if (mensagem.equalsIgnoreCase("qual seu nome?")) {

                    resposta = "Eu sou o servidor do ChatRedeAPS.";

                } else if (mensagem.equalsIgnoreCase("sair")) {

                    resposta = "Até mais! Conexão encerrada.";
                    saida.println(resposta);
                    break;

                } else {

                    resposta = "Servidor recebeu: " + mensagem;
                }

                saida.println(resposta);

                System.out.println("Servidor: " + resposta);
            }

            cliente.close();
            servidor.close();

            System.out.println("Servidor encerrado.");

        } catch (IOException e) {

            System.out.println("Erro no servidor: " + e.getMessage());
        }
    }
}
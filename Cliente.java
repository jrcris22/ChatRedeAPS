import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class Cliente extends JFrame {

    private JTextArea areaChat;
    private JTextField campoMensagem;
    private JButton botaoEnviar;

    private Socket socket;
    private BufferedReader entrada;
    private PrintWriter saida;

    public Cliente() {

        setTitle("ChatRedeAPS");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarInterface();
        conectarServidor();
    }

    private void criarInterface() {

        setLayout(new BorderLayout());

        // Área onde aparecem as mensagens
        areaChat = new JTextArea();
        areaChat.setEditable(false);
        areaChat.setLineWrap(true);
        areaChat.setWrapStyleWord(true);
        areaChat.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scroll = new JScrollPane(areaChat);

        add(scroll, BorderLayout.CENTER);

        // Painel inferior
        JPanel painelInferior = new JPanel(new BorderLayout());

        campoMensagem = new JTextField();
        campoMensagem.setFont(new Font("Arial", Font.PLAIN, 16));

        botaoEnviar = new JButton("Enviar");
        botaoEnviar.setFont(new Font("Arial", Font.BOLD, 14));

        painelInferior.add(campoMensagem, BorderLayout.CENTER);
        painelInferior.add(botaoEnviar, BorderLayout.EAST);

        add(painelInferior, BorderLayout.SOUTH);

        // Botão enviar
        botaoEnviar.addActionListener(e -> enviarMensagem());

        // Pressionar ENTER também envia
        campoMensagem.addActionListener(e -> enviarMensagem());
    }

    private void conectarServidor() {

        try {

            socket = new Socket("localhost", 5000);

            entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            saida = new PrintWriter(
                    socket.getOutputStream(), true);

            areaChat.append("Sistema: Conectado ao servidor!\n\n");

            // Thread para receber respostas do servidor
            Thread threadReceber = new Thread(() -> {

                try {

                    String resposta;

                    while ((resposta = entrada.readLine()) != null) {

                        final String mensagemRecebida = resposta;

                        SwingUtilities.invokeLater(() -> {
                            areaChat.append(
                                    "Servidor: " + mensagemRecebida + "\n"
                            );
                        });
                    }

                } catch (IOException e) {

                    SwingUtilities.invokeLater(() -> {
                        areaChat.append(
                                "Sistema: Conexão encerrada.\n"
                        );
                    });
                }
            });

            threadReceber.start();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível conectar ao servidor.\n\n"
                            + "Verifique se o Servidor.java está executando.",
                    "Erro de conexão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void enviarMensagem() {

        String mensagem = campoMensagem.getText().trim();

        if (mensagem.isEmpty()) {
            return;
        }

        if (saida == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente não está conectado ao servidor."
            );

            return;
        }

        // Mostra a mensagem na tela
        areaChat.append("Você: " + mensagem + "\n");

        // Envia para o servidor
        saida.println(mensagem);

        // Limpa o campo
        campoMensagem.setText("");
        campoMensagem.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Cliente janela = new Cliente();

            janela.setVisible(true);
        });
    }
}
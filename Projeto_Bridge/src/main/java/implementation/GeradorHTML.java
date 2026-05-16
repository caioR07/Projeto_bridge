package implementation;

import java.awt.Desktop;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GeradorHTML implements GeradorArquivo {

    @Override
    public void escrever(String conteudo) {
        Path arquivo = Paths.get("proposta.html");

        try (PrintWriter writer = new PrintWriter(new FileWriter(arquivo.toFile(), false))) {
            writer.println("<!DOCTYPE html>");
            writer.println("<html>");
            writer.println("<head>");
            writer.println("    <meta charset=\"UTF-8\">");
            writer.println("    <title>Proposta Comercial</title>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println(conteudo);
            writer.println("</body>");
            writer.println("</html>");
            writer.flush();
            System.out.println("HTML salvo em: " + arquivo.toAbsolutePath());

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(arquivo.toUri());
            } else {
                System.out.println("Abertura automática de HTML não suportada neste ambiente.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar HTML: " + arquivo, e);
        }
    }
}

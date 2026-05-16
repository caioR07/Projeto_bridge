package implementation;

import java.awt.Desktop;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GeradorJSON implements GeradorArquivo {

    @Override
    public void escrever(String conteudo) {
        Path arquivo = Paths.get("nota_fiscal.json");

        try (PrintWriter writer = new PrintWriter(new FileWriter(arquivo.toFile(), false))) {
            String json = "{\n" +
                    "  \"conteudo\": \"" + escapeJson(conteudo) + "\"\n" +
                    "}";
            writer.println(json);
            writer.flush();
            System.out.println("JSON salvo em: " + arquivo.toAbsolutePath());

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(arquivo.toFile());
            } else {
                System.out.println("Abertura automática de JSON não suportada neste ambiente.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar JSON: " + arquivo, e);
        }
    }

    private String escapeJson(String texto) {
        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}

package implementation;

import java.awt.Desktop;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GeradorTXT implements GeradorArquivo {
    private static final String DEFAULT_FILE_NAME = "contrato.txt";
    private final String nomeArquivo;

    public GeradorTXT() {
        this.nomeArquivo = DEFAULT_FILE_NAME;
    }

    public GeradorTXT(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo.endsWith(".txt") ? nomeArquivo : nomeArquivo + ".txt";
    }

    @Override
    public void escrever(String conteudo) {
        Path arquivo = Paths.get(nomeArquivo);
        try {
            Files.write(arquivo, conteudo.getBytes(StandardCharsets.UTF_8));
            System.out.println("TXT salvo em: " + arquivo.toAbsolutePath());

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(arquivo.toFile());
            } else {
                System.out.println("Abertura automática de TXT não suportada neste ambiente.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao escrever arquivo TXT: " + arquivo, e);
        }
    }
}

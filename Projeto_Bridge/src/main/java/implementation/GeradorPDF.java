package implementation;

import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class GeradorPDF implements GeradorArquivo {

    @Override
    public void escrever(String conteudo) {
        Path arquivo = Paths.get("relatorio.pdf");

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(50, 700);

                String[] linhas = conteudo.split("\\r?\\n");
                for (String linha : linhas) {
                    contentStream.showText(linha);
                    contentStream.newLineAtOffset(0, -15);
                }

                contentStream.endText();
            }

            document.save(arquivo.toFile());
            System.out.println("PDF salvo em: " + arquivo.toAbsolutePath());

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(arquivo.toFile());
            } else {
                System.out.println("Abertura automática de PDF não suportada neste ambiente.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar PDF: " + arquivo, e);
        }
    }
}

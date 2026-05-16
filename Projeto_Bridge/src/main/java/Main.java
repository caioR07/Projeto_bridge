import java.util.Scanner;
import abstraction.Documento;
import concrete.ContratoSimplificado;
import concrete.NotaFiscal;
import concrete.PropostaComercial;
import concrete.RelatorioGerencial;
import implementation.GeradorArquivo;
import implementation.GeradorHTML;
import implementation.GeradorJSON;
import implementation.GeradorPDF;
import implementation.GeradorTXT;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Gerador de Documentos - Padrão Bridge ===\n");

        while (true) {
            System.out.println("Selecione o tipo de documento:");
            System.out.println("1. Relatório Gerencial");
            System.out.println("2. Proposta Comercial");
            System.out.println("3. Nota Fiscal");
            System.out.println("4. Contrato Simplificado");
            System.out.println("0. Sair");
            System.out.print("Opção: ");

            String docOpcao = scanner.nextLine().trim();

            if (docOpcao.equals("0")) {
                break;
            }

            System.out.println("\nSelecione o formato de saída:");
            System.out.println("1. PDF");
            System.out.println("2. HTML");
            System.out.println("3. JSON");
            System.out.println("4. TXT");
            System.out.print("Opção: ");

            String formatoOpcao = scanner.nextLine().trim();

            GeradorArquivo gerador = criarGerador(formatoOpcao);
            if (gerador == null) {
                System.out.println("Formato inválido!\n");
                continue;
            }

            Documento documento = criarDocumento(docOpcao, gerador);
            if (documento == null) {
                System.out.println("Documento inválido!\n");
                continue;
            }

            System.out.println("\nGerando documento...\n");
            documento.gerar(formatoOpcao);

            System.out.println("\nDeseja gerar outro documento? (s/n): ");
            String resposta = scanner.nextLine().trim().toLowerCase();
            if (!resposta.equals("s")) {
                break;
            }
            System.out.println();
        }

        System.out.println("Programa finalizado.");
        scanner.close();
    }

    private static GeradorArquivo criarGerador(String opcao) {
        switch (opcao) {
            case "1":
                return new GeradorPDF();
            case "2":
                return new GeradorHTML();
            case "3":
                return new GeradorJSON();
            case "4":
                return new GeradorTXT();
            default:
                return null;
        }
    }

    private static Documento criarDocumento(String opcao, GeradorArquivo gerador) {
        switch (opcao) {
            case "1":
                return new RelatorioGerencial(gerador);
            case "2":
                return new PropostaComercial(gerador);
            case "3":
                return new NotaFiscal(gerador);
            case "4":
                return new ContratoSimplificado(gerador);
            default:
                return null;
        }
    }
}

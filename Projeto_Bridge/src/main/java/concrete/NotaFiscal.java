package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class NotaFiscal extends Documento {
    

    public NotaFiscal(GeradorArquivo gerador) {
        super(gerador);
        
    }
    /*@Override
    public void gerar() {
        gerar("");
    }*/

    @Override
    public void gerar(String formato) {
        String conteudo;
        if(formato.equals("2")) {
            conteudo =
            "<h1>NOTA FISCAL ELETRÔNICA</h1>" +
            "<hr>" +
            "<h2>EMPRESA EMISSORA:</h2>" +
            "<p>Tech Solutions LTDA<br>CNPJ: 12.345.678/0001-99<br>Endereço: Av. Brasil, 1000 - São Paulo/SP</p>" +
            "<h2>DADOS DO CLIENTE:</h2>" +
            "<p>Cliente: Ronaldinho Gaucho<br>CPF/CNPJ: 987.654.321-00<br>Endereço: Rua das Flores, 250 - Rio de Janeiro/RJ</p>" +
            "<h2>ITENS DA NOTA:</h2>" +
            "<table border='1' cellpadding='5'>" +
            "<tr><th>Descrição</th><th>Quantidade</th><th>Valor Unitário</th><th>Total</th></tr>" +
            "<tr><td>Serviço de Consultoria</td><td>1</td><td>R$ 1.500,00</td><td>R$ 1.500,00</td></tr>" +
            "<tr><td>Licença de Software</td><td>2</td><td>R$ 870,25</td><td>R$ 1.740,50</td></tr>" +
            "</table>" +
            "<h2>FORMA DE PAGAMENTO:</h2>" +
            "<p>Cartão de Crédito</p>" +
            "<h2>VALOR TOTAL:</h2>" +
            "<p><strong>R$ 3.240,50</strong></p>" +
            "<h2>DATA DE EMISSÃO:</h2>" +
            "<p>15/05/2026</p>" +
            "<h2>PROTOCOLO DE AUTORIZAÇÃO:</h2>" +
            "<p>35260412345678900001550010000012341000012345</p>" +
            "<hr>" +
            "<p><em>Documento emitido eletronicamente.</em></p>";
        } else {
            conteudo =
            "NOTA FISCAL ELETRÔNICA\n" +
            "=========================================\n\n" +
            "EMPRESA EMISSORA:\n" +
            "Tech Solutions LTDA\n" +
            "CNPJ: 12.345.678/0001-99\n" +
            "Endereço: Av. Brasil, 1000 - São Paulo/SP\n\n" +
            "DADOS DO CLIENTE:\n" +
            "Cliente: Ronaldinho Gaucho\n" +
            "CPF/CNPJ: 987.654.321-00\n" +
            "Endereço: Rua das Flores, 250 - Rio de Janeiro/RJ\n\n" +
            "ITENS DA NOTA:\n" +
            "-----------------------------------------\n" +
            "1x Serviço de Consultoria ........ R$ 1.500,00\n" +
            "2x Licença de Software ........... R$ 1.740,50\n" +
            "-----------------------------------------\n\n" +
            "FORMA DE PAGAMENTO:\n" +
            "Cartão de Crédito\n\n" +
            "VALOR TOTAL:\n" +
            "R$ 3.240,50\n\n" +
            "DATA DE EMISSÃO:\n" +
            "15/05/2026\n\n" +
            "PROTOCOLO DE AUTORIZAÇÃO:\n" +
            "35260412345678900001550010000012341000012345\n\n" +
            "=========================================\n" +
            "Documento emitido eletronicamente.\n";
        }
        gerador.escrever(conteudo);
    }
}

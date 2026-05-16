package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class PropostaComercial extends Documento {
    

    public PropostaComercial(GeradorArquivo gerador) {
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
            "<h1>PROPOSTA COMERCIAL</h1>" +
            "<hr>" +
            "<h2>Empresa</h2>" +
            "<p>Tech Solutions LTDA<br>CNPJ: 12.345.678/0001-99<br>contato@techsolutions.com<br>(11) 4002-8922</p>" +
            "<h2>Cliente</h2>" +
            "<p>Empresa ABC Comércio Digital<br>Responsável: Mariana Souza</p>" +
            "<h2>Objetivo</h2>" +
            "<p>Desenvolvimento de uma plataforma web para gestão de vendas, clientes e relatórios administrativos.</p>" +
            "<h2>Serviços Oferecidos</h2>" +
            "<table border='1' cellpadding='5'>" +
            "<tr><th>Serviço</th><th>Valor</th></tr>" +
            "<tr><td>Desenvolvimento do Sistema Web</td><td>R$ 8.000,00</td></tr>" +
            "<tr><td>Banco de Dados e Integrações</td><td>R$ 3.500,00</td></tr>" +
            "<tr><td>Hospedagem e Deploy</td><td>R$ 1.200,00</td></tr>" +
            "<tr><td>Suporte Técnico (3 meses)</td><td>R$ 2.300,00</td></tr>" +
            "</table>" +
            "<h2>Valor Total</h2>" +
            "<p><strong>R$ 15.000,00</strong></p>" +
            "<h2>Prazo de Entrega</h2>" +
            "<p>90 dias após aprovação da proposta.</p>" +
            "<h2>Forma de Pagamento</h2>" +
            "<p>Entrada de 30% + parcelas mensais.</p>" +
            "<h2>Validade da Proposta</h2>" +
            "<p>15 dias.</p>" +
            "<hr>" +
            "<p>Agradecemos pela oportunidade de parceria.</p>";
        } else {
            conteudo = 
            "PROPOSTA COMERCIAL\n" +
            "=========================================\n\n" +
            "EMPRESA:\n" +
            "Tech Solutions LTDA\n" +
            "CNPJ: 12.345.678/0001-99\n" +
            "contato@techsolutions.com\n" +
            "(11) 4002-8922\n\n" +
            "CLIENTE:\n" +
            "Empresa ABC Comércio Digital\n" +
            "Responsável: Mariana Souza\n\n" +
            "OBJETIVO:\n" +
            "Desenvolvimento de uma plataforma web para gestão de vendas, clientes e relatórios administrativos.\n\n" +
            "SERVIÇOS OFERECIDOS:\n" +
            "1. Desenvolvimento do Sistema Web ............ R$ 8.000,00\n" +
            "2. Banco de Dados e Integrações ........... R$ 3.500,00\n" +
            "3. Hospedagem e Deploy ...................... R$ 1.200,00\n" +
            "4. Suporte Técnico (3 meses) .............. R$ 2.300,00\n\n" +
            "VALOR TOTAL: R$ 15.000,00\n\n" +
            "PRAZO DE ENTREGA:\n" +
            "90 dias após aprovação da proposta.\n\n" +
            "FORMA DE PAGAMENTO:\n" +
            "Entrada de 30% + parcelas mensais.\n\n" +
            "VALIDADE DA PROPOSTA:\n" +
            "15 dias.\n\n" +
            "Agradecemos pela oportunidade de parceria.\n";
        }
        gerador.escrever(conteudo);
    }
}

package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class ContratoSimplificado extends Documento {
    

    public ContratoSimplificado(GeradorArquivo gerador) {
        super(gerador);
        
    }

    @Override
    public void gerar(String formato) {
        String conteudo;
        if(formato.equals("2")) {
             conteudo = 
            "<h1>CONTRATO DE PRESTAÇÃO DE SERVIÇOS</h1>" +
            "    <hr>" +
            "    <h2>CONTRATANTE:</h2>" +
            "    <p>" +
            "        Empresa Alpha Tecnologia LTDA<br>" +
            "        CNPJ: 12.345.678/0001-90" +
            "    </p>" +
    
            "    <h2>CONTRATADO:</h2>" +
            "    <p>" +
            "        Carlos Henrique Silva<br>" +
            "        CPF: 123.456.789-00" +
            "    </p>" +
    
            "    <h2>OBJETO DO CONTRATO:</h2>" +
            "    <p>Desenvolvimento e manutenção de sistema web empresarial.</p>\n" +
    
            "    <h2>VALOR DO CONTRATO:</h2>" +
            "    <p>R$ 15.000,00</p>" +
    
            "    <h2>PRAZO DE EXECUÇÃO:</h2>";
        }else{
            conteudo = "\n" +
            "CONTRATO DE PRESTAÇÃO DE SERVIÇOS\n" +
            "=========================================\n\n" +
    
            "CONTRATANTE:\n" +
            "Empresa Alpha Tecnologia LTDA\n" +
            "CNPJ: 12.345.678/0001-90\n\n" +
    
            "CONTRATADO:\n" +
            "Carlos Henrique Silva\n" +
            "CPF: 123.456.789-00\n\n" +
    
            "OBJETO DO CONTRATO:\n" +
            "Desenvolvimento e manutenção de sistema web empresarial.\n\n" +
    
            "VALOR DO CONTRATO:\n" +
            "R$ 15.000,00\n\n" +
    
            "PRAZO DE EXECUÇÃO:\n" +
            "90 dias a partir da assinatura.\n\n" +
    
            "CLÁUSULAS:\n" +
            "1. O contratado deverá entregar o sistema conforme os requisitos definidos.\n" +
            "2. O contratante deverá fornecer todas as informações necessárias.\n" +
            "3. O pagamento será realizado em 3 parcelas.\n" +
            "4. Alterações fora do escopo poderão gerar custos adicionais.\n" +
            "5. Ambas as partes concordam com os termos estabelecidos.\n\n" +
    
            "FORO:\n" +
            "Fica eleito o foro da comarca de São Paulo/SP.\n\n" +
    
            "ASSINATURAS:\n\n" +
    
            "____________________________________\n" +
            "Empresa Alpha Tecnologia LTDA\n\n" +
    
            "____________________________________\n" +
            "Carlos Henrique Silva\n";
        }
        
        gerador.escrever(conteudo);
    }

   /* @Override
    public void gerar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'gerar'");*/
    
}

package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class RelatorioGerencial extends Documento {
    

    public RelatorioGerencial(GeradorArquivo gerador) {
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
            "<h1>RELATÓRIO GERENCIAL</h1>" +
            "<hr>" +
            "<h2>EMPRESA:</h2>" +
            "<p>Tech Solutions LTDA</p>" +
            "<h2>PERÍODO ANALISADO:</h2>" +
            "<p>Janeiro/2026 a Abril/2026</p>" +
            "<h2>INDICADORES DE DESEMPENHO:</h2>" +
            "<ul>" +
            "<li>Crescimento de vendas: 22%</li>" +
            "<li>Retenção de clientes: 91%</li>" +
            "<li>Novos contratos fechados: 37</li>" +
            "<li>Taxa de satisfação dos clientes: 94%</li>" +
            "<li>Redução de custos operacionais: 12%</li>" +
            "</ul>" +
            "<h2>RESULTADOS OBTIDOS:</h2>" +
            "<p>A empresa apresentou crescimento consistente no primeiro quadrimestre.<br>" +
            "O aumento nas vendas foi impulsionado pelas campanhas digitais e pela ampliação da equipe comercial.</p>" +
            "<h2>ANÁLISE FINANCEIRA:</h2>" +
            "<table border='1' cellpadding='5'>" +
            "<tr><th>Item</th><th>Valor</th></tr>" +
            "<tr><td>Receita total</td><td>R$ 480.000,00</td></tr>" +
            "<tr><td>Despesas operacionais</td><td>R$ 295.000,00</td></tr>" +
            "<tr><td>Lucro líquido</td><td>R$ 185.000,00</td></tr>" +
            "</table>" +
            "<h2>RECOMENDAÇÕES:</h2>" +
            "<ol>" +
            "<li>Continuar investimento em marketing digital.</li>" +
            "<li>Expandir equipe de suporte técnico.</li>" +
            "<li>Implementar novos módulos de automação.</li>" +
            "<li>Revisar contratos com fornecedores para redução de custos.</li>" +
            "</ol>" +
            "<p><strong>Responsável:</strong> Carlos Henrique Silva - Gerente Administrativo</p>" +
            "<p><strong>Data de Emissão:</strong> 15/05/2026</p>";
        } else {
            conteudo = 
            "RELATÓRIO GERENCIAL\n" +
            "=========================================\n\n" +
            "EMPRESA:\n" +
            "Tech Solutions LTDA\n\n" +
            "PERÍODO ANALISADO:\n" +
            "Janeiro/2026 a Abril/2026\n\n" +
            "INDICADORES DE DESEMPENHO:\n" +
            "-----------------------------------------\n" +
            "- Crescimento de vendas: 22%\n" +
            "- Retenção de clientes: 91%\n" +
            "- Novos contratos fechados: 37\n" +
            "- Taxa de satisfação dos clientes: 94%\n" +
            "- Redução de custos operacionais: 12%\n\n" +
            "RESULTADOS OBTIDOS:\n" +
            "-----------------------------------------\n" +
            "A empresa apresentou crescimento consistente no primeiro quadrimestre.\n" +
            "O aumento nas vendas foi impulsionado pelas campanhas digitais e\n" +
            "pela ampliação da equipe comercial.\n\n" +
            "ANÁLISE FINANCEIRA:\n" +
            "-----------------------------------------\n" +
            "- Receita total: R$ 480.000,00\n" +
            "- Despesas operacionais: R$ 295.000,00\n" +
            "- Lucro líquido: R$ 185.000,00\n\n" +
            "OBSERVAÇÕES E RECOMENDAÇÕES:\n" +
            "-----------------------------------------\n" +
            "1. Continuar investimento em marketing digital.\n" +
            "2. Expandir equipe de suporte técnico.\n" +
            "3. Implementar novos módulos de automação.\n" +
            "4. Revisar contratos com fornecedores para redução de custos.\n\n" +
            "RESPONSÁVEL PELO RELATÓRIO:\n" +
            "Carlos Henrique Silva - Gerente Administrativo\n\n" +
            "DATA DE EMISSÃO:\n" +
            "15/05/2026\n";
        }
        gerador.escrever(conteudo);
    }
}

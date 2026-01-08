package domain;

/**
 * Classe que define uma leitura
 */
public class Leitura {
    private int ano;
    private int mes;
    private int dia;
    private double valor;
    private UnidadeMedida unidade;

    /**
     * Construtor
     * @param ano - Ano da leitura
     * @param mes - Mes da leitura
     * @param dia - Dia da leitura
     * @param valor - Valor da leitura
     * @param unidade - Unidade de medida da leitura
     * @requires ano >= 0 && mes >= 1 && mes <= 12 && dia >= 1 && dia <= 31 && valor >= 0 && unidade != null
     */
    public Leitura(int ano, int mes, int dia, double valor, UnidadeMedida unidade) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
        this.valor = valor;
        this.unidade = unidade;
    }
}

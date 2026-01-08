package domain;

/**
 * Classe que define uma descricao de caracteristica
 */
public class DescricaoCaracteristica {
    private String designacao;
    private TipoSensor tipoSensor;
    private UnidadeMedida unidadeMedida;

    /**
     * Construtor
     * @param designacao - Designacao da nova descricao de caracteristica
     * @requires designacao != null
     */
    public DescricaoCaracteristica(String designacao) {
        this.designacao = designacao;
    }

    /**
     * Associa um tipo de sensor
     * @param ts - Tipo de sensor a associar
     * @requires ts != null
     */
    public void associaTipoSensor(TipoSensor ts) {
        this.tipoSensor = ts;
    }

    /**
     * Define a unidade de medida da descricao de caracteristica
     * @param uni - Unidade de medida a associar
     * @requires uni != null
     */
    public void defineUnidadeMedida(UnidadeMedida uni) {
        this.unidadeMedida = uni;
    }

    /**
     * Obtem a designacao da descricao da caracteristica
     * @return Designacao da descricao da caracteristica
     */
    public String obtemDesignacao() {
        return this.designacao;
    }

    /**
     * Obtem o tipo de sensor da descricao da caracteristica
     * @return Tipo de sensor da descricao da caracteristica
     */
    public TipoSensor obtemTipoSensor() {
        return this.tipoSensor;
    }

    /**
     * Obtem a unidade de medida da descricao da caracteristica
     * @return Unidade de medida da descricao da caracteristica
     */
    public UnidadeMedida obtemUnidadeMedidaPorAbreviatura(String abreviatura) {
        if (this.unidadeMedida != null && this.unidadeMedida.obtemAbreviatura().equals(abreviatura)) {
            return this.unidadeMedida;
        }
        return null;
    }

    /**
     * Obtem a abreviatura da unidade de medida da descricao da caracteristica
     * @return Abreviatura da unidade de medida da descricao da caracteristica
     */
	public String obtemAbreviaturaUnidade() {
		return this.unidadeMedida.obtemAbreviatura();
	}
}
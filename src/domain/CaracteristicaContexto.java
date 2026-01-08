package domain;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.HashMap;
import java.util.Map;

import domain.alertas.EventoAlerta;
import domain.alertas.IEventoAlerta;

// observavel --> atributo PropertyChangeSupport (seta para 6)
public class CaracteristicaContexto {

    private DescricaoCaracteristica caracteristica;
    private Map<String, Sensor> sensores;
    private ValoresReferencia valoresReferencia;
    private UnidadeMedida unidadeCorrente;

    private PropertyChangeSupport support;

    /**
     * Construtor
     * @param carac - Descricao da caracteristica
     * @requires carac != null
     */
    public CaracteristicaContexto(DescricaoCaracteristica carac) {
        this.caracteristica = carac;
        this.sensores = new HashMap<>();

        this.support = new PropertyChangeSupport(this);
    }

    /**
     * Obtem a designacao da caracteristica
     * @return Designacao da caracteristica
     */
    public String nomeCaracteristica() {
        return this.caracteristica.obtemDesignacao();
    }

    /**
     * Associa um sensor a esta caracteristica
     * @param sens - Sensor a associar
     * @requires sens != null
     */
    public void associaSensor(Sensor sens) {
        this.sensores.put(sens.obtemCodigo(), sens);
    }

    /**
     * Regista os valores de referencia para esta caracteristica
     * @param i - Valor inferior de referencia
     * @param j - Valor superior de referencia
     */
    public void registaValoresRef(int i, int j) {
        this.valoresReferencia = new ValoresReferencia(i, j);
    }

    /**
     * Adiciona um observador a esta caracteristica
     * @param contexto - Observador a adicionar
     * @requires contexto != null
     */
    public void addObserver(Contexto contexto) {
        support.addPropertyChangeListener(contexto);
    }

    /**
     * Define a unidade de medida corrente para esta caracteristica
     * @param abreviatura - Abreviatura da unidade de medida
     * @return true se a unidade foi definida, false caso contrario
     */
    public boolean definitUnidadeCorrenteLeitura(String abreviatura) {
        UnidadeMedida unidade = caracteristica.obtemUnidadeMedidaPorAbreviatura(abreviatura);
        if (unidade != null) {
            this.unidadeCorrente = unidade;
            return true;
        }
        return false;
    }

    /**
     * Obtem a unidade de medida corrente
     * @return Unidade de medida corrente
     */
    public String obterUnidadeCorrente() {
        return this.caracteristica.obtemAbreviaturaUnidade();
    }

    // regista leitura efetuada, deve notificar os observadores de
    // caracteristicacontexto sempre que o valor lido saia do intrevalo de refrencia
    // para ela defenido; para isso deve usar uma instancia de EventoAlerta; alem de
    // outra informacao, este objeto devera indicar se o valor lido excede ou esta
    // abaixo dos valores de refrencia
    public void registarLeitura(int ano, int mes, int dia, double valor) {
        Leitura leitura = new Leitura(ano, mes, dia, valor, unidadeCorrente);
        if (valoresReferencia != null) {
            int intrevalo = valoresReferencia.estahNoIntervalo(valor);
            if (intrevalo != 0) {
                String mensagem = intrevalo < 0 ? "Below reference value" : "Above reference value";
                IEventoAlerta alerta = new EventoAlerta(ano, mes, dia, valor, unidadeCorrente.obtemAbreviatura(), nomeCaracteristica(), "Contexto", mensagem);
                // not sure if is firePropertyChange
                support.firePropertyChange("alerta", null, alerta);
            }
        }
    }

}

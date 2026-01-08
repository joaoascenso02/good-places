package domain;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import domain.alertas.IEventoAlerta;

// é observador e observavel
// observador --> implements PropertyChangeListener, defines propertyChange (seta para 1)
// observavel --> atributo PropertyChangeSupport (seta para 6)
public class Contexto implements PropertyChangeListener {

	private String designacao;
	private Map<String, CaracteristicaContexto> carcons;
	// ...
	private PropertyChangeSupport support;

	/**
	 * Construtor
	 * @param desig - Designacao do contexto
	 * @requires desig != null
	 */
	public Contexto(String desig) {
		carcons = new HashMap<>();
		designacao = desig;
		// ...
		this.support = new PropertyChangeSupport(this);
	}

	/**
	 * Adiciona uma caracteristica ao contexto
	 * @param carCont - Caracteristica a adicionar
	 * @requires carCont != null
	 */
	public void adicionaCaracteristica(CaracteristicaContexto carCont) {
		carcons.put(carCont.nomeCaracteristica(), carCont);
		carCont.addObserver(this);
	}

	/**
	 * Obtem a designacao do contexto
	 * @return Designacao do contexto
	 */
	public String obtemDesignacao() {
		return designacao;
	}

	/**
	 * Obtem uma caracteristica do contexto
	 * @param nome - Nome da caracteristica a obter
	 * @return A caracteristica com o nome indicado
	 * @requires nome != null
	 */
	public CaracteristicaContexto obtemCaracteristica(String nome) {
		return carcons.get(nome);
	}

	/**
	 * Obtem todas as caracteristicas do contexto
	 * @return Todas as caracteristicas do contexto
	 */
	public Iterable<CaracteristicaContexto> obtemTodasCaracteristicas() {
		return carcons.values();
    }

	/**
	 * Obtem as caracteristicas do contexto que tem unidades de medida associadas
	 * @return As caracteristicas do contexto que tem unidades de medida associadas
	 */
	public List<String> obtemCaracteristicaUnidades() {
		List<String> result = new ArrayList<>();
        for (CaracteristicaContexto cc : obtemTodasCaracteristicas()) {
            String desig = cc.nomeCaracteristica();
            String uni = cc.obterUnidadeCorrente() != null ? cc.obterUnidadeCorrente() : "Unidade não definida";
            result.add(desig + " - " + uni);
        }
        return result;
	}

	/**
	 * Adiciona um observador a este contexto
	 * @param utilizador - Observador a adicionar
	 * @requires utilizador != null
	 */
	public void addObserver(Utilizador utilizador) {
		support.addPropertyChangeListener(utilizador);
	}

	// no caso de evt.getNewValue() ser tipo domain.alertas.IEventoAlerta deve
	// acrescentar-se a designacao do contexto a esse eventoalerta e notificar os
	// observadores do contexto com o evento ja aleterado
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (evt.getNewValue() instanceof IEventoAlerta) {
			IEventoAlerta alerta = (IEventoAlerta) evt.getNewValue();
			alerta.adicionaContexto(this.designacao);
			// not sure
			support.firePropertyChange("alertaModificada", null, alerta);
		}
	}

}

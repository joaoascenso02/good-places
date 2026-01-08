package domain;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.HashMap;
import java.util.Map;

import domain.alertas.AlertaAdapterFactory;
import domain.alertas.IAlertaAdapter;
import domain.alertas.IEventoAlerta;

/**
 * Classe que define um utilizador do sistema
 */
public abstract class Utilizador implements PropertyChangeListener {

	private String nome, pwd, email;
	private Map<String, Contexto> contextosAssociado;

	/**
	 * Construtor
	 * @param nome - Nome do utilizador
	 * @requires nome != null
	 */
	public Utilizador(String nome) {
		contextosAssociado = new HashMap<>();
		this.nome = nome;
	}

	/**
	 * Define a password do utilizador
	 * @param pwd2 - Password a definir
	 * @requires pwd2 != null
	 */
	public void definirPassword(String pwd2) {
		pwd = pwd2;
	}

	/**
	 * Obtem o nome do utilizador
	 * @return Nome do utilizador
	 */
	public String obtemNome() {
		return nome;
	}

	/**
	 * Obtem o email do utilizador
	 * @return Email do utilizador
	 */
	public String obtemPassword() {
		return pwd;
	}

	/**
	 * Verifica se a password dada é a correta
	 * @param pwd2 - Password a verificar
	 * @return true se a password dada é a correta, false caso contrário
	 * @requires pwd2 != null
	 */
	public boolean pwdCorreta(String pwd2) {
		return pwd2.equals(pwd);
	}

	/**
	 * Associa um contexto ao utilizador
	 * @param contCorr - Contexto a associar
	 * @requires contCorr != null
	 */
	public void ficasAssociado(Contexto contCorr) {
		contextosAssociado.put(contCorr.obtemDesignacao(), contCorr);
		contCorr.addObserver(this);
	}

	/**
	 * Obtem os contextos associados ao utilizador
	 * @return Contextos associados ao utilizador
	 */
	public Iterable<String> nomesContextosAssociados() {
		return contextosAssociado.keySet();
	}

	/**
	 * Verifica se um dado contexto está associado ao utilizador
	 * @param contexto - Contexto a verificar
	 * @return true se o contexto está associado ao utilizador, false caso contrário
	 * @requires contexto != null
	 */
	public boolean estaAssociado(Contexto contexto) {
        return contextosAssociado.containsKey(contexto.obtemDesignacao());
    }

	// no caso de evt.getNewValue() ser tipo domain.alertas.IEventoAlerta deve pedir
	// um domain.alertas.IAlertaAdapter à domain.alertas.AlertaAdapterFactory e
	// invocar o seu metodo enviaAlerta dado como valores para os parametros o
	// proprio utilizador e o evento que acabou de receber
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (evt.getNewValue() instanceof IEventoAlerta) {
			IEventoAlerta alerta = (IEventoAlerta) evt.getNewValue();
			IAlertaAdapter alertaAdapter = AlertaAdapterFactory.getInstance().getAdapter();
			alertaAdapter.enviaAlerta(this, alerta);
		}
	}
}

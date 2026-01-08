package domain;


import domain.handlers.CriarCaracteristicaHandler;
import domain.handlers.LoginHandler;
import domain.handlers.LogoutHandler;
import domain.handlers.RecolherDadosHandler;
import domain.interfaces.ICriarCaracteristicaHandler;
import domain.interfaces.IGoodPlaces;
import domain.interfaces.ILoginHandler;
import domain.interfaces.ILogoutHandler;
import domain.interfaces.IRecolherDadosHandler;
import services.SessionManager;

/**
 * Classe que define o objeto inicial da aplicacao
 *
 * @author ADS
 */
public class GoodPlaces implements IGoodPlaces {
	private CatalogoDescricaoCaracteristicas catDescrCaract;
	private CatalogoContextos catContexts;
	private CatalogoUtilizadores catUser;
	private CatalogoTiposSensor catTiposSensor;
	private CatalogoUnidades catUnidades;

    /**
     * Construtor
     */
	public GoodPlaces() {
    	catUser = new CatalogoUtilizadores();       // Ja' sao criados alguns utilizadore
    	catUnidades = new CatalogoUnidades();       // Ja' sao criadas algumas unidades
    	catTiposSensor = new CatalogoTiposSensor();
    	catDescrCaract = new CatalogoDescricaoCaracteristicas();
    	catContexts = new CatalogoContextos();
    	// Criar alguns objetos necessarios para testar os casos de uso UC6
    	// e UC11 porque os outros casos de uso não estao ainda implementados:
    	catTiposSensor.loadSomeTipoSensor(catUnidades); // Cria 4 Tipos de sensor e sensores associados
    	catDescrCaract.loadSomeDescCar(catTiposSensor, catUnidades);  // Cria 2 caracteristicas
    	catContexts.loadSomeContexts(catDescrCaract, catUser);   // Cria dois contextos
    }

	@Override
	public String obtemTipoUserAutenticado() {
		return getAuthenticatedUser().getClass().getName().substring(7);
	}

	/**
	 * Obtem o utilizador autenticado
	 * @return Utilizador autenticado
	 */
	private Object getAuthenticatedUser() {
		String username = SessionManager.getInstance().getAuthenticatedUser();
		if (username != null) {
			return catUser.obtemUtilizador(username);
		}
		return null;
	}

	/**
	 * Obtem o handler de login
	 * @return Handler de login
	 */
	@Override
	public ILoginHandler obtemLoginHandler() {
		return new LoginHandler(catUser);
	}

	/**
	 * Obtem o handler de logout
	 * @return Handler de logout
	 */
	@Override
	public ICriarCaracteristicaHandler obtemCriarCaracteristicaHandler() {
		Utilizador user = (Utilizador) getAuthenticatedUser();
		if (user != null && user instanceof Tecnico) {
			return new CriarCaracteristicaHandler(catUnidades, catDescrCaract, catTiposSensor);
		}
		throw new UnsupportedOperationException("Utilizador nao esta autorizado a criar caracteristicas");
	}

	/**
	 * Obtem o handler da recolha de dados
	 * @return Handler da recolha de dados
	 */
	@Override
	public IRecolherDadosHandler obtemRecolherDadosHandler() {
		Utilizador user = (Utilizador) getAuthenticatedUser();
		if (user != null && user instanceof Tecnico) {
			return new RecolherDadosHandler(user, catContexts);
		}
		throw new UnsupportedOperationException("Utilizador nao esta autorizado a recolher dados");
	}

	/**
	 * Obtem o handler de logout
	 * @return Handler de logout
	 */
	@Override
	public ILogoutHandler obtemLogoutHandler() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'obtemLogoutHandler'");
	}

	/**
	 * Obtem o catalogo de unidades
	 * @return Catalogo de unidades
	 */
	public CatalogoUnidades obtemCatalogoUnidades() {
		return catUnidades;
	}

}

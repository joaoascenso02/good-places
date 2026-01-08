package domain.handlers;

import domain.CatalogoUtilizadores;
import domain.Utilizador;
import domain.interfaces.ILoginHandler;
import services.SessionManager;

public class LoginHandler implements ILoginHandler {

    private CatalogoUtilizadores catalogoUtilizadores;

    public LoginHandler(CatalogoUtilizadores catalogoUtilizadores) {
        this.catalogoUtilizadores = catalogoUtilizadores;
    }

    @Override
    public boolean login(String nome, String pwd) {
        Utilizador utilizador = catalogoUtilizadores.obtemUtilizador(nome);
        if (utilizador != null && utilizador.pwdCorreta(pwd)) {
            SessionManager sessionManager = SessionManager.getInstance();
            sessionManager.createSession(nome);
            return true;
        }
        return false;
    }

}

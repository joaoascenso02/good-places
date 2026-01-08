package domain.handlers;

import java.util.ArrayList;
import java.util.List;

import domain.CaracteristicaContexto;
import domain.CatalogoContextos;
import domain.Contexto;
import domain.Utilizador;
import domain.interfaces.IRecolherDadosHandler;

public class RecolherDadosHandler implements IRecolherDadosHandler{

    private Utilizador user;
    private CatalogoContextos catContexts;
    private Contexto contextoCorrente;
    private CaracteristicaContexto caractContextoCorrente;

    public RecolherDadosHandler(Utilizador user, CatalogoContextos catContexts) {
        this.user = user;
        this.catContexts = catContexts;
    }

    @Override
    public Iterable<String> iniciarRecolha() {
        List<String> contextNames = new ArrayList<>();
        if (user != null) {
            for (String contextName : user.nomesContextosAssociados()) {
                contextNames.add(contextName);
            }
        }
        return contextNames;
    }

    @Override
    public boolean indicarContexto(String nome) {
        Contexto contexto = catContexts.obtemContexto(nome);
        if (contexto != null && user.estaAssociado(contexto)) {
            contextoCorrente = contexto;
            return true;
        }
        return false;
    }

    @Override
    public boolean indicarCaracteristica(String nome, String unidade) {
        if (contextoCorrente == null) {
            return false;
        }
        CaracteristicaContexto cc = contextoCorrente.obtemCaracteristica(nome);
        if (cc != null) {
            if(cc.definitUnidadeCorrenteLeitura(unidade)) {
                caractContextoCorrente = cc;
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterable<String> obtemCaracteristicasUnidades() {
        if (contextoCorrente != null) {
            return contextoCorrente.obtemCaracteristicaUnidades();
        }
        return new ArrayList<>();
    }

    @Override
    public void indicarLeitura(int ano, int mes, int dia, double valor) {
        if (caractContextoCorrente != null) {
            caractContextoCorrente.registarLeitura(ano, mes, dia, valor);
        }
    }

    @Override
    public void cancelar() {
        contextoCorrente = null;
        caractContextoCorrente = null;
    }

}

package domain.alertas;

import domain.Utilizador;

public interface IAlertaAdapter {

    // provoca o envio de uma mensagem de alerta ao utilizador u, com a informacao
    // disponivel sobre o evento ev
    void enviaAlerta(Utilizador u, IEventoAlerta ev);

}

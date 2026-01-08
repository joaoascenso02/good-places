package domain.alertas;

import domain.Utilizador;

public class SysOutAlertaAdapter implements IAlertaAdapter{

    //  construírem mensagens de alerta e as tornarem acessíveis ao utilizador u a primeira classe escreve os alertas no standard output 
    // tornarem acessíveis ao utilizador u; a primeira classe escreve os alertas no standard output exemplo na imagem
    @Override
    public void enviaAlerta(Utilizador u, IEventoAlerta ev) {
        System.out.println("------ ALERTA para " + u.obtemNome() + " - " + ev.mensagem() + " ------");
        System.out.println("Data: " + ev.ano() + "/" + ev.mes() + "/" + ev.dia() +
                        "    Contexto: " + ev.contexto() +
                        "    Caracteristica: " + ev.caracteristica());
        System.out.println("Valor lido: " + ev.valor() + ev.unidade());
        System.out.println("---------------------------------------------------");
    }

}

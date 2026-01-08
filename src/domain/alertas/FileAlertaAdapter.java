package domain.alertas;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import domain.Utilizador;

public class FileAlertaAdapter implements IAlertaAdapter {

    // acrescenta os alertas a um ficheiro de texto com o nome do utilizador u,
    // guardado na raiz do projeto (ver no exemplo do TextClient o texto a ser
    // produzido)
    @Override
    public void enviaAlerta(Utilizador u, IEventoAlerta ev) {
        String filename = u.obtemNome() + ".txt";
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(filename, true)))) {
            out.println("------ ALERTA para " + u.obtemNome() + " - " + ev.mensagem() + " ------");
            out.println("Data: " + ev.ano() + "/" + ev.mes() + "/" + ev.dia() +
                        "    Contexto: " + ev.contexto() +
                        "    Caracteristica: " + ev.caracteristica());
            out.println("Valor lido: " + ev.valor() + ev.unidade());
            out.println("---------------------------------------------------");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

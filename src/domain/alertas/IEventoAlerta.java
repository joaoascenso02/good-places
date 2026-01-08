package domain.alertas;

public interface IEventoAlerta {

    // devolvem a data e o valor da leitura que deu origem ao alerta
    int ano();

    int mes();

    int dia();

    double valor();

    // devolve designacao de unidade de medida em que foi feita a leitura que deu
    // origem ao alerta
    String unidade();

    // devolve desigancao da caracteristica em que foi feita a leitura que deu
    // origem ao alerta
    String caracteristica();

    // devolve designcao do contexto em que foi feita a leitura que deu origem ao
    // alerta
    String contexto();

    // devolve a mensagem associada ao alerta (no caso de leituras fora do normal
    // tera a indicação se foi acima ou abaixo dos valores de refrencia)
    String mensagem();

    // permite registar a designacao do contexto para o qual foi feita a leitura que
    // deu origem ao alerta
    void adicionaContexto(String contexto);
}

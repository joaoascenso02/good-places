package domain.alertas;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

// singleton, no construtor ler a valor da propriedade "alertaAdapter" do ficheiro de propriedades "configuracao.propriedades"
// que esta na raiz da aplicacao; este valor representa o nome da classe que deve ser instaciada para obter o adaptador
// de envio de alertas a ser utilizado durante a execucao da aplicacao - no caso de nao ser possivel criar essa instancia 
//deve ser criada uma instancia de SysOutAlertaAdapter; os adaptadores estao guardados no pacote domain.alertas
public class AlertaAdapterFactory {

    private static AlertaAdapterFactory instance;
    private IAlertaAdapter adapter;

    private AlertaAdapterFactory() {
        loadAdapter();
    }

    public static AlertaAdapterFactory getInstance() {
        if (instance == null) {
            instance = new AlertaAdapterFactory();
        }
        return instance;
    }

    private void loadAdapter() {
        Properties props = new Properties();

        try {
            props.load(new FileInputStream("configuracao.properties"));
            String propsValue = props.getProperty("alertaAdapter");

            Class<?> adapterClass = Class.forName("domain.alertas." + propsValue);
            Constructor<IAlertaAdapter> constructor = (Constructor<IAlertaAdapter>) adapterClass
                    .getDeclaredConstructor();
            this.adapter = constructor.newInstance();
        } catch (IOException | ClassNotFoundException | NoSuchMethodException | SecurityException
                | InstantiationException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e) {
            System.err.println("Error loading adapter, defaulting to SysOutAlertaAdapter");
            this.adapter = new SysOutAlertaAdapter();
            e.printStackTrace();
        }
    }

    public IAlertaAdapter getAdapter() {
        return adapter;
    }

}

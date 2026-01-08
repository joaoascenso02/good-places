package domain.handlers;

import domain.CatalogoDescricaoCaracteristicas;
import domain.CatalogoTiposSensor;
import domain.CatalogoUnidades;
import domain.DescricaoCaracteristica;
import domain.TipoSensor;
import domain.UnidadeMedida;
import domain.interfaces.ICriarCaracteristicaHandler;

public class CriarCaracteristicaHandler implements ICriarCaracteristicaHandler {

    public CatalogoUnidades catUnidades;
    public CatalogoDescricaoCaracteristicas catDescrCaract;
    private CatalogoTiposSensor catTiposSensor;
    private String designacaoCorrente;
    private TipoSensor tipoSensorCorrente;
    private UnidadeMedida unidadeCorrente;

    public CriarCaracteristicaHandler(CatalogoUnidades catUnidades, CatalogoDescricaoCaracteristicas catDescrCaract, CatalogoTiposSensor catTiposSensor) {
        this.catUnidades = catUnidades;
        this.catDescrCaract = catDescrCaract;
        this.catTiposSensor = catTiposSensor;
    }

    @Override
    public boolean criarCaracteristica(String desig) {
        if (catDescrCaract.existeCaracteristica(desig)) {
            return false;
        }
        this.designacaoCorrente = desig;
        return true;
    }

    @Override
    public Iterable<String> obterTiposSensor() {
        return catTiposSensor.nomesTiposSensor();
    }

    @Override
    public boolean indicarTipoSensor(String tipo) {
        TipoSensor ts = catTiposSensor.obtemTipoSensor(tipo);
        if (ts != null) {
            this.tipoSensorCorrente = ts;
            return true;
        }
        return false;
    }

    @Override
    public Iterable<String> obterUnidadesMedida() {
        return tipoSensorCorrente.obtemNomesUnidades();
    }

    @Override
    public boolean indicarUnidade(String abrev) {
        UnidadeMedida uni = catUnidades.obtemUnidade(abrev);
        if(uni != null) {
            this.unidadeCorrente = uni;
            return true;
        }
        return false;
    }

    @Override
    public void confirmar() {
        if (designacaoCorrente != null && tipoSensorCorrente != null && unidadeCorrente != null) {
            DescricaoCaracteristica caracteristica = new DescricaoCaracteristica(designacaoCorrente);
            caracteristica.associaTipoSensor(tipoSensorCorrente);
            caracteristica.defineUnidadeMedida(unidadeCorrente);
            catDescrCaract.adicionaCaracteristica(caracteristica);
            reset();
        } else {
            throw new IllegalStateException("caracteristica, tipo de sensor ou unidade de medida nao foram corretamente defenidos");
        }
    }

    private void reset() {
        this.designacaoCorrente = null;
        this.tipoSensorCorrente = null;
        this.unidadeCorrente = null;
    }

    @Override
    public void cancelar() {
        reset();
    }

}

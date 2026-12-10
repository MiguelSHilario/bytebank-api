package br.com.bytebank.api.config;

public final class ConfiguracaoAplicacao {

    private static final ConfiguracaoAplicacao INSTANCE =
            new ConfiguracaoAplicacao();

    private final String nomeSistema;
    private final String versao;

    private ConfiguracaoAplicacao() {
        this.nomeSistema = "ByteBank API";
        this.versao = "1.0.0";
    }

    public static ConfiguracaoAplicacao getInstance() {
        return INSTANCE;
    }

    public String getNomeSistema() {
        return nomeSistema;
    }

    public String getVersao() {
        return versao;
    }
}

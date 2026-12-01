
package br.com.brecho.api.model.midia;

public record DadosListagemMidia(
    Integer midiaId,
    String url,
    TipoMidia tipo
) {
    public DadosListagemMidia(Midia midia) {
        this(
            midia.getMidiaId(),
            midia.getUrl(),
            midia.getTipo()
        );
    }
}

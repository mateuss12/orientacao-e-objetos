package dominio;

public interface Exportavel {
    String exportarJson();

    default  void imprimirAuditoriaExportação() {
        IO.println("[AUDITORIA] Informações pronta para serem exportadas");
    }
}

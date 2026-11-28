package ecommerce.api.home.living.senai.model.enums;

public enum PerfilAcesso {
    ADMIN("admin"),
    USUARIO("usuario"),
    FUNCIONARIO("funcionario");

    private final String descricao;

    private PerfilAcesso(String descricao){
        this.descricao = descricao;
    }

    public String getPegarPerfilAcesso(){
        return descricao;
    }
}

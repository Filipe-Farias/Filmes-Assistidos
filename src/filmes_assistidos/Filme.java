package filmes_assistidos;

public class Filme {
    private String nome;
    private String classificacao;
    private String descricao;
    
    public Filme(String nome, String classificacao, String descricao){
        this.nome=nome;
        this.classificacao=classificacao;
        this.descricao=descricao;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(){
        this.nome=nome;
    }
    
    public String getClassificacao(){
        return classificacao;
    }
    
    public void setClassificacao(){
        this.classificacao=classificacao;
    }
    
    public String getDescricao(){
        return descricao;
    }
    
    public void setDescricao(){
        this.descricao=descricao;
    }
}

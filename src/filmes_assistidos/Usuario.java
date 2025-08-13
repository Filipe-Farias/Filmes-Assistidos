
package filmes_assistidos;

public class Usuario {
    private String nome;
    private String idade;
    
    public Usuario(String nome, String idade){
        this.nome=nome;
        this.idade=idade;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(){
        this.nome=nome;
    }
    
    public String getIdade(){
        return idade;
    }
    
    public void setIdade(){
        this.idade=idade;
    }
   
}

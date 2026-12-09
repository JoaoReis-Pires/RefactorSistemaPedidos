package refatorar;

public class Endereco {
    public String rua;
    public String cidade;
    public String cep;

    public Endereco(String rua, String cidade, String cep) {
        this.rua = rua;
        this.cidade = cidade;
        this.cep = cep;
    }

    public String getRua() {
        return rua;
    }

    public String getCidade() {
        return cidade;
    }

    public String getCep() {
        return cep;
    }

    public void imprimeEndereco(){
        System.out.println("ENDERECO: " + this.rua + ", " + this.cidade + " - " + this.cep);
    }
}

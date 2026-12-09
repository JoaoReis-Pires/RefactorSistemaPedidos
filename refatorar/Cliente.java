package refatorar;

public class Cliente {
    public String nome;
    public String email;
    public String cpf;

    public Cliente(String nome, String email, String cpf) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public void imprimeDados(){
        System.out.println("CLIENTE: " + this.nome);
        System.out.println("EMAIL: " + this.email);
        System.out.println("CPF: " + this.cpf);
    }
}

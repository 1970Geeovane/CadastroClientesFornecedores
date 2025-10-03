public class Cliente extends Pessoa {
    private String cpf;

    public Cliente(String nome, String telefone, String email, String logradouro, String numero, String complemento, String bairro, String cidade, String estado, String cep, String cpf) {
        super(nome, telefone, email, logradouro, numero, complemento, bairro, cidade, estado, cep);
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
}
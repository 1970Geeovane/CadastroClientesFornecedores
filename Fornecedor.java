public class Fornecedor extends Pessoa {
    private String cnpj;

    public Fornecedor(String nome, String telefone, String email, String logradouro, String numero, String complemento, String bairro, String cidade, String estado, String cep, String cnpj) {
        super(nome, telefone, email, logradouro, numero, complemento, bairro, cidade, estado, cep);
        this.cnpj = cnpj;
    }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
}
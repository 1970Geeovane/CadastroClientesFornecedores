import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public abstract class JanelaDadosPessoa extends JDialog {
    protected JTextField txtNome, txtTelefone, txtEmail, txtLogradouro, txtNumero,
                         txtComplemento, txtBairro, txtCidade, txtCep;
    protected JComboBox<String> cbEstado;
    protected DefaultTableModel modeloTabelaPai;
    protected int linhaSelecionada = -1;

    // Construtor unificado para Adicionar e Editar
    public JanelaDadosPessoa(Frame janelaPai, String titulo, DefaultTableModel modeloTabela, int linha) {
        super(janelaPai, titulo, true);
        this.modeloTabelaPai = modeloTabela;
        this.linhaSelecionada = linha;
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelForm = new JPanel(new GridLayout(0, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtNome = new JTextField();
        txtTelefone = new JTextField();
        txtEmail = new JTextField();
        txtLogradouro = new JTextField();
        txtNumero = new JTextField();
        txtComplemento = new JTextField();
        txtBairro = new JTextField();
        txtCidade = new JTextField();
        txtCep = new JTextField();

        String[] estados = {"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
                           "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN",
                           "RS", "RO", "RR", "SC", "SP", "SE", "TO"};
        cbEstado = new JComboBox<>(estados);

        // Controla a ordem de adição dos campos
        adicionarCamposComuns(painelForm);      // Adiciona Nome
        adicionarCamposEspecificos(painelForm); // Adiciona CPF ou CNPJ
        adicionarCamposEndereco(painelForm);    // Adiciona o resto

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOk = new JButton("OK");
        JButton btnCancelar = new JButton("Cancelar");

        painelBotoes.add(btnOk);
        painelBotoes.add(btnCancelar);

        add(painelForm, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnOk.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());

        // Preenche os dados DEPOIS que todos os componentes foram inicializados
        preencherDados(linhaSelecionada);
    }

    protected void adicionarCamposComuns(JPanel painel) {
        painel.add(new JLabel("Nome:"));
        painel.add(txtNome);
        // O campo específico (CPF/CNPJ) será adicionado pelas subclasses
    }

    protected void adicionarCamposEndereco(JPanel painel) {
        painel.add(new JLabel("Telefone:"));
        painel.add(txtTelefone);
        painel.add(new JLabel("Email:"));
        painel.add(txtEmail);
        painel.add(new JLabel("Logradouro:"));
        painel.add(txtLogradouro);
        painel.add(new JLabel("Número:"));
        painel.add(txtNumero);
        painel.add(new JLabel("Complemento:"));
        painel.add(txtComplemento);
        painel.add(new JLabel("Bairro:"));
        painel.add(txtBairro);
        painel.add(new JLabel("Cidade:"));
        painel.add(txtCidade);
        painel.add(new JLabel("Estado:"));
        painel.add(cbEstado);
        painel.add(new JLabel("CEP:"));
        painel.add(txtCep);
    }

    protected abstract void preencherDados(int linha);
    protected abstract void adicionarCamposEspecificos(JPanel painel);
    protected abstract void salvar();
}
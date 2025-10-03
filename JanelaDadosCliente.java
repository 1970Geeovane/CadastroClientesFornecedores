import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class JanelaDadosCliente extends JanelaDadosPessoa {
    private JTextField txtCpf;

    // Construtor que serve para Adicionar e Editar
    public JanelaDadosCliente(JFrame janelaPai, DefaultTableModel modeloTabela, int linha) {
        // Se 'linha' for -1, é uma adição. Caso contrário, é uma edição.
        super(janelaPai, "Dados do Cliente", modeloTabela, linha);
    }

    @Override
    protected void adicionarCamposEspecificos(JPanel painel) {
        txtCpf = new JTextField();
        painel.add(new JLabel("CPF:"));
        painel.add(txtCpf);
    }

    @Override
    protected void preencherDados(int linha) {
        // Este método é chamado apenas na edição
        if (linha != -1) {
            txtNome.setText((String) modeloTabelaPai.getValueAt(linha, 0));
            txtCpf.setText((String) modeloTabelaPai.getValueAt(linha, 1));
            txtTelefone.setText((String) modeloTabelaPai.getValueAt(linha, 2));
            txtEmail.setText((String) modeloTabelaPai.getValueAt(linha, 3));
            txtCidade.setText((String) modeloTabelaPai.getValueAt(linha, 4));
            cbEstado.setSelectedItem(modeloTabelaPai.getValueAt(linha, 5));
        }
    }

    @Override
    protected void salvar() {
        // Cria um objeto Cliente (boa prática)
        Cliente cliente = new Cliente(
            txtNome.getText(), txtTelefone.getText(), txtEmail.getText(),
            txtLogradouro.getText(), txtNumero.getText(), txtComplemento.getText(),
            txtBairro.getText(), txtCidade.getText(), (String) cbEstado.getSelectedItem(),
            txtCep.getText(), txtCpf.getText()
        );

        // Prepara os dados para a linha da tabela
        Object[] dadosLinha = {
            cliente.getNome(), cliente.getCpf(), cliente.getTelefone(),
            cliente.getEmail(), cliente.getCidade(), cliente.getEstado()
        };

        if (linhaSelecionada == -1) { // Se é -1, estamos adicionando
            modeloTabelaPai.addRow(dadosLinha);
        } else { // Caso contrário, estamos editando a linha existente
            for (int i = 0; i < dadosLinha.length; i++) {
                modeloTabelaPai.setValueAt(dadosLinha[i], linhaSelecionada, i);
            }
        }
        dispose(); // Fecha a janela de dados
    }
}
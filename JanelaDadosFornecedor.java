import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class JanelaDadosFornecedor extends JanelaDadosPessoa {
    private JTextField txtCnpj;

    // Construtor que serve para Adicionar e Editar
    public JanelaDadosFornecedor(JFrame janelaPai, DefaultTableModel modeloTabela, int linha) {
        super(janelaPai, "Dados do Fornecedor", modeloTabela, linha);
    }

    @Override
    protected void adicionarCamposEspecificos(JPanel painel) {
        txtCnpj = new JTextField();
        painel.add(new JLabel("CNPJ:"));
        painel.add(txtCnpj);
    }

    @Override
    protected void preencherDados(int linha) {
        // Este método é chamado apenas na edição
        if (linha != -1) {
            txtNome.setText((String) modeloTabelaPai.getValueAt(linha, 0));
            txtCnpj.setText((String) modeloTabelaPai.getValueAt(linha, 1));
            txtTelefone.setText((String) modeloTabelaPai.getValueAt(linha, 2));
            txtEmail.setText((String) modeloTabelaPai.getValueAt(linha, 3));
            txtCidade.setText((String) modeloTabelaPai.getValueAt(linha, 4));
            cbEstado.setSelectedItem(modeloTabelaPai.getValueAt(linha, 5));
        }
    }

    @Override
    protected void salvar() {
        Fornecedor fornecedor = new Fornecedor(
            txtNome.getText(), txtTelefone.getText(), txtEmail.getText(),
            txtLogradouro.getText(), txtNumero.getText(), txtComplemento.getText(),
            txtBairro.getText(), txtCidade.getText(), (String) cbEstado.getSelectedItem(),
            txtCep.getText(), txtCnpj.getText()
        );

        Object[] dadosLinha = {
            fornecedor.getNome(), fornecedor.getCnpj(), fornecedor.getTelefone(),
            fornecedor.getEmail(), fornecedor.getCidade(), fornecedor.getEstado()
        };

        if (linhaSelecionada == -1) { // Adicionando
            modeloTabelaPai.addRow(dadosLinha);
        } else { // Editando
            for (int i = 0; i < dadosLinha.length; i++) {
                modeloTabelaPai.setValueAt(dadosLinha[i], linhaSelecionada, i);
            }
        }
        dispose();
    }
}

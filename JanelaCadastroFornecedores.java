import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class JanelaCadastroFornecedores extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public JanelaCadastroFornecedores() {
        super("Cadastro de Fornecedores");
        setSize(800, 600);
        setLocationRelativeTo(null);

        String[] colunas = {"Nome", "CNPJ", "Telefone", "Email", "Cidade", "Estado"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modeloTabela);

        JPanel painelBotoes = new JPanel();
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnAdicionar.addActionListener(e -> abrirJanelaDadosFornecedor(-1));

        btnEditar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada != -1) {
                abrirJanelaDadosFornecedor(linhaSelecionada);
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um fornecedor para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnExcluir.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada != -1) {
                int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este fornecedor?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
                if (confirmacao == JOptionPane.YES_OPTION) {
                    modeloTabela.removeRow(linhaSelecionada);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um fornecedor para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    private void abrirJanelaDadosFornecedor(int linha) {
        JanelaDadosFornecedor janelaDados = new JanelaDadosFornecedor(this, modeloTabela, linha);
        janelaDados.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class JanelaCadastroClientes extends JFrame {
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public JanelaCadastroClientes() {
        super("Cadastro de Clientes");
        setSize(800, 600);
        setLocationRelativeTo(null);

        String[] colunas = {"Nome", "CPF", "Telefone", "Email", "Cidade", "Estado"};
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

        btnAdicionar.addActionListener(e -> abrirJanelaDadosCliente(-1));

        btnEditar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada != -1) {
                abrirJanelaDadosCliente(linhaSelecionada);
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um cliente para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnExcluir.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada != -1) {
                int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este cliente?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
                if (confirmacao == JOptionPane.YES_OPTION) {
                    modeloTabela.removeRow(linhaSelecionada);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    private void abrirJanelaDadosCliente(int linha) {
        JanelaDadosCliente janelaDados = new JanelaDadosCliente(this, modeloTabela, linha);
        janelaDados.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal extends JFrame {

    public JanelaPrincipal() {
        super("Sistema de Cadastro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 40));
        JButton btnClientes = new JButton("Cadastrar Clientes");
        JButton btnFornecedores = new JButton("Cadastrar Fornecedores");

        btnClientes.setPreferredSize(new Dimension(180, 50));
        btnFornecedores.setPreferredSize(new Dimension(180, 50));

        painel.add(btnClientes);
        painel.add(btnFornecedores);

        add(painel);

        btnClientes.addActionListener(e -> {
            JanelaCadastroClientes janela = new JanelaCadastroClientes();
            janela.setVisible(true);
        });
        
        btnFornecedores.addActionListener(e -> {
            JanelaCadastroFornecedores janela = new JanelaCadastroFornecedores();
            janela.setVisible(true);
        });
    }
}

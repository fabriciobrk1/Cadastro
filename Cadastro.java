import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Cadastro {
    private String nome;
    private String senha;
    private String cpf;

    
    public Cadastro(String nome, String senha, String cpf) {
        this.nome = nome;
        this.senha = senha;
        this.cpf = cpf;
    }

    
    public String validar() {
        if (!validarNome(nome)) {
            return "Nome inválido: o campo não pode estar vazio.";
        }

        if (!validarSenha(senha)) {
            return "Senha inválida: deve ter pelo menos 8 caracteres e conter letra e número.";
        }

        if (!validarCpf(cpf)) {
            return "CPF inválido: deve conter exatamente 11 dígitos numéricos.";
        }

        return "✅ Dados válidos!";
    }

    private boolean validarNome(String nome) {
        return nome != null && !nome.trim().isEmpty();
    }

    private boolean validarSenha(String senha) {
        if (senha == null) return false;
        return senha.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$");
    }

    private boolean validarCpf(String cpf) {
        if (cpf == null) return false;
        return cpf.matches("^\\d{11}$");
    }

    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro de Usuário");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblNome = new JLabel("Nome:");
        JTextField txtNome = new JTextField();

        JLabel lblSenha = new JLabel("Senha:");
        JPasswordField txtSenha = new JPasswordField();

        JLabel lblCpf = new JLabel("CPF:");
        JTextField txtCpf = new JTextField();

        JButton btnValidar = new JButton("Validar");
        JLabel lblResultado = new JLabel("");

        frame.add(lblNome);
        frame.add(txtNome);
        frame.add(lblSenha);
        frame.add(txtSenha);
        frame.add(lblCpf);
        frame.add(txtCpf);
        frame.add(new JLabel("")); 
        frame.add(btnValidar);
        frame.add(new JLabel("Resultado:"));
        frame.add(lblResultado);

        
        btnValidar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText();
                String senha = new String(txtSenha.getPassword());
                String cpf = txtCpf.getText();

                Cadastro usuario = new Cadastro(nome, senha, cpf);
                String resultado = usuario.validar();

                
                if (resultado.contains("✅")) {
                    lblResultado.setForeground(new Color(0, 128, 0));
                } else {
                    lblResultado.setForeground(Color.RED);
                }

                lblResultado.setText(resultado);
            }
        });

        frame.setVisible(true);
    }
}

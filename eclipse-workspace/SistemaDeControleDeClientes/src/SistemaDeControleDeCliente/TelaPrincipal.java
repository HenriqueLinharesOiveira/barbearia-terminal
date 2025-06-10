package SistemaDeControleDeCliente;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;



@SuppressWarnings("serial")
public class TelaPrincipal extends JFrame {

	private JTextField nomeField, emailField, telefoneField, cpfField;
	private JButton salvarBtn;
	private JTable tabela;
	
	public TelaPrincipal() {
		setTitle("Cadastro de clientes");
		setSize(600,400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		JPanel painelCadastro = new JPanel(new GridLayout(10,5));
		
		JLabel titulo =  new JLabel("controle de clientes", JLabel.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 24));
		titulo.setForeground(new Color(0,0,0));
		
		nomeField = new JTextField();
		emailField = new JTextField();
		telefoneField = new JTextField();
		cpfField = new JTextField();
		
		salvarBtn = new JButton("Salva");
		painelCadastro.add(new JLabel("Nome:"));
		painelCadastro.add(nomeField);
		painelCadastro.add(new JLabel("Email:"));
		painelCadastro.add(emailField);
		painelCadastro.add(new JLabel("Telefone:"));
		painelCadastro.add(telefoneField);
		painelCadastro.add(new JLabel("Cpf:"));
		painelCadastro.add(cpfField);
		painelCadastro.add(new JLabel());
		painelCadastro.add(salvarBtn);
		
		add(painelCadastro, BorderLayout.NORTH);
		
		tabela = new JTable();
		add(new JScrollPane(tabela), BorderLayout.CENTER);
		
		salvarBtn.addActionListener(e -> { 
			Cliente c = new Cliente();
			c.setNome(nomeField.getText());
			c.setEmail(emailField.getText());
			c.setTelefone(telefoneField.getText());
			c.setCpf(cpfField.getText());
			
			try {
				new ClienteDao().inserir(c);
				JOptionPane.showMessageDialog(this, "Cliete salve com sucesso!");
				atualizarTabela();
			}catch (Exception ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(this, "Erro ao salvar cliente:" +  ex.getMessage());
			}	
			
		});
		
		atualizarTabela();
	}

	private void atualizarTabela() {
		try{
			List<Cliente> clientes = new ClienteDao().listar();
			String[] coluna  = {"ID", "Nome", "Email", "Telefone", "CPF"};
			String [][] dados = new String [clientes.size()][5];
			
			for (int i = 0; i < clientes.size(); i++) {
				Cliente c = clientes.get(i);
				dados[i][0] = String.valueOf(c.getId());
				dados[i][1] = c.getNome();
				dados[i][2] = c.getEmail();
				dados[i][3] = c.getTelefone();
				dados[i][4] = c.getCpf();
						
			}		
		
		tabela.setModel(new javax.swing.table.DefaultTableModel(dados, coluna	));
		
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}

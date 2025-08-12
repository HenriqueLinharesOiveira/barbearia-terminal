package barbearia.view;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import barbearia.dao.ClienteDAO;
import barbearia.model.Cliente;

public class Menu {
	private static Scanner sc = new Scanner(System.in);
	private static ClienteDAO dao = new ClienteDAO();
	
	public static void exibirMenu() throws SQLException{
		int op;
		do {
		    System.out.println("\n--- Barbearia ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
            case 1 -> cadastrarCliente();
            case 2 -> listarClientes();
            case 0 -> System.out.println("Saindo...");
            default -> System.out.println("Opção inválida!");
			}
		}while(op != 0);
		}


	private static void cadastrarCliente() throws SQLException {
		   System.out.print("Nome: ");
	        String nome = sc.nextLine();
	        System.out.println("Email");
	        String email = sc.nextLine();
	        System.out.print("Telefone: ");
	        String telefone = sc.nextLine();
	        System.out.print("Serviço: ");
	        String servico = sc.nextLine();

	        Cliente c = new Cliente(nome, email, telefone, servico);
	        dao.inserir(c);
	        System.out.println("Cliente cadastrado com sucesso!");
		
	}
	private static void listarClientes()throws SQLException {
	List<Cliente> lista = dao.listarTodos();
	for(Cliente c : lista) {
		 System.out.println(c.getId() + " - " + 
	c.getNome() +
	" - " + c.getTelefone() 
	+ " - " + c.getServico());
	}
  }
}
	


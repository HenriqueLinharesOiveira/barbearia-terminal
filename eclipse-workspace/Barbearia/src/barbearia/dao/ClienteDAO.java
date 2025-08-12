package barbearia.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import barbearia.model.Cliente;
import barbearia.utils.Conexao;

public class ClienteDAO {

	public void inserir(Cliente c) throws SQLException{
		String sql = "INSERT INTO cliente(nome, email, telefone, servico) VALUES (?,?,?,?)";
		
		try(Connection conn = Conexao.conecta();
				PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, c.getNome());
			stmt.setString(2, c.getEmail());
			stmt.setString(3, c.getTelefone());
			stmt.setString(4, c.getServico());
			stmt.executeUpdate();
		}
	}
	
	public List<Cliente> listarTodos() throws SQLException{
		List<Cliente> lista = new ArrayList<>();
		String sql = "SELECT * FROM cliente";
		try(Connection conn = Conexao.conecta();
				Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(sql)){
			while(rs.next()) { 
				Cliente c = new Cliente(sql, sql, sql, sql);
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEmail(rs.getString("email"));
				c.setTelefone(rs.getString("telefone"));
				c.setServico(rs.getString("servico"));
				 lista.add(c);
			}
		}
		return lista;
	}
}

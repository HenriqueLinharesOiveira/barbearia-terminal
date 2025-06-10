package SistemaDeControleDeCliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

class ClienteDao {

	public  void inserir(Cliente c) throws SQLException, ClassNotFoundException{
		String sql = "INSERT INTO cliente(nome,email,telefone,cpf) VALUES(?,?,?,?)";
		try(Connection conn = Conexao.Conectar(); 
				PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1,c.getNome());
			stmt.setString(2,c.getEmail());
			stmt.setString(3,c.getTelefone());
			stmt.setString(4,c.getCpf());
			stmt.executeUpdate();
			
		}
	}
	
	public List<Cliente> listar() throws SQLException, ClassNotFoundException {
		List<Cliente> lista = new ArrayList<>();
		String sql = "SELECT * FROM cliente";
		try(Connection conn = Conexao.Conectar();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)){
			while(rs.next()) {
				Cliente c = new Cliente();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEmail(rs.getString("email"));
				c.setTelefone(rs.getString("telefone"));
				c.setCpf(rs.getString("cpf"));
				lista.add(c);
			}
		}
		return lista;
}
}

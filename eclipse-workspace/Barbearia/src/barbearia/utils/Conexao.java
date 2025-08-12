package barbearia.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	public static Connection conecta() throws SQLException {
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/barbearia", 
				"root", 
				"henrique15");
	}
}

package br.fiap.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static String URL ="jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";
    private static String USER ="rm557483";
    private static String PASS="031205";

    private Conexao(){}

    public static Connection conectar(){
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Erro: "+e.getMessage());
        }
        return null;
    }
}

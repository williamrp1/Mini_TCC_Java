package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    Connection conn = null;
    
    public Connection conectar(){
      String url = "jdbc:mysql://localhost/lan_house_tcc";
      String usuario = "root";
      String senha = "Ak47ws98!";        

    try{
    Class.forName("com.mysql.cj.jdbc.Driver");
  
    conn = DriverManager.getConnection(url,usuario,senha);
        //System.out.println("Sucesso na conexao.");
    return conn;
        }catch (SQLException ex){
    System.out.println("SQLException: "+ex.getMessage());
    return null;
        }catch (Exception ex){
    System.out.println("Erro ao conectar"+ ex);  
    return null;
    }
  }
    
    public Connection desconectar(){
        
        try{
           
        if(conn==null){
            System.out.println("Crie uma conexão primeiro");
        }else{
             conn.close();
             System.out.println("Banco sem conexao!");
        }   
        }catch(SQLException ex){
            System.out.println("Erro ao desconectar" + ex);   
        }
        return null;
    }
}


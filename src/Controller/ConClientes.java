package Controller;

import Model.Clientes;
import Model.Conexao;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;


public class ConClientes {
        Conexao conexao = new Conexao();
    
    
        public void cadastrar(Clientes cliente){
    
        String sql = "INSERT INTO TB_CLI (nome_cli,data_cadastro_cli,tel_cli,cpf_cli)VALUES(?,?,?,?)";
        Conexao conexao = new Conexao();

        try{
            PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
            psmt.setString(1,cliente.getNome());
            psmt.setString(2,cliente.getData_cad());
            psmt.setString(3,cliente.getTel());
            psmt.setString(4,cliente.getCpf());
            psmt.executeUpdate();
            conexao.desconectar();
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Ocorreu um erro: "+ex);
        }
        
        }  
        public Vector listar(){
        Vector lista = new Vector();
        String sql="SELECT nome_cli,data_cadastro_cli,tel_cli,cpf_cli from TB_CLI";
        try{
            PreparedStatement pstmt = conexao.conectar().prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            //percorre os resultados obtidos na consulta sql
            while(rs.next()){
             Clientes cliente = new Clientes();
             cliente.setNome(rs.getString("nome_cli"));
             cliente.setData_cad(rs.getString("data_cadastro_cli"));
             cliente.setTel(rs.getString("tel_cli"));
             cliente.setCpf(rs.getString("cpf_cli"));
             //cada linha será um cliente encontrado
             Vector novalinha = new Vector();
             novalinha.addElement(cliente.getNome());
             novalinha.addElement(cliente.getData_cad());
             novalinha.addElement(cliente.getTel());
             novalinha.addElement(cliente.getCpf());
             lista.addElement(novalinha);
             
            }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        } 
        return lista;
        }
        
        public Clientes pesquisarCPF(String cpf){
            String sql="Select * from TB_CLI where cpf_cli = ?";
            try{
                PreparedStatement pstmt = conexao.conectar().prepareStatement(sql);
                pstmt.setString(1, cpf);
                ResultSet rs = pstmt.executeQuery();
                while(rs.next()){
                //percorre os resultados obtidos na consulta sql
                Clientes cliente = new Clientes();
                cliente.setId(rs.getInt("id_cli"));
                cliente.setNome(rs.getString("nome_cli"));
                cliente.setData_cad(rs.getString("data_cadastro_cli"));
                cliente.setTel(rs.getString("tel_cli"));
                cliente.setCpf(rs.getString("cpf_cli"));
                return cliente;
                }
            }catch(SQLException ex){
                JOptionPane.showMessageDialog(null, ex);
            }
                return null;
        }
        
        public void editar(Clientes cliente){
            String sql = "UPDATE TB_CLI set nome_cli = ?,data_cadastro_cli = ?,tel_cli = ?,cpf_cli = ?"
                    + " where id_cli = ?";
            
            try{
                PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                psmt.setString(1,cliente.getNome());
                psmt.setString(2,cliente.getData_cad());
                psmt.setString(3,cliente.getTel());
                psmt.setString(4,cliente.getCpf());
                psmt.setInt(5, cliente.getId());
                psmt.executeUpdate();
                conexao.desconectar();              
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null,"Ocorreu um erro: " +ex);
            }
        }
        
        
        public void excluir(int id){
            String sql = "DELETE from TB_CLI where id_cli = ?";
            try{
                PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                psmt.setInt(1, id);
                psmt.executeUpdate();
                conexao.desconectar();
            }catch(SQLException ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }

}

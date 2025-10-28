/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

    import Model.Conexao;
    import Model.Controle;
    import java.sql.PreparedStatement;
    import java.sql.SQLException;
    import java.sql.ResultSet;
    import java.util.Vector;
    import javax.swing.JOptionPane;

    public class ConControle {
    Conexao conexao = new Conexao();
    
        public void controlar (Controle controle) {
  
            String sql = "INSERT INTO TB_CONTROLE (tipo_con,preco_con)VALUES (?,?)";
            Conexao conexao = new Conexao();
            
                try{
                    PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                    psmt.setString(1,controle.getTipo());
                    psmt.setFloat(2,controle.getPreco());
                    psmt.executeUpdate();
                    conexao.desconectar();
                }catch(SQLException ex) {
                    JOptionPane.showMessageDialog(null,"Ocorreu um erro:" + ex);
                }
        }
        public Vector listar(){
        Vector listar = new Vector();
            
            String sql="SELECT tipo_con,preco_con from TB_CONTROLE";
            
                try {
                    PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                    ResultSet rs = psmt.executeQuery();
                    
                    while(rs.next()){
                        
                        Controle controle = new Controle(); 
                        controle.setPreco(rs.getFloat("preco_con"));
                        controle.setTipo(rs.getString("tipo_con"));
                        Vector novalinha = new Vector();
                        novalinha.addElement(controle.getPreco());
                        novalinha.addElement(controle.getTipo());
                        listar.addElement(novalinha);
                    }
                    }catch(SQLException ex) {
                            JOptionPane.showMessageDialog(null,ex);
                            }return listar;
                    
                }
        public void excluir(int id){
            String sql = "DELETE from TB_CONTROLE where id_con = ?";
            try{
                PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                psmt.setInt(1, id);
                psmt.executeUpdate();
                conexao.desconectar();
                
                
            }catch(SQLException ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
        public Controle Pesquisar(String cod) {
            String sql="Select * from TB_CONTROLE where id_con = ?";
            
            try {
                PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                psmt.setString(1,cod);
                ResultSet rs = psmt.executeQuery();
                    while(rs.next()) {
                        Controle controle = new Controle();
                        controle.setId(rs.getInt("id_con"));
                        controle.setPreco(rs.getFloat("preco_con"));
                        controle.setTipo(rs.getString("tipo_con"));
                        return controle;
                    }
            }catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,ex);        
            }return null;
            }
        public void Editar(Controle controle) {
            String sql="UPDATE TB_CONTROLE set preco_con = ?, tipo_con = ?"
                    +"where id_con=?";
            
            try {
                PreparedStatement psmt = conexao.conectar().prepareStatement(sql);
                psmt.setFloat(1,controle.getPreco());
                psmt.setString(2,controle.getTipo());
                psmt.setInt(3,controle.getId());
                psmt.executeUpdate();
                conexao.desconectar();
            }catch(SQLException ex){
                JOptionPane.showMessageDialog(null,ex);
                
            }
                
        }
        }
        
    
              

    

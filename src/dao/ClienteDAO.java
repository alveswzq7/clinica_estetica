package dao;

import java.sql.*;
import java.util.*;
import model.Cliente;
import util.Conexao;

public class ClienteDAO {
    public void cadastrar(Cliente c) throws SQLException {
        String sql="INSERT INTO cliente(nome,cpf,telefone,email) VALUES(?,?,?,?)";
        try(Connection con=Conexao.conectar(); PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,c.getNome()); ps.setString(2,c.getCpf()); ps.setString(3,c.getTelefone()); ps.setString(4,c.getEmail()); ps.executeUpdate();
        }
    }
    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista=new ArrayList<>();
        try(Connection con=Conexao.conectar(); PreparedStatement ps=con.prepareStatement("SELECT * FROM cliente ORDER BY nome"); ResultSet rs=ps.executeQuery()){
            while(rs.next()) lista.add(new Cliente(rs.getInt("id_cliente"),rs.getString("nome"),rs.getString("cpf"),rs.getString("telefone"),rs.getString("email")));
        } return lista;
    }
    public void atualizar(Cliente c) throws SQLException {
        try(Connection con=Conexao.conectar(); PreparedStatement ps=con.prepareStatement("UPDATE cliente SET nome=?,cpf=?,telefone=?,email=? WHERE id_cliente=?")){
            ps.setString(1,c.getNome());ps.setString(2,c.getCpf());ps.setString(3,c.getTelefone());ps.setString(4,c.getEmail());ps.setInt(5,c.getIdCliente());ps.executeUpdate();
        }
    }
    public void excluir(int id) throws SQLException {
        try(Connection con=Conexao.conectar(); PreparedStatement ps=con.prepareStatement("DELETE FROM cliente WHERE id_cliente=?")){ps.setInt(1,id);ps.executeUpdate();}
    }
}

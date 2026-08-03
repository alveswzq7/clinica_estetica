package dao;
import java.sql.*; import java.util.*; import model.Procedimento; import util.Conexao;
public class ProcedimentoDAO {
    public void cadastrar(Procedimento p)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("INSERT INTO procedimento(nome,valor,duracao) VALUES(?,?,?)")){ps.setString(1,p.getNome());ps.setDouble(2,p.getValor());ps.setInt(3,p.getDuracao());ps.executeUpdate();}}
    public List<Procedimento> listar()throws SQLException{List<Procedimento> l=new ArrayList<>();try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("SELECT * FROM procedimento ORDER BY nome");ResultSet r=ps.executeQuery()){while(r.next())l.add(new Procedimento(r.getInt("id_procedimento"),r.getString("nome"),r.getDouble("valor"),r.getInt("duracao")));}return l;}
    public void atualizar(Procedimento p)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("UPDATE procedimento SET nome=?,valor=?,duracao=? WHERE id_procedimento=?")){ps.setString(1,p.getNome());ps.setDouble(2,p.getValor());ps.setInt(3,p.getDuracao());ps.setInt(4,p.getIdProcedimento());ps.executeUpdate();}}
    public void excluir(int id)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("DELETE FROM procedimento WHERE id_procedimento=?")){ps.setInt(1,id);ps.executeUpdate();}}
}

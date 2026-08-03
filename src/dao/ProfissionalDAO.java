package dao;
import java.sql.*; import java.util.*; import model.Profissional; import util.Conexao;
public class ProfissionalDAO {
    public void cadastrar(Profissional p)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("INSERT INTO profissional(nome,especialidade,telefone) VALUES(?,?,?)")){ps.setString(1,p.getNome());ps.setString(2,p.getEspecialidade());ps.setString(3,p.getTelefone());ps.executeUpdate();}}
    public List<Profissional> listar()throws SQLException{List<Profissional> l=new ArrayList<>();try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("SELECT * FROM profissional ORDER BY nome");ResultSet r=ps.executeQuery()){while(r.next())l.add(new Profissional(r.getInt("id_profissional"),r.getString("nome"),r.getString("especialidade"),r.getString("telefone")));}return l;}
    public void atualizar(Profissional p)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("UPDATE profissional SET nome=?,especialidade=?,telefone=? WHERE id_profissional=?")){ps.setString(1,p.getNome());ps.setString(2,p.getEspecialidade());ps.setString(3,p.getTelefone());ps.setInt(4,p.getIdProfissional());ps.executeUpdate();}}
    public void excluir(int id)throws SQLException{try(Connection c=Conexao.conectar();PreparedStatement ps=c.prepareStatement("DELETE FROM profissional WHERE id_profissional=?")){ps.setInt(1,id);ps.executeUpdate();}}
}

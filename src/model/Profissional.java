package model;

public class Profissional {
    private int idProfissional;
    private String nome;
    private String especialidade;
    private String telefone;
    public Profissional() {}
    public Profissional(int id, String nome, String especialidade, String telefone) { this.idProfissional=id; this.nome=nome; this.especialidade=especialidade; this.telefone=telefone; }
    public Profissional(String nome, String especialidade, String telefone) { this(0,nome,especialidade,telefone); }
    public int getIdProfissional(){return idProfissional;} public void setIdProfissional(int id){this.idProfissional=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getEspecialidade(){return especialidade;} public void setEspecialidade(String e){this.especialidade=e;}
    public String getTelefone(){return telefone;} public void setTelefone(String t){this.telefone=t;}
    @Override public String toString(){return nome + " - " + especialidade;}
}

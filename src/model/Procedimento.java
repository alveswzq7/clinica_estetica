package model;

public class Procedimento {
    private int idProcedimento;
    private String nome;
    private double valor;
    private int duracao;
    public Procedimento() {}
    public Procedimento(int id, String nome, double valor, int duracao){this.idProcedimento=id;this.nome=nome;this.valor=valor;this.duracao=duracao;}
    public Procedimento(String nome,double valor,int duracao){this(0,nome,valor,duracao);}
    public int getIdProcedimento(){return idProcedimento;} public void setIdProcedimento(int id){this.idProcedimento=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public double getValor(){return valor;} public void setValor(double valor){this.valor=valor;}
    public int getDuracao(){return duracao;} public void setDuracao(int duracao){this.duracao=duracao;}
    @Override public String toString(){return nome + " - R$ " + String.format("%.2f", valor);}
}

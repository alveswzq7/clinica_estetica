package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {
    private int idAgendamento;
    private LocalDate data;
    private LocalTime hora;
    private String status;
    private Cliente cliente;
    private Profissional profissional;
    private Procedimento procedimento;
    public Agendamento() {}
    public Agendamento(int id, LocalDate data, LocalTime hora, String status, Cliente c, Profissional p, Procedimento proc){this.idAgendamento=id;this.data=data;this.hora=hora;this.status=status;this.cliente=c;this.profissional=p;this.procedimento=proc;}
    public int getIdAgendamento(){return idAgendamento;} public void setIdAgendamento(int id){this.idAgendamento=id;}
    public LocalDate getData(){return data;} public void setData(LocalDate data){this.data=data;}
    public LocalTime getHora(){return hora;} public void setHora(LocalTime hora){this.hora=hora;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public Cliente getCliente(){return cliente;} public void setCliente(Cliente c){this.cliente=c;}
    public Profissional getProfissional(){return profissional;} public void setProfissional(Profissional p){this.profissional=p;}
    public Procedimento getProcedimento(){return procedimento;} public void setProcedimento(Procedimento p){this.procedimento=p;}
}

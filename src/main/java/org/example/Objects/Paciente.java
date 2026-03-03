package org.example.Objects;

import java.time.LocalDate;

public class Paciente {
    private Integer id;
    private String nome;
    private String cpf;

    private LocalDate dataNascimento;
    private String cidade;
    private String estado;

    /// Construtor ///
    public Paciente(String nome, Integer id, String cpf, LocalDate dataNascimento, String cidade, String estado) {
        this.nome = nome;
        this.id = id;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cidade = cidade;
        this.estado = estado;
    }

    public Paciente(Integer id, Integer id1, String nome, String cpf, LocalDate dataNascimento, String cidade, String estado) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cidade = cidade;
        this.estado = estado;
    }


    /// Nome ///
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }



    /// CPF ///
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }



    /// Data de nascimento ///
    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }



    /// Cidade ///
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCidade() {
        return cidade;
    }



    /// Estado ///
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }


    /// ID ///
    public Integer getId() {
        return id;
    }
}

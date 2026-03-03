package org.example.Objects;

public class Medico {
    private Integer id;
    private String nome;
    private String crm;
    private String especialidade;
    private String cidadeAtuacao;



    /// Construtor ///
    public Medico(Integer id, String nome, String crm, String especialidade, String cidadeAtuacao) {
        this.id = id;
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
        this.cidadeAtuacao = cidadeAtuacao;
    }
    /// Construtor ///
    /// Construtor ///
    public Medico(String nome, String crm, String especialidade, String cidadeAtuacao) {
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
        this.cidadeAtuacao = cidadeAtuacao;
    }
    /// Construtor ///



    ///  Getter do id ///
    public Integer getId() {
        return id;
    }
    ///  Getter do id ///



    ///  Getter e Setter do nome ///
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    ///  Getter e Setter do nome ///



    ///  Getter e Setter do crm ///
    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }
    ///  Getter e Setter do crm ///



    ///  Getter e Setter da especialidade ///
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    ///  Getter e Setter da especialidade ///



    ///  Getter e Setter da Cidade de atuação ///
    public String getCidadeAtuacao() {
        return cidadeAtuacao;
    }

    public void setCidadeAtuacao(String cidadeAtuacao) {
        this.cidadeAtuacao = cidadeAtuacao;
    }
    ///  Getter e Setter da Cidade de atuação ///












}

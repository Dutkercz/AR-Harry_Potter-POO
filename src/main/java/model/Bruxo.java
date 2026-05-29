package model;

import dto.BruxoRequestDTO;

public abstract class Bruxo {

    private String nome;
    private String casa;

    public Bruxo() {
    }

    public Bruxo(String nome, String casa) {
        this.nome = nome;
        this.casa = casa;
    }

    public Bruxo(BruxoRequestDTO bruxoRequestDTO) {
        this.nome = bruxoRequestDTO.getNome();
        this.casa = bruxoRequestDTO.getCasa();
    }

    public abstract void mostrarInformacoes();

    public abstract void lancarFeitico();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCasa() {
        return casa;
    }

    public void setCasa(String casa) {
        this.casa = casa;
    }
}

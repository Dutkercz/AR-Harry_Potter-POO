package dto;

import model.Bruxo;

public class BruxoResponseDTO {

    private String nome;
    private String casa;
    private String tipoMagia;

    public BruxoResponseDTO() {
    }

    public BruxoResponseDTO(Bruxo bruxo, String tipoMagia) {
        this.nome = bruxo.getNome();
        this.casa = bruxo.getCasa();
        this.tipoMagia = tipoMagia;
    }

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

    public String getTipoMagia() {
        return tipoMagia;
    }

    public void setTipoMagia(String tipoMagia) {
        this.tipoMagia = tipoMagia;
    }
}

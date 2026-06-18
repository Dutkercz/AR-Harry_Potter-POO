package model;

import dto.BruxoRequestDTO;

public class BruxoSonserina extends Bruxo implements Magia {

    public BruxoSonserina() {
    }

    public BruxoSonserina(String bruxoNome, String bruxoCasa) {
        super(bruxoNome, bruxoCasa);
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("Nome: " + super.getNome() + " Casa: " + super.getCasa());
    }

    @Override
    public void lancarFeitico() {
        System.out.println("Serpensortia! - O bruxo da Sonserina lançou seu feitiço!");
    }
}

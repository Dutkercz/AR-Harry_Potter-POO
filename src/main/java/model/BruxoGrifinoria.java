package model;

import dto.BruxoRequestDTO;

public class BruxoGrifinoria extends Bruxo implements Magia {

    public BruxoGrifinoria() {
    }

    public BruxoGrifinoria(String bruxoNome, String bruxoCasa) {
        super(bruxoNome, bruxoCasa);
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("Nome: " + super.getNome() + " Casa: " + super.getCasa());
    }

    @Override
    public void lancarFeitico() {
        System.out.println("Expelliarmus! - O bruxo da Grifinória lançou seu feitiço!");
    }
}

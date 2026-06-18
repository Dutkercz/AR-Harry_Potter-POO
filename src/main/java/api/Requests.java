package api;

import dto.BruxoRequestDTO;
import model.BruxoGrifinoria;
import model.BruxoSonserina;

public class Requests {

    public static void requestApiGrifinoria(String bruxoNome) {
        BruxoRequestDTO bruxoRequestDTO = new BruxoRequestDTO(bruxoNome, "Grifinoria");
        System.out.println("Request: { nome: " + bruxoRequestDTO.getNome() +
                           ", casa: " + bruxoRequestDTO.getCasa() + "}");
        BruxoGrifinoria bruxoGrifinoria = new BruxoGrifinoria(bruxoRequestDTO.getNome(), bruxoRequestDTO.getCasa());
        System.out.println("---------------------");
        System.out.println("Informações");
        bruxoGrifinoria.mostrarInformacoes();
        bruxoGrifinoria.lancarFeitico();
        Responses.responseApi(bruxoGrifinoria);
    }

    public static void requestApiSonserina(String bruxoNome) {
        BruxoRequestDTO bruxoRequestDTO = new BruxoRequestDTO(bruxoNome, "Sonserina");
        System.out.println("Request: { nome: " + bruxoRequestDTO.getNome() +
                           ", casa: " + bruxoRequestDTO.getCasa() + "}");
        BruxoSonserina bruxoSonserina = new BruxoSonserina(bruxoRequestDTO.getNome(), bruxoRequestDTO.getCasa());
        System.out.println("---------------------");
        System.out.println("Informações");
        bruxoSonserina.mostrarInformacoes();
        bruxoSonserina.lancarFeitico();
        Responses.responseApi(bruxoSonserina);
    }
}

package api;

import dto.BruxoResponseDTO;
import model.Bruxo;

public class Responses {

    public static void responseApi(Bruxo bruxo) {
        String tipoMagia = bruxo.getCasa().equals("Grifinoria") ? "Expelliarmus" : "Serpensortia";
        BruxoResponseDTO bruxoResponseDTO = new BruxoResponseDTO(bruxo, tipoMagia);
        System.out.println("--------------------------");
        System.out.println("Resposta da API: \n{nome: " + bruxoResponseDTO.getNome() +
                           ", \ncasa: " + bruxoResponseDTO.getCasa() +
                           ", \ntipo de magia: " + bruxoResponseDTO.getTipoMagia() + "}\n");
    }
}

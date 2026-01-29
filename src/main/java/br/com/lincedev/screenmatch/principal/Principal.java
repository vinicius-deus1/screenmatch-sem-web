package br.com.lincedev.screenmatch.principal;

import br.com.lincedev.screenmatch.model.DadosSerie;
import br.com.lincedev.screenmatch.service.ConsumoApi;
import br.com.lincedev.screenmatch.service.ConverteDados;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);

    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();

    private final String ENDERECO = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=c5894234";

    public void exibeMenu() {
        System.out.println("Digite o nome da Série para busca: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ","+") + API_KEY);
        DadosSerie dados = conversor.obterDados(json,DadosSerie.class);
        System.out.println(dados);

    }
}

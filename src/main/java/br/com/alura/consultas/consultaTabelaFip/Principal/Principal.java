package br.com.alura.consultas.consultaTabelaFip.Principal;

import br.com.alura.consultas.consultaTabelaFip.service.ConsumoApi;

import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();

    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1";

    public void exibirMenu(){
        System.out.println("Digite o tipo de veiculo desejado carros, caminhão ou moto");
        var tipoDoveiculo = leitura.nextLine();

        String endereco;

        if (tipoDoveiculo.toLowerCase().contains("carr")){
            endereco = ENDERECO + "/carros/marcas";
        } else if (tipoDoveiculo.toLowerCase().contains("mot")) {
            endereco = ENDERECO + "motos/marcas";

        }else endereco = ENDERECO + "/caminhao/marcas";

        var json = consumo.obterDados(endereco);

        System.out.println(json);

    }
}

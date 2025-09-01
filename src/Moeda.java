import java.util.Scanner;

public class Moeda {

    String origem;
    String destino;
    double cotaOrigem;
    double cotaDestino;
    double calculado;






    public void obterDados(){


        Scanner leitorDouble = new Scanner(System.in);
        Scanner leitorString = new Scanner(System.in);

        System.out.print("Digite a moeda de origem: ");
        origem = leitorString.nextLine();

        System.out.print("Digite a moeda de destino: ");
        destino = leitorString.nextLine();

        System.out.print("Qual o valor de 1 "+ destino+ " em "+ origem+ "? utilize',': ");
        cotaOrigem = leitorDouble.nextDouble();

        exibirResultado();


    }
    public void realizarCalculo(){
cotaDestino = 1 / cotaOrigem;

    }

    public void exibirResultado(){
        realizarCalculo();
        System.out.println("^-^xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx^o^");
        System.out.println("       R S U L T A D O     ");
        System.out.println("------------------------------------");
        System.out.println("Moeda de origem " + origem);
        System.out.println("Moeda de destino " + destino);
        System.out.println("Valor da cotação " + cotaOrigem);
        String valorCotacaoDestinoComDoisDecimais = String.format("%.2f",cotaDestino);
        System.out.println("1 "+ origem +" = "+ valorCotacaoDestinoComDoisDecimais + " "+destino);
        System.out.println("ºOºxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx°-°");

    }

}

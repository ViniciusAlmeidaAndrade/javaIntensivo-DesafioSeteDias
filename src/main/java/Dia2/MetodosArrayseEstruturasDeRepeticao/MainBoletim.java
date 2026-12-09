package Dia2.MetodosArrayseEstruturasDeRepeticao;

public class MainBoletim {
    public static void main(String[] args) {

        double[] notas = {8.0, 10.0, 6.0, 5.0, 7.0};
        double[] copiaNotas = notas.clone();

        Boletim boletim = new Boletim(notas);
        
        System.out.println("Media " + boletim.mediaNota());
        System.out.println("MaiorNota  " + boletim.maiorNota());
        System.out.println("Notas maior ou igual a 6: " + boletim.qtdAprovacao());
        
        notas[1] = 2.0;
        System.out.println("MaiorNota  " + boletim.maiorNota());
        System.out.println(notas[1]);
        System.out.println(copiaNotas[1]);
    }
}

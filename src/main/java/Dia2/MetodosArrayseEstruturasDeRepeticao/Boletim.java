package Dia2.MetodosArrayseEstruturasDeRepeticao;

public class Boletim {
    private double[] notas;
    
    public Boletim(double[] notas){
        validadorBoletim(notas);
        this.notas = notas;
    }
    
    private static void validadorBoletim(double[] notas){
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("Nenhuma nota disponivel. Cadastre as notas");
        }
        
        for(double num : notas){
            if (num < 0 || num > 10) {
                throw new IllegalArgumentException("A nota deve ser maior que 0 e menor que 10");
            }
        }
    }

    public double mediaNota(){
        double media = 0.0;
        
        for(double num : notas){
            media += num;
        }
        return media / notas.length;
    }
    
    public double maiorNota(){
        double maior = 0.0;

        for(double num : notas){
            if(num > maior){
                maior = num;
            }
        }
        return maior;
    }
    
    public int qtdAprovacao(){
        int aprovacoes = 0;

        for(double num : notas){
            if(num >= 7.0){
                aprovacoes += 1;
            }
        }
        return aprovacoes;
    }
}

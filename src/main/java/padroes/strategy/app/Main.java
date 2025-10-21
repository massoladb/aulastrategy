package padroes.strategy.app;

import padroes.strategy.model.Disciplina;
import padroes.strategy.strategy.Aritmetica;
import padroes.strategy.strategy.Geometrica;
import padroes.strategy.strategy.MediaStrategy;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== TESTE COM ARITMÉTICA ===");
        testarEstrategia(new Aritmetica(), 10, 5); 
        testarEstrategia(new Aritmetica(), 4, 5); 

        System.out.println("\n=== TESTE COM GEOMÉTRICA ===");
        testarEstrategia(new Geometrica(), 10, 5); 
        testarEstrategia(new Geometrica(), 6, 7); 
    }

    private static void testarEstrategia(MediaStrategy estrategia, double n1, double n2) {
        Disciplina d = new Disciplina(estrategia);
        d.setNome("Padrões de Desenvolvimento");
        d.setP1(n1);
        d.setP2(n2);
        d.calcularMedia();

        System.out.printf("P1: %.2f P2: %.2f Média: %.2f Situação: %s%n",
                d.getP1(), d.getP2(), d.getMedia(), d.getSituacao());
    }
}
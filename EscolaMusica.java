package instru;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class EscolaMusica {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("Iniciar a Orquestra");

        Instru[] banda = new Instru[4];

        banda[0] = new violao("Violao moderno", "madeira",6);
        banda[1] = new Bateria("Bateriona","Madeira e metal",112);
        banda[2] = new Saxofone("saxo", "metal","branco");
        banda[3] = new Piano("piano borboleta", "madeira e metal", 120);
        EscolaMusica em = new EscolaMusica();
        em.apresentar(banda);
    }

    public void apresentar(Instru[] banda){
        System.out.println("A orquestra começara");
        System.out.println("Afinação dos instrumentos");
        for(Instru instrumento:banda){
            instrumento.afinar();
        }
        System.out.println("instrumentos começaram a tocar:");
        for (Instru instrumento:banda){
            instrumento.tocar();
        }
        for(int i = 0; i < banda.length; i++){
            System.out.println("Instrumento musical"+ (i + 1) +" : ");
            banda[i].mostrarInfo();
            banda[i].tocar();
            System.out.println();
        }
    }

}


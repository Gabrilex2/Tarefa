package instru;

public class violao extends Instru {
    private int numerocordas;
    public violao(String nome, String material, int numerocordas){
        super(nome, material);
        this.numerocordas = numerocordas;
    }
    public int getNumerocordas() {
        return numerocordas;
    }

    @Override
    public void tocar(){
        System.out.println("Tocando notas suaves no "+ nome +" com " +numerocordas +"cordas");
        System.out.println("Dedilhando uma melodia romantica");
    }
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando a tensão das"+ numerocordas +"cordas");
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Numero de cordas:"+numerocordas);
    }
}

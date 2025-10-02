package instru;

public class Bateria extends Instru {
    private int numpecas;

    public Bateria(String nome, String material, int numpecas) {
        super(nome, material);
        this.numpecas = numpecas;
    }

    public int getNumpecas() {
        return numpecas;
    }

    @Override
    public void tocar() {
        System.out.println("tocando rock no " + nome + " com " + numpecas + "peças");
        System.out.println("Que belo som da bateria!");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando bateria");

    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("numero de peças:"+numpecas);
    }
}

package instru;

public class Piano extends Instru{
    private int numeroteclas;
    public Piano(String nome, String material, int numeroteclas){
        super(nome, material);
        this.numeroteclas = numeroteclas;
    }

    public int getNumeroteclas() {
        return numeroteclas;
    }

    @Override
    public void tocar(){
        System.out.println("tocando mozar no "+ nome + "com "+numeroteclas+" teclas");
        System.out.println("Som bom dms");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando as teclas do piano");
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("numero de teclas:"+ numeroteclas);
    }
}

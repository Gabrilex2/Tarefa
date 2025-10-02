package instru;

public class Saxofone extends Instru {
    private String tipo;
    public Saxofone(String nome, String material, String tipo ){
        super(nome,material);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public void tocar(){
        System.out.println("tocando jazz suave no "+ nome + " "+tipo+"...");
        System.out.println("Melodia envolvente do saxofone");
    }
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando saxofone");

    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("tipo:"+tipo);
    }
}

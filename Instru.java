package instru;

public abstract class Instru {
    protected String nome ;
    protected String material;

    public Instru (String nome, String material){
        this.nome = nome;
        this.material = material;
    }
    public abstract void tocar();

    public void afinar(){
        System.out.println("afinando o "+ nome +"...");
    }

    public void mostrarInfo(){
        System.out.println("Instrumento:"+ nome);
        System.out.println("Material:"+ material);
    }

    public String getMaterial() {
        return material;
    }
    public String getNome() {
        return nome;
    }


    }


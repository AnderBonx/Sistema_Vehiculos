class Vehiculos {

    private String tipo;
    private String estado;
    private int cilindraje;

    public Vehiculos(String tipo, String estado, int cilindraje){
        this.tipo = tipo;
        this.estado = estado;
        this.cilindraje = cilindraje;
    }

    public String getTipo(){
        return tipo;
    }

        public String getEstado(){
        return estado;
    }

        public int getcilindraje(){
        return cilindraje;
    }

        public void Acelerar(){
        System.out.println("Aceleracion");
    }

    public void Mostrarinformacion(){
        System.out.println("Veiculo" + tipo + " " +estado + " "+cilindraje);
    }
        
    }

    //Crear primera herencia

public class Carro extends Vehiculos {
    public Carro(String tipo, String estado, int cilindraje) {
     super(tipo, estado,  cilindraje);
    }

    public void Acelerar(){
        System.out.println("El carro acelera lento en ciudad");
    }

}

//Creacion 2da herencia

class Moto extends Vehiculos{
    public Moto(String tipo, String estado, int cilindraje){
        super(tipo, estado, cilindraje);
    }

    public void Acelerar(){
        System.out.println("La moto acelera rapido en cualquier parte");
    }
}



public class Main {
    public static void main(String[] args) {
        Vehiculos a1 = new Vehiculos("generico", "nuevo", 200);
        Vehiculos c1 = new Carro("Urabano", "Nuevo", 750);
        Vehiculos m1 = new Moto ("Deportiva", "Nueva", 1000);

        Vehiculos[] listaVehiculos = {a1, c1, m1 };

        for (Vehiculos c : listaVehiculos){
            c.Mostrarinformacion();
            c.Acelerar();
        }
    }
    
}

public class Main {
    public static void main(String[] args) {
        //crear boiler
        Boiler.getInsance();
        
        //llena el boiler de mezcla
        Boiler.llenarBoiler();
        
        // intento vaciarlo sin la resistencia, para provar el error
        Boiler.vaciar();

        //intentar crear nuevo boiler para ver si se daña el programa
        Boiler.getInsance();

        //mezcla la mezcla
        Boiler.mezclar();

        // intento de llenarlo, con el boiler lleno y la resistencia encendida pra probar el error
        Boiler.llenarBoiler();

        // vacia la mezcla
        Boiler.vaciar();

        // intento mezclar, estando vacio
        Boiler.mezclar();
    }
}

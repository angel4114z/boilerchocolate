public class Boiler {

    private static Boolean resistenciaEncendida;
    private static Boolean estaVacio;
    private static Boiler instance;
    
    private Boiler(){
        // crea el boiler con la esistencia apagada y estando vacio
        resistenciaEncendida = false;
        estaVacio = true;
    }

    public static Boiler getInsance(){
        // si no existe una instancia la crea, si existe solo la devuelve
        if(instance == null){
            instance = new Boiler();
        }
        return instance;
    }

    public static void llenarBoiler(){
        // solo llena si esta vacio y la resistencia apagada, par luego llenarla
        if(estaVacio && !resistenciaEncendida){
            estaVacio = false;
            System.out.println("llendo completo");
        }else{
            System.out.println("el boiler esta lleno o tiene la resistencia encendida");
        }
    }

    public static void mezclar(){
        // mezcla si esta lleno y la resistencia apagada, para luego encenderla 
        if(!estaVacio && !resistenciaEncendida){
            resistenciaEncendida = true;
            System.out.println("boiler mezclando");
        }else{
            System.out.println("el boiler esta vacio o la resistencia esta encendida");
        }
    }

    public static void vaciar(){
        // vacia si esta llena y con la resistencia encendida, para luego vaciarla y apagar la resistencia
        if(!estaVacio && resistenciaEncendida){
            estaVacio = true;
            resistenciaEncendida = false;
            System.out.println("vaciando boiler");
        }else{
            System.out.println("el boiler esta vacio o tiene la resistencia apagada");
        }
    }

}

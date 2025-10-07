package sumahilosrangos;

public class SumaHilosRangos {

    public static void main(String[] args) {
        //Rango fijo para Hilo 1
        int inicio1 = 0;
        int fin1 = 100;

        //Rango fijo para Hilo 2
        int inicio2 = 150;
        int fin2 = 250;

        // Crear hilos con los rangos definidos
        SumaRango hilo1 = new SumaRango("Hilo 1 (0-100)", inicio1, fin1);
        SumaRango hilo2 = new SumaRango("Hilo 2 (150-250)", inicio2, fin2);

        // Iniciar hilos
        hilo1.start();
        hilo2.start();

        // Esperar a que terminen
        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println(hilo1.getNombre() + " suma = " + hilo1.getSuma());
        System.out.println(hilo2.getNombre() + " suma = " + hilo2.getSuma());
        System.out.println("Suma total = " + (hilo1.getSuma() + hilo2.getSuma()));
    }
}

// Clase hilo
class SumaRango extends Thread {
    private String nombre;
    private int inicio, fin;
    private int suma;

    public SumaRango(String nombre, int inicio, int fin) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public void run() {
        for (int i = inicio; i <= fin; i++) {
            suma += i;
        }
        System.out.println(nombre + " completado. Suma del " + inicio + " al " + fin + " = " + suma);
    }

    public int getSuma() {
        return suma;
    }

    public String getNombre() {
        return nombre;
    }
}


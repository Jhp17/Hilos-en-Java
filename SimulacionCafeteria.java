public class SimulacionCafeteria {

    public static void main(String[] args) {
        System.out.println("--- Simulación de Cafetería Concurrente (en un solo archivo) ---");
        System.out.println("La cafetería abre sus puertas.\n");

        Proceso tomarOrden = new Proceso("Tomar orden del cliente", 1500);
        Proceso prepararCafe = new Proceso("Preparar un café latte", 4000);

        Thread cajero = new Thread(tomarOrden);
        Thread barista = new Thread(prepararCafe);
        
        Cliente cliente = new Cliente(barista);
        Thread hiloCliente = new Thread(cliente);

        // Asignar nombres a los hilos
        cajero.setName("Cajero-Pedro");
        barista.setName("Barista-Ana");
        hiloCliente.setName("Cliente-Maria");

        // Prioridad para el cajero
        cajero.setPriority(Thread.MAX_PRIORITY);

        // Iniciar los hilos
        cajero.start();
        barista.start();
        hiloCliente.start();

        // Esperar a que todos terminen (join)
        try {
            cajero.join();
            barista.join();
            hiloCliente.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Mensaje final, cuando todos han terminado
        System.out.println("\n--- Simulación completa. Todos los procesos terminaron. ---\n");
    }
    
    // --- Clase Anidada Estática para el Cajero y Barista ---
    public static class Proceso implements Runnable {
        private String nombreTarea;
        private int tiempo;

        public Proceso(String nombreTarea, int tiempo) {
            this.nombreTarea = nombreTarea;
            this.tiempo = tiempo;
        }

        @Override
        public void run() {
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("✅ El hilo '" + nombreHilo + "' ha iniciado la tarea: " + this.nombreTarea);

            try {
                System.out.println("⏳ (" + nombreHilo + ") -> Realizando '" + this.nombreTarea + "'...");
                Thread.sleep(this.tiempo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("El hilo '" + nombreHilo + "' fue interrumpido.");
            }
            System.out.println("✔️ El hilo '" + nombreHilo + "' ha finalizado la tarea: " + this.nombreTarea);
        }
    }

    // --- Clase Anidada Estática para el Cliente ---
    public static class Cliente implements Runnable {
        private Thread hiloBarista;

        public Cliente(Thread hiloBarista) {
            this.hiloBarista = hiloBarista;
        }

        @Override
        public void run() {
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("✅ El hilo '" + nombreHilo + "' ha llegado y está esperando su café.");
            
            try {
                System.out.println(" ⏳ (" + nombreHilo + ") -> Esperando a que el barista termine...");
                hiloBarista.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("El cliente '" + nombreHilo + "' fue interrumpido mientras esperaba.");
            }
            System.out.println(" ✔️ ¡" + nombreHilo + " ha recibido su café y se va feliz! ☕");
        }
    }
}
public class RPG {
    public static void main(String[] args) {
        // Creación de instancias de las 5 clases
        System.out.println("--- Creación de Personajes y Objetos ---");
        Guerrero aragorn = new Guerrero("Aragorn"); // Clase 2 (Hereda de Personaje)
        Mago gandalf = new Mago("Gandalf");         // Clase 3 (Hereda de Personaje)
        Arma espada = new Arma("Espada Larga", 10, 3.5); // Clase 4 (Implementa Inventariable)
        Pocion curacion = new Pocion("Poción de Salud Menor", 30); // Clase 5
        // El Personaje implícito es la clase base, utilizada por Guerrero y Mago.

        System.out.println("\n--- Demostración de Combate y Habilidades (Clases Personaje, Guerrero, Mago) ---");

        // Polimorfismo y uso de Habilidad
        aragorn.usar(); // Habilidad del Guerrero
        gandalf.usar(); // Habilidad del Mago

        // Combate
        aragorn.atacar(gandalf);
        gandalf.atacar(aragorn);

        // Uso de una clase sin herencia/interfaz (Poción)
        curacion.usar(aragorn);

        System.out.println("\n--- Demostración de Interfaz Inventariable (Clase Arma) ---");
        // Uso del método de la interfaz Inventariable
        System.out.println("Objeto inventariable: " + espada.obtenerNombre() + " (" + espada.obtenerPeso() + " kg)");
    }
}
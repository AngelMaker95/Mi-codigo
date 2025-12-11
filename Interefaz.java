// Interfaz 1: Define una acción o habilidad que un personaje puede usar.
interface Habilidad {
    void usar();
}

// Interfaz 2: Define propiedades que un objeto que se puede llevar debe tener.
interface Inventariable {
    String obtenerNombre();
    double obtenerPeso();
}
// Clase 4: Arma (Implementa Inventariable)
class Arma implements Inventariable {
    private String nombre;
    private int danioAdicional;
    private double peso;

    public Arma(String nombre, int danioAdicional, double peso) {
        this.nombre = nombre;
        this.danioAdicional = danioAdicional;
        this.peso = peso;
    }

    public int getDanioAdicional() {
        return danioAdicional;
    }

    // Implementación del método de la interfaz Inventariable
    @Override
    public String obtenerNombre() {
        return this.nombre;
    }

    // Implementación del método de la interfaz Inventariable
    @Override
    public double obtenerPeso() {
        return this.peso;
    }
}

// Clase 5: Pocion
class Pocion {
    private String nombre;
    private int curacion;

    public Pocion(String nombre, int curacion) {
        this.nombre = nombre;
        this.curacion = curacion;
    }

    public void usar(Personaje objetivo) {
        System.out.println(objetivo.getNombre() + " usa una " + this.nombre + ", curando " + this.curacion + " de salud.");
        objetivo.salud += this.curacion;
    }
}
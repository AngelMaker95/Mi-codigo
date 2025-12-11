// Clase 1 (Clase Base): Personaje (Implementa Habilidad)
abstract class Personaje implements Habilidad {
    protected String nombre;
    protected int salud;
    protected int ataque;

    public Personaje(String nombre, int salud, int ataque) {
        this.nombre = nombre;
        this.salud = salud;
        this.ataque = ataque;
    }

    public void atacar(Personaje objetivo) {
        System.out.println(this.nombre + " ataca a " + objetivo.nombre + " causando " + this.ataque + " de daño.");
        objetivo.salud -= this.ataque;
        System.out.println(objetivo.nombre + " tiene ahora " + objetivo.salud + " de salud.");
    }

    // Implementación del método de la interfaz Habilidad (se sobreescribirá en las clases derivadas)
    @Override
    public void usar() {
        System.out.println(this.nombre + " realiza una acción genérica.");
    }

    public boolean estaVivo() {
        return salud > 0;
    }

    public String getNombre() {
        return nombre;
    }
}

// Clase 2 (Clase Derivada): Guerrero (Extiende Personaje) - Herencia
class Guerrero extends Personaje {
    private int defensa;

    public Guerrero(String nombre) {
        // Llama al constructor de la clase base Personaje
        super(nombre, 150, 25);
        this.defensa = 10;
    }

    // Sobreescritura del método de la interfaz Habilidad
    @Override
    public void usar() {
        System.out.println(this.nombre + " usa **Golpe Fuerte**, ignorando 5 de defensa.");
    }

    public void defender() {
        System.out.println(this.nombre + " se pone en guardia, aumentando la defensa.");
    }
}

// Clase 3 (Clase Derivada): Mago (Extiende Personaje) - Herencia
class Mago extends Personaje {
    private int mana;

    public Mago(String nombre) {
        // Llama al constructor de la clase base Personaje
        super(nombre, 80, 15);
        this.mana = 100;
    }

    // Sobreescritura del método de la interfaz Habilidad
    @Override
    public void usar() {
        if (this.mana >= 20) {
            System.out.println(this.nombre + " lanza una **Bola de Fuego**!");
            this.mana -= 20;
        } else {
            System.out.println(this.nombre + " no tiene suficiente maná para lanzar un hechizo.");
        }
    }
}
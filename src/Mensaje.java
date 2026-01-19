public class Mensaje {

    private String texto;

    public Mensaje(String texto) {
        if (texto == null) {
            System.out.println("[ÇERROR] El mensaje no se ha guardado, no puede ser nulo.");
        }
        this.texto = texto;
    }

    public int contarPalabras() {
        return texto.trim().split("\\s+").length;
    }

    public String aMayusculas() {
        return texto = texto.toUpperCase();
    }

    public String aMinusculas() {
        return texto = texto.toLowerCase();
    }

    public String mostrar() {
        return texto;
    }
}
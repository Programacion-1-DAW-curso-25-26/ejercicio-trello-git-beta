
public class PanelDePruebas {

    public static void main(String[] args) {

        // TODO: llamar a métodos de prueba
        probarTemperatura();
        probarContador();
        probarMensaje();
        probarCronometro();
    }

    public static void probarTemperatura() {
        // TODO: crear objetos y mostrar resultados
    }

    public static void probarContador() {
        // TODO: probar incrementar, decrementar, reset
    }

    public static void probarMensaje() {
        // TODO: probar mayúsculas, minúsculas, contar palabras
        Mensaje mensaje1 = new Mensaje("Hola soy Danny");

        mensaje1.mostrar();
        mensaje1.contarPalabras();
        mensaje1.aMayusculas();
        mensaje1.aMinusculas();
    }

    public static void probarCronometro() {
        // TODO: iniciar, tic, pausar, mostrarTiempo
    }
}
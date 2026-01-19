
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
        Contador c = new Contador();
        c.incrementar();
        c.incrementar();
        c.decrementar();
        System.out.println(c.mostrar());
    }

    public static void probarMensaje() {
        // TODO: probar mayúsculas, minúsculas, contar palabras
    }

    public static void probarCronometro() {
        // TODO: iniciar, tic, pausar, mostrarTiempo
    }
}
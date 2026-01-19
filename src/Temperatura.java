public class Temperatura {

    private double valor;
    private String unidad; // "C" o "F"

    public Temperatura(double valor, String unidad) {
        this.valor = valor;
        this.unidad = unidad;
    }

    public double convertirACelsius() {
        // TODO: implementar conversión si la unidad es F
        if(unidad.equals("F")){
            valor = (valor-32)/1.8;
        }
        return valor;
    }

    public double convertirAFahrenheit() {
        // TODO: implementar conversión si la unidad es C
        if(unidad.equals("C")){
            valor = (valor*1.8)+32;
        }
        return 0;
    }

    public String mostrar() {
        return valor + " " + unidad;
    }
}
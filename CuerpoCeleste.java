package astronomia;

import java.util.Arrays;

public class CuerpoCeleste {
    // Atributos
    private String nombre;
    private double latitud;
    private char direccionLatitud; // 'N' o 'S'
    private double longitud;
    private char direccionLongitud; // 'E' o 'O'
    private String periodo;
    private double distancia;
    private String unidadDistancia; // "años luz" o "km/s"
    private String[] composicion;   // Opcional

    // Constructor
    public CuerpoCeleste(String nombre, double latitud, char direccionLatitud,
                         double longitud, char direccionLongitud, String periodo,
                         double distancia, String unidadDistancia) {
        this.nombre = nombre;
        this.latitud = latitud;
        this.direccionLatitud = direccionLatitud;
        this.longitud = longitud;
        this.direccionLongitud = direccionLongitud;
        this.periodo = periodo;
        this.distancia = distancia;
        this.unidadDistancia = unidadDistancia;
        this.composicion = null;
    }


    public String getNombre() {
        return nombre;
    }

    public double getLatitud() {
        return latitud;
    }

    public char getDireccionLatitud() {
        return direccionLatitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public char getDireccionLongitud() {
        return direccionLongitud;
    }

    public String getPeriodo() {
        return periodo;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getUnidadDistancia() {
        return unidadDistancia;
    }

    public String[] getComposicion() {
        return composicion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public void setDireccionLatitud(char direccionLatitud) {
        this.direccionLatitud = direccionLatitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public void setDireccionLongitud(char direccionLongitud) {
        this.direccionLongitud = direccionLongitud;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public void setUnidadDistancia(String unidadDistancia) {
        this.unidadDistancia = unidadDistancia;
    }

    public void setComposicion(String[] composicion) {
        this.composicion = composicion;
    }


    public double calcularDesplazamiento(CuerpoCeleste otraObservacion) {
        // Convertir latitud y longitud a valores absolutos con signo
        double lat1 = (direccionLatitud == 'N') ? latitud : -latitud;
        double lat2 = (otraObservacion.getDireccionLatitud() == 'N') ?
                otraObservacion.getLatitud() : -otraObservacion.getLatitud();

        double lon1 = (direccionLongitud == 'E') ? longitud : -longitud;
        double lon2 = (otraObservacion.getDireccionLongitud() == 'E') ?
                otraObservacion.getLongitud() : -otraObservacion.getLongitud();

        // Distancia euclidiana aproximada
        double diferenciaLat = lat2 - lat1;
        double diferenciaLon = lon2 - lon1;

        return Math.sqrt(Math.pow(diferenciaLat, 2) + Math.pow(diferenciaLon, 2));
    }

    @Override
    public String toString() {
        return "CuerpoCeleste{" +
                "nombre='" + nombre + '\'' +
                ", latitud=" + latitud + direccionLatitud +
                ", longitud=" + longitud + direccionLongitud +
                ", periodo='" + periodo + '\'' +
                ", distancia=" + distancia + " " + unidadDistancia +
                ", composicion=" + Arrays.toString(composicion) +
                '}';
    }
}
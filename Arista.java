public class Arista {
    private String destino;
    private double tiempo;
    private int transbordos;
    private double caminata;

    public Arista(String destino, double tiempo, int transbordos, double caminata) {
        this.destino = destino;
        this.tiempo = tiempo;
        this.transbordos = transbordos;
        this.caminata = caminata;
    }

    public String getDestino() {
        return destino;
    }

    public double getCosto(double a, double b, double c) {
        return a * tiempo + b * transbordos + c * caminata;
    }

    public double getTiempo() {
        return tiempo;
    }

    public int getTransbordos() {
        return transbordos;
    }

    public double getCaminata() {
        return caminata;
    }
}

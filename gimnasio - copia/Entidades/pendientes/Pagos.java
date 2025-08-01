package Entidades.pendientes;

public class Pagos {
    
    private String id;
    private int subscriptorId;
    private double monto;
    private String fechaPago;

    public Pagos(String id, int subscriptorId, double monto, String fechaPago, String metodoPago) {
        this.id = id;
        this.subscriptorId = subscriptorId;
        this.monto = monto;
        this.fechaPago = fechaPago;
    }

    public String getId() {
        return id;
    }

    public int getSubscriptorId() {
        return subscriptorId;
    }

    public double getMonto() {
        return monto;
    }

    public String getFechaPago() {
        return fechaPago;
    }


    @Override
    public String toString() {
        return "Pagos{" +
                "id='" + id + '\'' +
                ", subscriptorId='" + subscriptorId + '\'' +
                ", monto=" + monto +
                ", fechaPago='" + fechaPago + '\'' +
                '}';
    }
}

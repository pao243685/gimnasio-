package Entidades;

import Entidades.pendientes.Pagos;

public class ServiciosPagos {
    
    private final Pagos[] pagos;
    private int contadorPagos;

    public ServiciosPagos() {
        this.pagos = new Pagos[100]; // Capacidad inicial
        this.contadorPagos = 0;
    }

    public boolean registrarPago(Pagos pago) {
        if (contadorPagos < pagos.length) {
            pagos[contadorPagos++] = pago;
            return true;
        }
        return false; // No se pudo registrar el pago
    }

    public Pagos[] listarPagos() {
        Pagos[] lista = new Pagos[contadorPagos];
        System.arraycopy(pagos, 0, lista, 0, contadorPagos);
        return lista;
    }

}

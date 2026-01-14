package com.controlador;

import com.controlador.gestores.GestorPedido;
import com.controlador.gestores.GestorProducto;

public class ControladorBD {
    private static GestorPedido gestorPedido = new GestorPedido();
    private static GestorProducto gestorProducto = new GestorProducto();

    public static GestorPedido getGestorPedido() {
        return gestorPedido;
    }

    public static GestorProducto getGestorProducto() {
        return gestorProducto;
    }
}

package com.devsenior.Exception;

public class PedidoException extends Exception{
    public PedidoException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}

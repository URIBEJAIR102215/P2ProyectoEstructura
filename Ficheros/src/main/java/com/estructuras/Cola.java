package com.estructuras;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Cola {

    private Nodo frente;
    private Nodo ultimo;
    private int cantidadDeDocumentos;

    public Nodo getFrente() {
        return frente;
    }

    public Nodo getUltimo() {
        return ultimo;
    }

    public int getCantidadDeDocumentos() {
        return cantidadDeDocumentos;
    }

    public void setFrente(Nodo frente) {
        this.frente = frente;
    }

    public void setUltimo(Nodo ultimo) {
        this.ultimo = ultimo;
    }

    public void setCantidadDeDocumentos(int cantidadDeDocumentos) {
        this.cantidadDeDocumentos = cantidadDeDocumentos;
    }

    public Nodo atender() {
        Nodo temp = frente;
        if (frente != null) {
            frente = frente.getSiguiente();
            temp.setSiguiente(null);
        }
        return temp;
    }

    public void encolar(Documento documento) {
        Nodo elemento = new Nodo(documento);
        if (frente == null) {
            frente = elemento;
            ultimo = elemento;
        } else {
            ultimo.setSiguiente(elemento);
            ultimo = elemento;
        }
    }

    public void ponerAlFrente(Documento documento) {
        Nodo nuevoFrente = new Nodo(documento);
        nuevoFrente.setSiguiente(frente);
        frente = nuevoFrente;
    }

    public Pila toPila() {
        Pila resultado = new Pila();
        Nodo aux = frente;
        while (aux != null) {
            resultado.apilar(aux.getDocumento());
            aux = aux.getSiguiente();
        }
        return resultado;
    }
    public void incrementarNumeroDeBusquedas(int id) {
        Nodo temp = frente;
        while (temp != null) {
            if (temp.getDocumento().getNumeroDeDocumento() != id) {
                temp = temp.getSiguiente();
            } else {
                temp.getDocumento().setNumeroDeBusquedas(temp.getDocumento().getNumeroDeBusquedas() + 1);
                break;
            }
        }
    }
    public Documento encontrarPorNombre(String buscador) {
        Documento resultado = null;
        Nodo temp = frente;
        while (temp != null) {
            if (buscador.equals(temp.getDocumento().getNombre())) {
                resultado = temp.getDocumento();
            }
            temp = temp.getSiguiente();
        }
        return resultado;
    }
    public Documento encontrarPorNumeroDeDocumento(int numeroDeDocumento) {
        Documento resultado = null;
        Nodo temp = frente;
        while (temp != null) {
            if (numeroDeDocumento == temp.getDocumento().getNumeroDeDocumento()) {
                resultado = temp.getDocumento();
            }
            temp = temp.getSiguiente();
        }
        return resultado;
    }
    public boolean esVacia() {
        if (frente == null) {
            return true;
        }
        return false;
    }
    public List<String[]> imprimirCola() {
        List<String[]> respuesta = new ArrayList<>();
        Nodo temp = frente;
        while (temp != null) {
            String contenidoDeNodo = temp.toString();
            String[] tostring = contenidoDeNodo.split(",");
            respuesta.add(tostring);
            temp = temp.getSiguiente();
        }
        return respuesta;
    }

}

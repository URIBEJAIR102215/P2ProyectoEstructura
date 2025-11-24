package com.estructuras;

import com.googolplex.Googolplex;

public class StackBusqueda{
    private NodoBusqueda cima;
    
    public StackBusqueda(){
        this.cima=null;
    }
    
    public boolean isEmpty(){
        if (cima==null) {
            return true;
        }
        return false;
    }
    
    public void apilar(String[] entrada){
        try{
            Busqueda busqueda=new Busqueda(Integer.parseInt(entrada[0]),entrada[1]);
            Pila resultadoDeBusqueda=Googolplex.programa.getDocumentosMasBuscados().encontrarTodoDocumentoQueCalce(entrada[1].toLowerCase());
            NodoBusqueda nuevo = new NodoBusqueda(busqueda,resultadoDeBusqueda);
            if (isEmpty()) {cima=nuevo;}
            else {
                nuevo.setSiguiente(cima);
                cima = nuevo;
            }
        }catch(IndexOutOfBoundsException e){
            System.err.println("Busqueda vacia. Ignorada.");
            return;
        }
    }
    
    public boolean existeBusquedaReciente(String busqueda){
        NodoBusqueda aux=cima;
        boolean resultado=false;
        while (aux!=null){
            if(aux.getBusqueda().getKeyword().equals(busqueda)){
                resultado=true;
                break;
            }
            aux=aux.getSiguiente();
        }
        return resultado;
    }
    
    public void modificarBusquedaAnterior(Busqueda busqueda){
        Pila temp=Googolplex.programa.getDocumentosMasBuscados().encontrarTodoDocumentoQueCalce(busqueda.getKeyword());
        NodoBusqueda aux=cima;
        while (aux!=null){
            if(aux.getBusqueda().getKeyword().equals(busqueda.getKeyword())){
                aux.setResultados(temp);
                break;
            }
            aux=aux.getSiguiente();
        }
    }
    
    public Busqueda getBusqueda(String busqueda){
        NodoBusqueda aux=cima;
        Busqueda resultado=null;
        while (aux!=null){
            if(aux.getBusqueda().getKeyword().equals(busqueda)){
                resultado=aux.getBusqueda();
                break;
            }
            aux=aux.getSiguiente();
        }
        return resultado;
    }
    
    public Pila getResultado(String busqueda){
        NodoBusqueda aux=cima;
        Pila resultado=null;
        while (aux!=null){
            if(aux.getBusqueda().getKeyword().equals(busqueda)){
                resultado=aux.getResultados();
                break;
            }
            aux=aux.getSiguiente();
        }
        return resultado;
    }   
}

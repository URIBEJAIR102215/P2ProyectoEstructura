package com.estructuras;

import com.googolplex.Googolplex;
import java.util.ArrayList;
import java.util.List;

public class NodoBusqueda{
    private Busqueda busqueda;
    private Pila resultados;
    private NodoBusqueda siguiente;
    public Busqueda getBusqueda(){return busqueda;}
    public Pila getResultados(){return resultados;}
    public NodoBusqueda getSiguiente(){return siguiente;}
    public void setBusqueda( Busqueda busqueda ){this.busqueda = busqueda;}
    public void setResultados( Pila resultados ){this.resultados = resultados;}
    public void setSiguiente( NodoBusqueda siguiente ){this.siguiente = siguiente;}
    public NodoBusqueda(){}
    public NodoBusqueda( Busqueda busqueda, Pila resultados ){
        this.busqueda = busqueda;
        this.resultados=resultados;
        this.resultados.ordenarPilaMayorAMenor(this.resultados);
        
    }
    @Override
    public String toString(){
        String resultado=busqueda.toString()+",";
        List<String[]> documentos=new ArrayList<>();
        documentos=resultados.imprimirPila();
        for(String[] documento:documentos){
            resultado+=documento[0];
        }
        return "CacheNode{" + "busqueda=" + busqueda + ", resultados=" + resultados + ", siguiente=" + siguiente + '}';
    }

    
}

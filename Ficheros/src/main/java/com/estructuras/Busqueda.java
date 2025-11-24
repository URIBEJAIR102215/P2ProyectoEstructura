    package com.estructuras;

public class Busqueda{
    private int cantidad;
    private String keyword;
    public int getCantidad(){
        return cantidad;
    }

    public String getKeyword(){
        return keyword;
    }
    public void setCantidad( int cantidad ){
        this.cantidad = cantidad;
    }

    public void setKeyword( String keyword ){
        this.keyword = keyword;
    }
    public Busqueda( String keyword ){
        this.cantidad=1;
        this.keyword = keyword;
    }
    
    public Busqueda( int cantidad,String keyword ){
        this.cantidad = cantidad;
        this.keyword = keyword;
    }
    @Override
    public String toString(){
        return Integer.toString(cantidad)+","+keyword; 
        }
}

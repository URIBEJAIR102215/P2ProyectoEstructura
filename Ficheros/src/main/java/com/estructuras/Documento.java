
package com.estructuras;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
public class Documento {   
    private int numeroDeDocumento;
    private int numeroDeBusquedas;
    private String nombre;
    private String fechaAdicion;
    private String horaAdicion;
    public int getNumeroDeDocumento() {return numeroDeDocumento;}  
    public String getNombre() {return nombre;} 
    public Date getFechaAdicion() {
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        Date fecha;
        try {
            fecha = formatoFecha.parse(fechaAdicion);
            return fecha;
        } catch (ParseException ex) {
            Logger.getLogger(Documento.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public Date getHoraAdicion() {
        SimpleDateFormat formatoFecha = new SimpleDateFormat("HH:mm:ss");
        Date fecha;
        try {
            fecha = formatoFecha.parse(fechaAdicion);
            return fecha;
        } catch (ParseException ex) {
            Logger.getLogger(Documento.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public int getNumeroDeBusquedas(){return numeroDeBusquedas;}
    public void setNumeroDeDocumento(int numeroDeDocumento) {this.numeroDeDocumento = numeroDeDocumento;}  
    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setFecha(Date fecha){
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss");
        setFechaAdicion(formatoFecha.format(fecha));
        setHoraAdicion(formatoHora.format(fecha)); }
    private void setFechaAdicion(String fechaAdicion) {this.fechaAdicion = fechaAdicion;}
    private void setHoraAdicion(String horaAdicion) {this.horaAdicion = horaAdicion;}
    public void setNumeroDeBusquedas(int numeroDeBusquedas) {this.numeroDeBusquedas = numeroDeBusquedas;}
    public Documento(){}
    public Documento(int numeroDeDocumento, String nombre, Date fecha) {
       this.numeroDeDocumento = numeroDeDocumento;
       this.nombre = nombre;
       setFecha(fecha);
       numeroDeBusquedas=0;
    }
    public Documento(int numeroDeDocumento, String nombre, Date fecha,int busquedas) {
       this.numeroDeDocumento = numeroDeDocumento;
       this.nombre = nombre;
       setFecha(fecha);
       numeroDeBusquedas=busquedas;}
    public String toStringParaTabla(){
        return numeroDeDocumento+","+nombre+","+fechaAdicion+"     "+horaAdicion; }
   
    @Override
    public String toString() {
        return numeroDeDocumento + "," + nombre + "," + fechaAdicion +","+horaAdicion+","+numeroDeBusquedas;
    }
}

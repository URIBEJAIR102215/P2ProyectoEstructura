
package com.estructuras;

public class Nodo {

    private Documento documento;
    private Nodo siguiente;
      public Documento getDocumento() {return documento;}
    public Nodo getSiguiente() {return siguiente;}
    public void setSiguiente(Nodo siguiente) {this.siguiente = siguiente;}
    public void setDocumento(Documento documento) {this.documento = documento;}    //</editor-fold>
    public Nodo() {}
    public Nodo(Documento documento) {
        this.documento = documento;
    }    
    @Override
    public String toString() {
        return documento.toStringParaTabla();
    }
    
}

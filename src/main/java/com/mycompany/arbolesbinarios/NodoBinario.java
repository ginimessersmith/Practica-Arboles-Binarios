/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbinarios;

/**
 *
 * @author Gino
 */
public class NodoBinario<k, v> {


    private k clave;
    private v valor;
    private NodoBinario<k, v> hijoIzq;
    private NodoBinario<k, v> hijoDer;

    

    public NodoBinario(k clav, v valo) {
        this.clave = clav;
        this.valor = valo;
    }

    //SET
    public void setClave(k clav) {
        this.clave = clav;
    }

    public void setValor(v val) {
        this.valor = val;
    }

    public void setHijoIzquierdo(NodoBinario<k, v> hijoI) {
        this.hijoIzq = hijoI;
    }

    public void setHijoDerecho(NodoBinario<k, v> hijoD) {
        this.hijoDer = hijoD;
    }

    //GET
    public k getClave() {
        return this.clave;
    }

    public v getValor() {
        return this.valor;
    }

    public NodoBinario<k, v> getHijoIzquierdo() {
        return hijoIzq;
        //return this.hijoDer;
    }

    public NodoBinario<k, v> getHijoDerecho() {
        return hijoDer;
        //return this.hijoIzq;
    }

    //OTROS METODOS
    public boolean esHijoIzquierdoVacio() {
    //return this.hijoIzq==null;
    return NodoBinario.esNodoVacio(this.getHijoIzquierdo());
    }
    public boolean esHijoDerechoVacio() {
    //return this.hijoDer==null;
    return NodoBinario.esNodoVacio(this.getHijoDerecho());
    }
    public boolean esHoja() {
    return this.esHijoIzquierdoVacio()&&this.esHijoDerechoVacio();    
    }
     public boolean esNodoCompleto(){
    return !this.esHijoIzquierdoVacio()&&!this.esHijoDerechoVacio();
    }
    public static boolean esNodoVacio(NodoBinario nodo){
    return nodo==null;//otra forma return nodo==NodoBinario.nodoVacio();
    }
    public static  NodoBinario<?,?> nodoVacio(){
    return null;
    }//METODOS STATIC, SON METODOS QUE SE PUEDEN ACCEDER SIN NECESIDAD DE TENER UNA VARIABLE
    
    
   
}

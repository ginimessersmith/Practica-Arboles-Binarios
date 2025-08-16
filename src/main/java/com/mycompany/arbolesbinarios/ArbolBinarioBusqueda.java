/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbinarios;

import java.util.*;

/**
 *
 * @author Gino
 */
public class ArbolBinarioBusqueda<k extends Comparable<k>, v> implements IArbolesBusqueda<k, v> {

    protected NodoBinario<k, v> raiz;

    @Override
    public void vaciar() {
        this.raiz = (NodoBinario<k, v>) NodoBinario.nodoVacio();
    }

    @Override
    public boolean esArbolvacio() {
        return NodoBinario.esNodoVacio(raiz);
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int altura() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int nivel() {
        return 0;
    }
//-------------------------------------------------------------------------------CLAVE MINIMA
    @Override
    public k claveMinima() {
        if (this.esArbolvacio()) {
            return null;
        }
        NodoBinario<k, v> nodoActual = this.raiz;
        k minimo = this.raiz.getClave();
        while(nodoActual!=null){
            k claveActual = nodoActual.getClave();
            if(claveActual.compareTo(minimo)<=0){
                minimo=nodoActual.getClave();
            }
            if(claveActual.compareTo(nodoActual.getClave())<0){                
                nodoActual=nodoActual.getHijoIzquierdo();
            }else{
              nodoActual=nodoActual.getHijoDerecho();
            }
        }
        return minimo;
    }

    @Override
    public k claveMaxima() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
//------------------------------------------------------------------------------INSERTAR
    @Override
    public void insertar(k claveInsertar, v valorInsertar) {
        if (claveInsertar == null) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public insertar :Clave nulo");
        }
        if (valorInsertar == null) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public insertar :valor nulo");
        }
        if (this.esArbolvacio()) {
            this.raiz = new NodoBinario<>(claveInsertar, valorInsertar);
            return;
        }
        NodoBinario<k, v> nodoActual = this.raiz;
        NodoBinario<k, v> nodoAnterior = null;
        NodoBinario<k, v> nodoInsertar = new NodoBinario<>(claveInsertar, valorInsertar);
        while (nodoActual != null) {
            nodoAnterior = nodoActual;
            k claveActual = nodoActual.getClave();
            if (claveActual.compareTo(claveInsertar) < 0) {
                nodoActual = nodoActual.getHijoIzquierdo();
            } else {
                if (claveActual.compareTo(claveInsertar) > 0) {
                    nodoActual = nodoActual.getHijoDerecho();
                } else {
                    nodoActual.setValor(valorInsertar);
                    return;
                }
            }
        }
        if (nodoAnterior.getClave().compareTo(claveInsertar) < 0) {
            nodoAnterior.setHijoIzquierdo(nodoInsertar);
        } else {
            nodoAnterior.setHijoDerecho(nodoInsertar);
        }

    }
//------------------------------------------------------------------------------ELIMINAR EL NODO DEL ARBOL CON LA CLAVE
    @Override
    public void eliminar(k claveEliminar) {
        if (claveEliminar == null) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public v buscar :Clave nulo");
        }
        if (this.esArbolvacio()) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public v buscar :Clave nulo");
        }
        if (this.raiz.esHoja()) {
            if (this.raiz.getClave().compareTo(claveEliminar) == 0) {
                this.raiz = null;
            }
        }
        NodoBinario<k, v> nodoActual = raiz;

        while (nodoActual != null) {

            k claveActual = nodoActual.getClave();
            if (claveActual.compareTo(claveEliminar) < 0) {
                nodoActual = nodoActual.getHijoIzquierdo();
            } else {
                if (claveActual.compareTo(claveEliminar) > 0) {
                    nodoActual = nodoActual.getHijoDerecho();
                } else {
                    nodoActual = null;
                }
            }
        }

        return;
    }
//-------------------------------------------------------------------------------EL ARBOL CONTIENE ESA CLAVE???
    @Override
    public boolean contiene(k claveBuscar) {
        return (this.buscar(claveBuscar) == null) ? false : true;
    }
//-------------------------------------------------------------------------------BUSCAR CLAVE Y RETORNAR SU VALOR
    @Override
    public v buscar(k claveBuscar) {
        if (claveBuscar == null) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public v buscar :Clave nulo");
        }
        if (this.esArbolvacio()) {
            throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public v buscar :Clave nulo");
        }
        if (this.raiz.esHoja()) {
            if (this.raiz.getClave().compareTo(claveBuscar) == 0) {
                return this.raiz.getValor();
            } else {
                throw new IllegalArgumentException("Error :ArbolBinarioBusqueda==> public v buscar :la clave es distinta");
            }
        } else {
            NodoBinario<k, v> nodoActual = raiz;

            while (nodoActual != null) {

                k claveActual = nodoActual.getClave();
                if (claveActual.compareTo(claveBuscar) < 0) {
                    nodoActual = nodoActual.getHijoIzquierdo();
                } else {
                    if (claveActual.compareTo(claveBuscar) > 0) {
                        nodoActual = nodoActual.getHijoDerecho();
                    } else {
                        return nodoActual.getValor();
                    }
                }
            }

        }
        return null;
    }
//------------------------------------------------------------------------------RECORRIDO POR NIVELES DE K
    @Override
    public List<k> recorridoPorNivelesK() {
        List<k> listaClaves = new ArrayList<>();
        if (this.esArbolvacio()) {
            return listaClaves;
        }
        Queue<NodoBinario<k, v>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            NodoBinario<k, v> nodoActual = colaNodos.poll();
            listaClaves.add(nodoActual.getClave());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                colaNodos.offer(nodoActual.getHijoIzquierdo());
            }
            if (!nodoActual.esHijoDerechoVacio()) {
                colaNodos.offer(nodoActual.getHijoDerecho());
            }
        }
        return listaClaves;
    }
    //------------------------------------------------------------------------------RECORRIDO INORDEN DE K
    @Override
    public List<k> recorridoInOrdenK() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.  
    }
//------------------------------------------------------------------------------RECORRIDO PREORDEN DE K
    @Override
    public List<k> recorridoPreOrdenK() {
        List<k> listaClaves = new ArrayList<>();
        if (this.esArbolvacio()) {
            return listaClaves;
        }
        Stack<NodoBinario<k, v>> pilaNodos = new Stack<>();
        pilaNodos.push(this.raiz);
        while (!pilaNodos.isEmpty()) {
            NodoBinario<k, v> nodoActual = pilaNodos.pop();
            listaClaves.add(nodoActual.getClave());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                pilaNodos.push(nodoActual.getHijoIzquierdo());
            }
            if (!nodoActual.esHijoDerechoVacio()) {
                pilaNodos.push(nodoActual.getHijoDerecho());
            }
        }
        return listaClaves;
    }
//------------------------------------------------------------------------------RECORRIDO POSTORDEN DE K
    @Override
    public List<k> recorridoPostOrdenK() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

 //------------------------------------------------------------------------------RECORRIDO POR NIVELES DE V 

    @Override
    public List<v> recorridoPorNivelesV() {
        List<v> listaValores = new ArrayList<>();
        if (this.esArbolvacio()) {
            return listaValores;
        }
        Queue<NodoBinario<k, v>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            NodoBinario<k, v> nodoActual = colaNodos.poll();
            listaValores.add(nodoActual.getValor());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                colaNodos.offer(nodoActual.getHijoIzquierdo());
            }
            if (!nodoActual.esHijoDerechoVacio()) {
                colaNodos.offer(nodoActual.getHijoDerecho());
            }
        }
        return listaValores;
    }
//------------------------------------------------------------------------------RECORRIDO INORDEN DE V
    @Override
    public List<v> recorridoInOrdenV() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.   
    }
//------------------------------------------------------------------------------RECORRIDO PREORDEN DE V
    @Override
    public List<v> recorridoPreOrdenV() {
        List<v> listaValores = new ArrayList<>();
        if (this.esArbolvacio()) {
            return listaValores;
        }
        Stack<NodoBinario<k, v>> pilaNodos = new Stack<>();
        pilaNodos.push(this.raiz);
        while (!pilaNodos.isEmpty()) {
            NodoBinario<k, v> nodoActual = pilaNodos.pop();
            listaValores.add(nodoActual.getValor());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                pilaNodos.push(nodoActual.getHijoIzquierdo());
            }

            if (!nodoActual.esHijoDerechoVacio()) {
                pilaNodos.push(nodoActual.getHijoDerecho());
            }

        }
        return listaValores;
    }
//------------------------------------------------------------------------------RECORRIDO POSTORDEN DE V
    @Override
    public List<v> recorridoPostOrdenV() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}

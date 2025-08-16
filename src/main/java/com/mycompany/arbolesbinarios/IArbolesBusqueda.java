/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbinarios;

/**
 *
 * @author Gino
 */
import java.util.*;
public interface IArbolesBusqueda <k extends Comparable<k>,v> {
   void vaciar();
   boolean esArbolvacio();
   int size();
   int altura();
   int nivel();
   k claveMinima();
   k claveMaxima();
   //k claveSuelo();si esta condecimales devuelve la parte entera
   //k claveTecho();
   void insertar(k clave, v valor);
   void eliminar(k clave);
   boolean contiene(k clave);
   v buscar(k clave);
   List<k> recorridoInOrdenK();
   List<k> recorridoPreOrdenK();
   List<k> recorridoPostOrdenK();
   List<k> recorridoPorNivelesK();
   List<v> recorridoPorNivelesV();
   List<v> recorridoInOrdenV();
   List<v> recorridoPreOrdenV();
   List<v> recorridoPostOrdenV();
   //if (claveInsertar == null) {
//            throw new IllegalArgumentException("Error:ArbolBinarioBusqueda==>void insertar:Clave nulo");
//        }
//        if (valorInsertar == null) {
//            throw new IllegalArgumentException("Error:ArbolBinarioBusqueda==>void insertar:Valor nulo");
//        }
//        if (this.esArbolvacio()) {
//            this.raiz = new NodoBinario<>(claveInsertar, valorInsertar);
//            return;
//        }
//        NodoBinario<k, v> nodoActual = raiz;
//        NodoBinario<k, v> nodoAnterior = null;
//        NodoBinario<k, v> nodoInsertar = new NodoBinario<>(claveInsertar, valorInsertar);
//        while (nodoActual != null) {
//            nodoAnterior = nodoActual;
//            k claveActual = nodoActual.getClave();
//            if (claveActual.compareTo(claveInsertar) > 0) {
//                nodoActual = nodoActual.getHijoDerecho();
//            } else {
//                if (claveActual.compareTo(claveInsertar) < 0) {
//                    nodoActual = nodoActual.getHijoDerecho();
//                } else {//si la clave ya existe reemplazamos su valor
//                    nodoActual.setValor(valorInsertar);
//                    return;
//                }
//            }
//        }
//        if (nodoAnterior.getClave().compareTo(claveInsertar) > 0) {
//            nodoAnterior.setHijoDerecho(nodoInsertar);
//        } else {
//            if (nodoAnterior.getClave().compareTo(claveInsertar) < 0) {
//                nodoAnterior.setHijoIzquierdo(nodoInsertar);
//            } else {
//                return;
//            }
//        }
}

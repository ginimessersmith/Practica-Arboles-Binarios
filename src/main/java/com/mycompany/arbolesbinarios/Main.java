/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbinarios;

/**
 *
 * @author Gino
 */
public class Main {
     
    public static void main(String[] Argumentos) {
    ArbolBinarioBusqueda<Integer,String> arbol1 = new ArbolBinarioBusqueda<>();
    arbol1.insertar(70,"HM");
    arbol1.insertar(35,"EK");
    arbol1.insertar(80,"TA");
    arbol1.insertar(36,"FE");
    arbol1.insertar(81,"VB");
    arbol1.insertar(79,"MK");
    arbol1.insertar(78,"LP");
    arbol1.insertar(15,"CP");
    arbol1.insertar(16,"CZ");
    arbol1.insertar(10,"CA");
    arbol1.insertar(11,"CF");
    
    System.out.println("Recorrido por nivel del Arbol 1 (Claves) : "+arbol1.recorridoPorNivelesK());
    System.out.println("Recorrido por nivel del Arbol 1 (Valores) : "+arbol1.recorridoPorNivelesV());
    System.out.println("Recorrido por PreOrden del Arbol 1 (Claves) : "+arbol1.recorridoPreOrdenK());
    System.out.println("Recorrido por PreOrden del Arbol 1 (Valores) : "+arbol1.recorridoPreOrdenV());
    if(arbol1.contiene(83)){
         System.out.println("el arbol contiene la clave");
    }else{
         System.out.println("el arbol no contiene la clave");
    }
    System.out.println("La clave minima del Arbol 1 es : "+arbol1.claveMinima());
    
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.upana.poolhilos;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 * @author Gianc
 */
public class Main {
    public static int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                                11, 12, 13, 14, 15, 16, 17, 18, 19, 20}; //listado de numeros enteros (se agrega static para ejecutar el array en nuestro main)    
            
    public static void main(String[] args) {
        
        //creamos pool (con 4 hilos)
        ExecutorService pool = Executors.newFixedThreadPool(4);
        
        //loopeamos el array para que calcule el cuadrado de cada númeor
        for(int i = 0; i < nums.length; i++){
            final int numTarea = 1; //numero de tarea ejecutandose
            final int iterador = nums[i];
            pool.execute(()->{
                System.out.printf("Tarea %02d ejecutada por %s%n" ,
                    numTarea, Thread.currentThread().getName());    
                
                try {
                    //calculamos cuadrados
                    double result = Math.pow(iterador, 2);
                    
                    System.out.println("El resultado del numero " + iterador + " es: " + result);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException();
                }
            });          
        }
        
        pool.shutdown();
        
        System.out.println("Pool finalizado");
        
    }
}

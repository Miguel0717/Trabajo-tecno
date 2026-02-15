/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.techworldapp;
import java.util.Scanner;
/**
 *
 * @author ANGEL OROZCO
 */
public class TechWorldApp {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       Dispositivo model = new Dispositivo();
       
       System.out.println("=================================================\nTECHWORLD - SISTEMA DE DISPO\n=================================================");
       System.out.println("MENU PRINCIPAL\n--------------\n1. Crear nuevo dispositivo\n2. Ver informacion del dispositivo actual\n3. Modificar datos del dispositivo\n4. Aplicar descuento y ver precio final\n0. Salir");
       System.out.println("Digite Opcion::");
       int menu = Integer.parseInt(sc.nextLine());
       
     
       
       if(menu==1){       
        model.registrar();
        
       }
       
      
       
       
       }
       
       
      
     
      
   }
      
     
        
    


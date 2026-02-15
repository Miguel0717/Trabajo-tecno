/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techworldapp;
import java.util.Scanner;
/**
 *
 * @author ANGEL OROZCO
 
 *///atrivutos privados//
public class Dispositivo {
  
   Scanner sc = new Scanner(System.in);
    
   private String codigo_prod;
   private String tipo_prod;
   private String marca_prod;
   private String modelo_prod;
   private double precio_prod;
   
   private int Stock_prod;
   private int garantiames_prod;
   boolean oferta;
   //contructor vacio//
   public Dispositivo(){
   
       this.tipo_prod="N/A";
       this.marca_prod="N/A";
       this.modelo_prod="N/A";
       this.precio_prod=0;
   }
    //constrcutor con parametros privados//
   public Dispositivo(String codigo_prod,String tipo_prod, String marca_prod, String modelo_prod, double precio_prod) {
      this.codigo_prod =codigo_prod;
      this.tipo_prod = tipo_prod;
      this.marca_prod = marca_prod;
      this.modelo_prod = modelo_prod;
      this.precio_prod = precio_prod;
   }
   
   
        public void registrar(){
        System.out.print("=================================================\nCREAR NUEVO DISPOSITIVO\n=================================================\n");
        System.out.println("ingrese codigo del producto:");
        String codigo= sc.nextLine();
        System.out.println("ingrese tipo del tecnologia==CELULAR==TABLET=LAPTOP:");
        String tipo_prod = sc.nextLine();
        System.out.println("ingrese marca del dispositivo:");
        String marca_prod = sc.nextLine();
        System.out.println("ingrese el modelo:");
        String modelo_prod = sc.nextLine();
        System.out.println("ingrese el precio:");
        double precio_prod = sc.nextDouble();
        
        }
   
   
   //get//
   private String condigo_prod;

    public String getCondigo_prod() {
        return condigo_prod;
    }

    public String getTipo_prod() {
        return tipo_prod;
    }

    public String getMarca_prod() {
        return marca_prod;
    }

    public String getModelo_prod() {
        return modelo_prod;
    }

    public double getPrecio_prod() {
        return precio_prod;
    }
   
    //set//

    public void setTipo_prod(String tipo_prod) {
        this.tipo_prod = tipo_prod;
    }

    public void setMarca_prod(String marca_prod) {
        this.marca_prod = marca_prod;
    }

    public void setPrecio_prod(double precio_prod) {
        this.precio_prod = precio_prod;
    }

    public void setGarantiames_prod(int garantiames_prod) {
        this.garantiames_prod = garantiames_prod;
    }
    
    
    
}

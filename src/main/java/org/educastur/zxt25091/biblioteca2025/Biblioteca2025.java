/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.educastur.zxt25091.biblioteca2025;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import javax.print.attribute.standard.PrinterStateReasons;

/**
 *
 * @author 1dawd03
 */
public class Biblioteca2025 {
    private static ArrayList<Libro> libros = new ArrayList<>();
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Prestamo> prestamos = new ArrayList<>();
    private static ArrayList<Prestamo> prestamosHist = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        cargaDatos(); //llama al método que carga todos los datos de la biblioteca
        menuOpciones(); // Llama al menú de opciones y al submenú de opciones
    }
    /**
     *  Sirve para ver un listado del Arraylist de la biblioteca
     */
    public static void listarContactos(){
    System.out.println("\n===== LISTADO COMPLETO =====\n");

    System.out.println("=== LIBROS ===");
    for (Libro l : libros) {
        System.out.println(l);
    }

    System.out.println("\n=== USUARIOS ===");
    for (Usuario u : usuarios){
        System.out.println(u);
    }

    System.out.println("\n=== PRÉSTAMOS ===");
    for (Prestamo p : prestamos){
        System.out.println(p);
    }
}

    /**
     * Sirve para cargar los datos de la biblioteca
     */
    public static void cargaDatos(){
        libros.add(new Libro("1-11","El Hobbit","JRR Tolkien","Aventuras",3)); 
        libros.add(new Libro("1-22","El Silmarillon","JRR Tolkien","Aventuras",3)); 
        libros.add(new Libro("1-33","El Medico","N. Gordon","Aventuras",4)); 
        libros.add(new Libro("1-44","Chaman","N. Gordon","Aventuras",3)); 
        libros.add(new Libro("1-55","Momo","M. Ende","Aventuras",2)); 
        libros.add(new Libro("1-66","Paraiso inhabitado","A.M.Matute","Aventuras",2)); 
        libros.add(new Libro("1-77","Olvidado Rey Gudu","A.M.Matute","Aventuras",0)); 
        libros.add(new Libro("1-88","El ultimo barco","D.Villar","Novela Negra",3)); 
        libros.add(new Libro("1-99","Ojos de agua","D.Villar","Novela Negra",0)); 

        usuarios.add(new Usuario("11","Ana","ana@email.com","621111111")); 
        usuarios.add(new Usuario("22","David","david@email.com","622222222")); 
        usuarios.add(new Usuario("33","Bea","bea@email.com","623333333")); 
        usuarios.add(new Usuario("44","Lucas","lucas@email.com","624444444")); 
        usuarios.add(new Usuario("55","Carlota","carlota@email.com","625555555")); 
        usuarios.add(new Usuario("66","Juan","juan@email.com","626666666"));
        
        LocalDate hoy= LocalDate.now();
        prestamos.add(new Prestamo(libros.get(0),usuarios.get(0), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(1),usuarios.get(0), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5),usuarios.get(0), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5),usuarios.get(1), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(1),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(2),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(6),usuarios.get(4), hoy,hoy.plusDays(2)));
        prestamos.add(new Prestamo(libros.get(6),usuarios.get(1), hoy,hoy.plusDays(5)));
    }
    /**
     * sirve para desplegar el menu de opciones de la biblioteca
     */
    
    public static void menuOpciones(){
        Scanner sc=new Scanner (System.in);
        int opcion=0;
        do{
            System.out.println("\n\n\n\n\n\t\t\tMenú de opciones Biblioteca 2025");
            System.out.println("\t\t\t1. LIBROS");
            System.out.println("\t\t\t2. USUARIOS");
            System.out.println("\t\t\t3. PRESTAMOS");
            System.out.println("\t\t\t4. LISTADOS");
            System.out.println("\t\t\t9. SALIR");
            opcion=sc.nextInt();
            sc.nextLine();
            switch(opcion){
                case 1:{
                    menuLibros();
                    break;
                }
                case 2:{
                    menuUsuarios();
                    break;
                }
                case 3:{
                    menuPrestamos();
                    break;
                }
                case 4:{
                    menuListados();
                    break;
                }
            }
        }while (opcion != 9);
    }
/**
 * sirve para desplegar el submenu de opciones de la biblioteca
 */
    
    private static void menuLibros() {
        Scanner sc=new Scanner (System.in);
        int opcion=0;
        do{
           System.out.println("\n\n\n\n\n\t\t\t\tLIBROS\n");
            System.out.println("\t\t\t\t1 - NUEVO LIBRO");
            System.out.println("\t\t\t\t2 - ELIMINAR LIBRO");
            System.out.println("\t\t\t\t3 - MODIFICAR LIBRO");
            System.out.println("\t\t\t\t4 - LISTADO GENERAL DE LIBROS");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion=sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:{
                    nuevoLibro();
                    break;
                }    
                case 2:{
                    eliminarLibro();
                    break;
                } 
                case 3:{
                    modificarLibros();
                    break;
                } 
                case 4:{
                    listaLibros();
                    break;
                } 
            }
        }while (opcion !=9);
    }

    private static void menuUsuarios() {
        Scanner sc=new Scanner (System.in);
        int opcion=0;
        do{
            System.out.println("\n\n\n\n\n\t\t\t\tUSUARIOS");
            System.out.println("\t\t\t\t1 - NUEVO USUARIO");
            System.out.println("\t\t\t\t2 - ELIMINAR USUARIO");
            System.out.println("\t\t\t\t3 - MODIFICAR USUARIO");
            System.out.println("\t\t\t\t4 - LISTADO GENERAL DE USUARIOS");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion=sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:{
                    nuevoUsuario();
                    break;
                }    
                case 2:{
                    eliminarUsuario();
                    break;
                } 
                case 3:{
                    modificarUsuario();
                    break;
                } 
                case 4:{
                    listaUsuarios();
                    break;
                } 
            }
        }while (opcion !=9);
    }
    
    private static void menuPrestamos() {
        Scanner sc=new Scanner (System.in);
        int opcion=0;
        do{
            System.out.println("\n\n\n\n\n\t\t\t\tPRESTAMOS\n");
            System.out.println("\t\t\t1 NUEVO PRESTAMO");
            System.out.println("\t\t\t2 DEVOLUCION PRESTAMO");
            System.out.println("\t\t\t3 PRORROGAR PRESTAMO");
            System.out.println("\t\t\t4 LISTADO GENERAL DE PRESTAMOS");
            System.out.println("\t\t\t9 SALIR");
            opcion=sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:{
                    nuevoPrestamo();
                    break;
                }    
                case 2:{
                    devolucion();
                    break;
                } 
                case 3:{
                    prorroga();
                    break;
                } 
                case 4:{
                    listaPrestamos();
                    break;
                } 
            }
        }while (opcion !=9);
    }

    private static void menuListados() {
        Scanner sc=new Scanner (System.in);
    int opcion=0;
    do{
        System.out.println("\t\t\t1 LISTADO 1");
        System.out.println("\t\t\t2 LISTADO 2");
        System.out.println("\t\t\t3 LISTADO 3");
        System.out.println("\t\t\t4 LISTADO 4");
        System.out.println("\t\t\t9 SALIR");

        opcion = sc.nextInt();
        sc.nextLine(); 

        switch(opcion){
            case 1:
                for (Libro l : libros) System.out.println(l);
                break;
            case 2:
                for (Usuario u : usuarios) System.out.println(u);
                break;
            case 3:
                for (Prestamo p : prestamos) System.out.println(p);
                break;
            case 4:
                listarContactos();
                break;
        }

    }while (opcion !=9);
}

    
    /**
     * sirve para buscar el nuevo usuario isbn o dni del prestamo del libro
     */
    private static void nuevoPrestamo(){
        String dni, isbn;
        int posUsuario, posLibro;
        System.out.println("Teclea DNI usuario:");
        dni=sc.next();
        posUsuario=buscaDni(dni);
        if (posUsuario==-1){
            System.out.println("Ese usuario no existe");
        }else{
            System.out.println("Teclea ISBN libro:");
            isbn=sc.next();
            posLibro=buscaIsbn(isbn);
            LocalDate hoy=LocalDate.now();
            prestamos.add(new Prestamo(libros.get(posLibro),usuarios.get(posUsuario),hoy,hoy.plusDays(15)));
            libros.get(posLibro).setEjemplares(libros.get(posLibro).getEjemplares()-1);
             System.out.println("Préstamo realizado y grabado en el ArrayList");
        }
    }
    
     /**
     * Método para realizar una prórroga a un préstamo ampliando su fechaDev 15 días más
     */
    private static void prorroga() {
        System.out.print("DNI usuario: ");
        String dni=sc.next();
        System.out.print("ISBN Libro: ");
        String isbn=sc.next();
        int posPrestamo=buscaPrestamo(dni, isbn);
        if (posPrestamo==-1){
            System.out.println("No hay ningun préstamo con esos datos");
        }else{
            prestamos.get(posPrestamo).setFechaDev(prestamos.get(posPrestamo).getFechaDev().plusDays(15));
            System.out.println("Se amplió el plazo del préstamo 15 días");
        }
    }

   
     /**
     * Método para realizar una devolución. Consiste en poner hoy como FechaDev, añadir el préstamo a la colección prestamosHist y eliminarlo de la colección prestamos
     */

    private static void devolucion() {
        System.out.print("DNI usuario: ");
        String dni=sc.next();
        System.out.print("ISBN Libro: ");
        String isbn=sc.next();
        int posPrestamo=buscaPrestamo(dni,isbn);
        if (posPrestamo==-1){
            System.out.println("No hay ningun préstamo con esos datos");
        }else{
            prestamos.get(posPrestamo).setFechaDev(LocalDate.now());
            libros.get(buscaIsbn(isbn))
              .setEjemplares(libros.get(buscaIsbn(isbn)).getEjemplares()+1);
            prestamosHist.add(prestamos.get(posPrestamo));
            prestamos.remove(posPrestamo);
        }
    }


    
    /**
     * sirve para buscar el dni
     * @param dni
     * @param dni
     * @param dni
     * @return 
     */
    public static int buscaDni (String dni){
        int pos =-1;
        for (int i = 0; i < usuarios.size(); i++){
            if (usuarios.get(i).getDni().equals(dni)){
                pos=i;
                break;
            }
        }
        return pos;
    }
    
    private static int buscaIsbn(String bn) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listaPrestamos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void nuevoUsuario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void eliminarUsuario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void modificarUsuario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listaUsuarios() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void nuevoLibro() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void eliminarLibro() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void modificarLibros() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listaLibros() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static int buscaPrestamo(String dni, String bn) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}



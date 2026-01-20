/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.educastur.zxt25091.biblioteca2025;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import javax.print.attribute.standard.PrinterStateReasons;
import org.educastur.zxt25091.biblioteca2025.Prestamo;
import org.educastur.zxt25091.biblioteca2025.Usuario;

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
         CargaDatosExam();
         /*uno();
         dos();
         tres();
         cuatro();
         cinco();*/
        /*listadosConStreams();*/
        cargaDatos(); //llama al método que carga todos los datos de la biblioteca*/
        /*menuOpciones(); // Llama al menú de opciones y al submenú de opciones*/
        //MODIFICACION REALIZADA PARA HACER PUSH
        /*ordenacionesConStreams();*/
        System.out.println(numPrestamosLibro("1-33")); //se pone el numero de prestamos que deseas calcular
    }
    
    /*private static void uno(){
        System.out.print("ISBN libro para consultar prestamos:");
        String isbn=sc.next();
        int posLibro=buscaisbn(isbn);
        if (posLibro==-1){
            System.out.println("Ese no ISBN no existe en la biblioteca"); 
        }else{
            System.out.println("Prestamos activos de " + libros.get(posLibro).getIsbn());
            int cuentaActivos=0;
            for (Prestamo p : prestamos) {
                if(p.getLibroPrest().equals(libros.get(posLibro))){
                    System.out.println(p);
                    cuentaActivos++;
                }
    }
        }
    }
    private static void dos(){
        System.out.println("Libros NUNCA prestados:");
        for (Libro libro : libros) {
        for (Prestamo p : prestamos) {
            if (p.getLibroPrest().getIsbn().equals(l.getIsbn())) {
             
            }
        }
        for (Prestamo p : prestamosHist) {
            if (p.getUsuarioPrest().getDni().equals(u.getDni())) {
                System.out.println(p);
            }
            }
        }
    }*/

 



    
    /**
     *  Sirve para ver un listado del Arraylist de la biblioteca
     */
    /*public static void listarContactos(Iterable<Prestamo> prestamos){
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
}*/

    /**
     * Sirve para cargar los datos de la biblioteca
     */
    
    public static void listadosConStreams(){
        //Listados generales de libros y usuarios con STREAMS
        System.out.println("Libros listados desde un STREAM:");
        libros.stream().forEach(l->System.out.println(l));
        System.out.println("\nUsuarios listados desde un STREAM:");
        usuarios.stream().forEach(u->System.out.println(u));
        
        //Listados selectivos (filter) con STREAMS
        System.out.println("\nLibros de la seccion aventuras:");
        libros.stream().filter(l-> l.getGenero().equalsIgnoreCase("aventuras"))
                       .forEach(l->System.out.println(l));
        
        System.out.println("\nLibros de la seccion novela negra o del autor JRR tolkien:");
        libros.stream().filter(l-> l.getGenero().equalsIgnoreCase("novela negra")
                       || l.getAutor().equalsIgnoreCase("jrr tolkien"))
                       .forEach(l->System.out.println(l));
        
        System.out.println("\nPrestamos fuera de plazo:");
        prestamos.stream().filter(p-> p.getFechaDev().isBefore(LocalDate.now()))
                       .forEach(p->System.out.println(p));
        
        System.out.println("\nPrestamos activos y no activos del usuario(teclear NOMBRE):");
        String nombre=sc.next();
        prestamos.stream().filter(p->p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre))
                .forEach(p->System.out.println(p));
        prestamosHist.stream().filter(p->p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre))
                .forEach(p->System.out.println(p));
        
        System.out.println("\nPrestamos Fuera de plazo de un usuario(teclear NOMBRE):");
        String nombre2=sc.next();
        prestamos.stream().filter(p->p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre2)
                        && p.getFechaDev().isBefore(LocalDate.now()))
                        .forEach(p->System.out.println(p));
        
        System.out.println("\nPrestamos activos de libros del genero aventuras:");
        prestamos.stream().filter(p->p.getLibroPrest().getGenero().equalsIgnoreCase("aventuras"))
                .forEach(p->System.out.println(p));
    }  
    
    public static void ordenacionesConStreams() {
        //Ordenaciones con STREAMS
        System.out.println("Listado de libros ordenados alfabeticamente por título:");
        libros.stream().sorted().forEach(l->System.out.println(l));
       
        System.out.println("\nListado de prestamos ordenados por fecha prestamos:");
        prestamos.stream().sorted().forEach(p->System.out.println(p));
    }
    
    //sirve para calcular el numero de prestamos isbn
    public static  int numPrestamosLibro(String isbn) {
        int cont=0;
         for (Prestamo p : prestamos){
             if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)){
                 cont++;
             }
         }  
         for (Prestamo p : prestamosHist){
             if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)){
                 cont++;
    }
         }
        return cont;
    }
 
    public static void CargaDatosExam(){
        libros.add(new Libro("1-11", "El Hobbit", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-22", "El Silmarillon", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4));
        libros.add(new Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3));
        libros.add(new Libro("1-55", "Momo", "M. Ende", "Aventuras", 2));
        libros.add(new Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
        libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute", "Aventuras", 0));
        libros.add(new Libro("1-88", "El ultimo barco", "D.Villar", "Novela Negra", 3));
        libros.add(new Libro("1-99", "Ojos de agua", "D.Villar", "Novela Negra", 0));

        usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
        usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
        usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
        usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
        usuarios.add(new Usuario("55", "Carlota", "carlota@email.com", "625555555"));
        usuarios.add(new Usuario("66", "Juan", "juan@email.com", "626666666"));

        LocalDate hoy = LocalDate.now(); //OBTENEMOS LA FECHA DE HOY CON EL MÉTODO now()

        //PRESTAMOS "NORMALES" REALIZADOS HOY Y QUE SE HAN DE DEVOLVER EN 15 DÍAS
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(4), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(1), hoy, hoy.plusDays(15)));
        //PRESTAMOS QUE YA TENIAN QUE HABER SIDO DEVUELTOS PORQUE SU FECHA DE DEVOLUCIÓN ES ANTERIOR A HOY
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(1), hoy.minusDays(17), hoy.minusDays(2)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(18), hoy.minusDays(3)));
        prestamos.add(new Prestamo(libros.get(2), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));

        //PRESTAMOS HISTORICOS QUE YA HAN SIDO DEVUELTOS Y POR TANTO ESTÁN EN LA COLECCION prestamosHist
        prestamosHist.add(new Prestamo(libros.get(0), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(2), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(4), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(5), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(1), usuarios.get(1), hoy.minusDays(20), hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(2), hoy.minusDays(10), hoy));
        prestamosHist.add(new Prestamo(libros.get(6), usuarios.get(3), hoy.minusDays(10), hoy));
    }
    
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
        
         LocalDate hoy= LocalDate.now(); //OBTENEMOS LA FECHA DE HOY CON EL MÉTODO now()
        
	//PRESTAMOS "NORMALES" REALIZADOS HOY Y QUE SE HAN DE DEVOLVER EN 15 DÍAS
	prestamos.add(new Prestamo(libros.get(0),usuarios.get(0), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(1),usuarios.get(0), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5),usuarios.get(0), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(6),usuarios.get(4), hoy,hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(6),usuarios.get(1), hoy,hoy.plusDays(15)));
	//PRESTAMOS QUE YA TENIAN QUE HABER SIDO DEVUELTOS PORQUE SU FECHA DE DEVOLUCIÓN ES ANTERIOR A HOY
        prestamos.add(new Prestamo(libros.get(5),usuarios.get(1), hoy.minusDays(17),hoy.minusDays(2)));
        prestamos.add(new Prestamo(libros.get(1),usuarios.get(4), hoy.minusDays(18),hoy.minusDays(3)));
        prestamos.add(new Prestamo(libros.get(2),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        
        //PRESTAMOS HISTORICOS QUE YA HAN SIDO DEVUELTOS Y POR TANTO ESTÁN EN LA COLECCION prestamosHist
	prestamosHist.add(new Prestamo(libros.get(0),usuarios.get(0), hoy.minusDays(20),hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(2),usuarios.get(0), hoy.minusDays(20),hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(7),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(5),usuarios.get(4), hoy.minusDays(20),hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(1),usuarios.get(1), hoy.minusDays(20),hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(7),usuarios.get(2), hoy.minusDays(15),hoy));
        prestamosHist.add(new Prestamo(libros.get(6),usuarios.get(3), hoy.minusDays(15),hoy));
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
     /**
     * Método para buscar un libro en la colección libros
     * @param isbn (String) del libro a buscar en la colección
     * @return posición (int) del libro el Arraylist, valor -1 si no se encuentra
     */
    public static int buscaIsbn(String isbn){
        int pos=-1;
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)){
                pos=i;
                break;
            }
        }
        return pos;       
    }
     /**
     * Método para buscar un préstamo en la colección préstamos
     * @param dni (String) del usuario que realizó el préstamo
     * @param isbn (String) del libro prestado
     * @return posición (int) del préstamo en el Arraylist, 
     *         valor -1 si no se encuentra un préstamo con esos datos
     */
    public static int buscaPrestamo(String dni, String isbn){
        int pos=-1;
        for (int i = 0; i < prestamos.size(); i++) {
            if (prestamos.get(i).getUsuarioPrest().getDni().equals(dni)
                && prestamos.get(i).getLibroPrest().getIsbn().equals(isbn)){   
                pos=i;
                break;
            }
        }
        return pos;       
    }
    /**
     * sirve para saber el listado de prestamos
     */
    private static void listaPrestamos(){
        System.out.println("Préstamos activos fuera de plazo");
        for (Prestamo p : prestamos){
            if (p.getFechaDev().isBefore(LocalDate.now())){
                System.out.println("Libro fuera de plazo:");
                System.out.println(p);
            }
        }
        System.out.println("Préstamos activos y en plazo");
        for (Prestamo p : prestamos){
            if (!p.getFechaDev().isBefore(LocalDate.now())){
                System.out.println(p);
            }
        }
        System.out.println("");
        System.out.println("Préstamos activos historicos");
        for (Prestamo p: prestamosHist){
            System.out.println(p);
        }
    }
    /**
     * sirve para consultar el usuario de prestamos activos o historicos
     */
    /*private static void uno(){
        System.out.println("DNI usuario para consultar prestamos:");
        String dni=sc.next();
        int pos=buscaDni(dni);
        if (pos==-1){
            System.out.println("Ese DNI no existe en la biblioteca");
        }else{
            System.out.println("Prestamos activos de" + usuarios.get(pos).getNombre());
            for (Prestamo p : prestamos){
                if (p.getUsuarioPrest().equals(usuarios.get(pos))){
                    System.out.println(p);
                }
            }
            System.out.println("Prestamos historicos de" + usuarios.get(pos).getNombre());
            for (Prestamo p : prestamosHist){
                if(p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)){
                    System.out.println(p);
                }
            }
        }
    }*/
    //MÉTODO PARA MOSTRAR Y CONTABILIZAR LOS PRESTAMOS DE UN USUARIO/A
    /*public static void dos(){
        System.out.print("DNI usuario para consultar prestamos:");
        String dni=sc.next();
        int pos=buscaDni(dni);
        if (pos==-1){
            System.out.println("Ese no DNI no existe en la biblioteca"); 
        }else{
            System.out.println("Prestamos activos de " + usuarios.get(pos).getNombre());
            int cuentaActivos=0;
            for (Prestamo p : prestamos) {
                if(p.getUsuarioPrest().equals(usuarios.get(pos))){
                    System.out.println(p);
                    cuentaActivos++;
                }
            }
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + cuentaActivos + " prestamos actualmente");
          
            System.out.println("\nPrestamos históricos de " + usuarios.get(pos).getNombre());
            int cuentaHistoricos=0;
            for (Prestamo p : prestamosHist) {
                if(p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)){
                    System.out.println(p);
                    cuentaHistoricos++;
                }
            }
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + cuentaHistoricos + " prestamos historicos");
            int totales=cuentaActivos+cuentaHistoricos;
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + totales + " prestamos en total");
        }
    }*/
    
    public static void prestamosFueraDePlazo() {
    LocalDate hoy = LocalDate.now();

    System.out.println(" Préstamos fuera de plazo ");
    for (Prestamo p : prestamos) {
        if (p.getFechaDev().isBefore(hoy)) {
            System.out.println(p);
        }
    }
}
   public static void librosPorAutor() {
    System.out.print("Autor a buscar: ");
    String autor = sc.nextLine();

    for (Libro l : libros) {
        if (l.getAutor().equalsIgnoreCase(autor)) {
            System.out.println(l);
        }
    }
}
    public static void totalUsuarios() {
    System.out.println("Total de usuarios: " + usuarios.size());
}
   public static void librosAgotados() {
    System.out.println(" Libros sin ejemplares ");
    for (Libro l : libros) {
        if (l.getEjemplares() == 0) {
            System.out.println(l);
        }
    }
}
   public static void prestamosDeUnUsuario() {
    System.out.print("Introduce DNI: ");
    String dni = sc.next();

    System.out.println(" Préstamos activos ");
    for (Prestamo p : prestamos) {
        if (p.getUsuarioPrest().getDni().equals(dni)) {
            System.out.println(p);
        }
    }

    System.out.println("\n Préstamos históricos ");
    for (Prestamo p : prestamosHist) {
        if (p.getUsuarioPrest().getDni().equals(dni)) {
            System.out.println(p);
        }
    }
}

    /*public static void librosPorCategoria() {
    System.out.print("Introduce categoría: ");
    String categoria = sc.nextLine();

    for (Libro l : libros) {
        if (l.getCategoria().equalsIgnoreCase(categoria)) {
            System.out.println(l.getTitulo());
        }
    }
}*/
  /* public static void totalPrestamosActivos() {
    System.out.println("Préstamos activos: " + prestamos.size());
}
   public static void librosConMasEjemplares() {
    System.out.print("Número mínimo: ");
    int minimo = sc.nextInt();

    for (Libro l : libros) {
        if (l.getEjemplares() > minimo) {
            System.out.println(l);
        }
    }
}
    public static void usuariosConPrestamosActivos() {
    System.out.println(" Usuarios con préstamos activos ");

    for (Usuario u : usuarios) {
        for (Prestamo p : prestamos) {
            if (p.getUsuarioPrest().getDni().equals(u.getDni())) {
                System.out.println(u);
                break; 
            }
        }
    }
}
    public static void prestamosQueVencenHoy() {
    LocalDate hoy = LocalDate.now();
    System.out.println(" Préstamos que vencen hoy ");

    for (Prestamo p : prestamos) {
        if (p.getFechaDev().isEqual(hoy)) {
            System.out.println(p);
        }
    }
}
   public static void librosNuncaPrestados() {

    System.out.println(" Libros que nunca se han prestado ");

    for (Libro l : libros) {
        

        for (Prestamo p : prestamos) {
            if (p.getLibroPrest().getIsbn().equals(l.getIsbn())) {
                break;
            }
        }

        for (Prestamo p : prestamosHist) {
            if (p.getLibroPrest().getIsbn().equals(l.getIsbn())) {
                break;
            }
        }

        
    }
}
    public static void totalPrestamos() {
    int total = prestamos.size() + prestamosHist.size();
    System.out.println("Número total de préstamos: " + total);
}
  public static void librosPrestadosAhora() {
    System.out.println(" Libros prestados actualmente ");

    for (Prestamo p : prestamos) {
        System.out.println(p.getLibroPrest());
    }
}
   public static void titulosPrestadosPorUsuario() {
    System.out.print("DNI del usuario: ");
    String dni = sc.next();

    for (Prestamo p : prestamos) {
        if (p.getUsuarioPrest().getDni().equals(dni)) {
            System.out.println(p.getLibroPrest().getTitulo());
        }
    }
}
  public static void usuariosSinPrestamos() {

    for (Usuario u : usuarios) {

        int contador = 0;

        
        for (Prestamo p : prestamos) {
            if (p.getUsuarioPrest().getDni().equals(u.getDni())) {
                contador++;
            }
        }

        
        for (Prestamo p : prestamosHist) {
            if (p.getUsuarioPrest().getDni().equals(u.getDni())) {
                contador++;
            }
        }

        
        if (contador == 0) {
            System.out.println(u);
        }
    }
}
  public static void totalEjemplares() {
    int suma = 0;

    for (Libro l : libros) {
        suma += l.getEjemplares();
    }

    System.out.println("Total de ejemplares disponibles: " + suma);
}
   public static void prestamosDeHoy() {
    LocalDate hoy = LocalDate.now();

    for (Prestamo p : prestamos) {
        if (p.getFechaPrest().isEqual(hoy)) {
            System.out.println(p);
        }
    }
}
    /*public static void buscarPorCategoria() {
    System.out.print("Categoría: ");
    String cat = sc.nextLine();*/

    /*for (Libro l : libros) {
        if (l.getCategoria().equalsIgnoreCase(cat)) {
            System.out.println(l);
        }
    }
}*/
    /*public static void vecesPrestadoLibro() {
    System.out.print("ISBN: ");
    String isbn = sc.next();

    int contador = 0;

    for (Prestamo p : prestamos) {
        if (p.getLibroPrest().getIsbn().equals(isbn)) {
            contador++;
        }
    }

    for (Prestamo p : prestamosHist) {
        if (p.getLibroPrest().getIsbn().equals(isbn)) {
            contador++;
        }
    }

    System.out.println("Ese libro ha sido prestado " + contador + " veces");
}
   public static void libroConMasEjemplares() {
    if (libros.size() == 0) return;

    Libro mayor = libros.get(0);

    for (Libro l : libros) {
        if (l.getEjemplares() > mayor.getEjemplares()) {
            mayor = l;
        }
    }

    System.out.println("Libro con más ejemplares:");
    System.out.println(mayor);
}*/
   


  
    private static void nuevoLibro() {
        System.out.println("Funcionalidad de añadir libro no implementada todavía.");
    }

    private static void eliminarLibro() {
        System.out.println("Funcionalidad de eliminar libro no implementada todavía.");
    }

    private static void modificarLibros() {
        System.out.println("Funcionalidad de modificar libro no implementada todavía.");
    }

    private static void listaLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    private static void nuevoUsuario() {
        System.out.println("Funcionalidad de añadir usuario no implementada todavía.");
    }

    private static void eliminarUsuario() {
        System.out.println("Funcionalidad de eliminar usuario no implementada todavía.");
    }

    private static void modificarUsuario() {
        System.out.println("Funcionalidad de modificar usuario no implementada todavía.");
    }

    private static void listaUsuarios() {
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }
    //METODO STOCK LIBRO, EN EL QUE SE VAN A PRODUCIR/LANZAR LAS EXCEPCIONES

    private static void nuevoPrestamo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /*private static void cargaDatosExam() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }*/

 public int stockLibro(String isbn) throws LibroNoExiste, LibroNoDisponible {
        int pos=buscaIsbn(isbn);
        if (pos==-1)throw new LibroNoExiste ("No existe en esta biblioteca la referencia: " + isbn);
        else if (libros.get(pos).getEjemplares() == 0){
            /*String cadena="No hay unidades del libro " + libros.get(pos).getTitulo() +
                    " disponibles actualmente" 
                    + "\nFechas de devolución previstas: ";
            for (Prestamo p : prestamos) {
                if(p.getLibroPrest().getIsbn().equals(isbn)){
                    cadena= cadena + "\n * " + p.getFechaDev();
                }
            }*/
            throw new LibroNoDisponible("Existe pero estan todas las unidades en préstamo"); 
        } return pos; 
 }
 //METODO NUEVO PRESTAMO, EN EL QUE USAMOS EL MÉTODO ANTERIOR Y EN EL QUE HAY QUE TENER EN CUENTA CON UN TRY-CATCH LAS EXCEPCIONES QUE SE PUEDEN PRODUCIR EN stockLibro
/*private void nuevoPrestamo() {
        System.out.println("Identificacion del usuario:");
        String dni=solicitaDni();
        int posUsuario = buscaDni(dni);
        
        if (posUsuario==-1){
            System.out.println("No es aun usuario de la biblioteca");
        }else{
            System.out.println("Identificacion del libro:"); 
            String isbn=solicitaIsbn();
            
            try{
                int posLibro=stockLibro(isbn); // LLAMO AL METODO stockLibro, PUEDEN SALTAR 2 EXCEPCIONES
                LocalDate hoy=LocalDate.now();
                prestamos.add(new Prestamo(libros.get(posLibro),usuarios.get(posUsuario),hoy,hoy.plusDays(15)));
                libros.get(posLibro).setEjemplares(libros.get(posLibro).getEjemplares()-1);
            }catch (LibroNoExiste e){
                System.out.println(e.getMessage());
            }catch (LibroNoDisponible e){
                System.out.println(e.getMessage());
            }     
        }
    }*/
// CÓDIGO DE LAS EXCEPCIONES. IRÁ EN 2 CLASES APARTE

    private String solicitaIsbn() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private String solicitaDni() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

public class LibroNoDisponible extends Exception{

    public LibroNoDisponible(String cadena) {
        super(cadena);
    }
    
}

public class LibroNoExiste extends Exception {
    public LibroNoExiste(String cadena){                                                                        
                 super(cadena); //Llama al constructor de Exception y le pasa el contenido de cadena              
    }
}

    /*private static void tres() {
        System.out.println("Funcionalidad no implementada todavía.");
    }

    private static void cuatro() {
        System.out.println("Funcionalidad no implementada todavía.");
    }

    private static void cinco() {
        System.out.println("Funcionalidad no implementada todavía.");
    }

    private static int buscaisbn(String bn) {
        return buscaIsbn(bn);
    }

    private static void listarContactos() {
        listarContactos(prestamos);
    }

    private static void cargaDatosExam() {
        CargaDatosExam();
    }*/

    private static void listarContactos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}



package bibliotecasp;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Biblioteca implements Exportable{
    private Repositorio<Libro> libros; 
    private Repositorio<Socio> socios;
    private Repositorio<Prestamo> prestamos;
    
    public Biblioteca(){ 
        libros = new Repositorio<>();
        socios = new Repositorio<>();
        prestamos = new Repositorio<>();
    }
    
    public void agregarLibro(Libro libro){
        libros.agregar(libro);
    }
    public void agregarSocio(Socio socio){
        socios.agregar(socio);
    }
    
    public Libro buscarLibro(String codigo){
        for(Libro libro : libros.obtenerTodos()){ 
            if(libro.getCodigo().equalsIgnoreCase(codigo)){
                return libro;
            }
        }
        return null;
    }
    public Socio buscarSocio(String dni){
        for(Socio socio : socios.obtenerTodos()){
            if(socio.getDni().equalsIgnoreCase(dni)){
                return socio;
            }
        }
        return null;
    }
    
    public void realizarPrestamo(String codigoLibro, String dni){
        Libro libro = buscarLibro(codigoLibro);
        if(libro == null){
            System.out.println("Libro inexistente.");
            return;
        }
        if(!libro.isDisponible()){ 
            System.out.println("El libro ya está prestado.");
            return; 
        }
        Socio socio = buscarSocio(dni);
        if(socio == null){
            System.out.println("Socio inexistente.");
            return;
        }
        Prestamo prestamo = new Prestamo(libro, socio);
        prestamos.agregar(prestamo);
        System.out.println("Préstamo registrado correctamente.");
    }
    
    
    public Prestamo buscarPrestamoActivo(String codigoLibro){
        for(Prestamo prestamo : prestamos.obtenerTodos()){
            if(prestamo.getLibro().getCodigo().equalsIgnoreCase(codigoLibro)&& prestamo.getFechaDevolucion() == null){
                return prestamo;
            }
        }
        return null;
    }
    
    public void devolverLibro(String codigoLibro){
        Prestamo prestamo = buscarPrestamoActivo(codigoLibro); 
        if(prestamo == null){
            System.out.println("No existe un préstamo activo para ese libro.");
            return;
        }
        prestamo.devolverLibro();
        System.out.println("Libro devuelto correctamente.");
        
    }

    
    private <T> void mostrarLista(Repositorio<T> repositorio){
        if (repositorio.obtenerTodos().isEmpty()){
            System.out.println("No hay registros. ");
            return;
        }
        for (T elemento : repositorio.obtenerTodos()){
            System.out.println(elemento);
        }
    }
    public void listarSocios(){
        mostrarLista(socios);
    }
    public void listarLibros(){
        mostrarLista(libros);
    }
    public void listarPrestamos(){
        mostrarLista(prestamos);
    }

    @Override
    public void exportarTxT(String nombreArchivo) throws IOException {
        PrintWriter salida = new PrintWriter(new FileWriter(nombreArchivo));
        salida.println("=====LIBROS=====");
        for (Libro libro : libros.obtenerTodos()){
            salida.println(libro);
        }
        
        salida.println();
        salida.println("=====SOCIOS=====");
        for(Socio socio : socios.obtenerTodos()){
            salida.println(socio);
        }
        
        salida.println();
        salida.println("=====PRESTAMOS=====");
        for(Prestamo prestamo : prestamos.obtenerTodos()){
            salida.println(prestamo);
        }
        salida.close();
    }

    
    public void guardarDatos(String archivo){
        try{
            ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo));
            salida.writeObject(this);
            salida.close();
            System.out.println("Datos guardados correctamente.");
        }catch (Exception e) {
            System.out.println("Error al guardar los datos");
        }
    }
    
    public static Biblioteca cargarDatos(String archivo){
        try{
            ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo));
            
            Biblioteca biblioteca = (Biblioteca) entrada.readObject();
            entrada.close();
            return biblioteca;
        }catch (Exception e){
            return new Biblioteca();
        }
    }
        
    
}

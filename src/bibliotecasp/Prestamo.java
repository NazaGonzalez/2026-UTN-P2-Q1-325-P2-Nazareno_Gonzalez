package bibliotecasp;

import java.io.Serializable;
import java.time.LocalDate;

public class Prestamo implements Serializable{
    private Libro libro;
    private Socio socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Libro libro, Socio socio) {
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = LocalDate.now(); 
        this.fechaPrestamo = null; 
        
        libro.setDisponible(false);
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    public void devolverLibro(){
        fechaDevolucion = LocalDate.now();
        libro.setDisponible(true); 
    }

    @Override
    public String toString() {
        return "Prestamo: " + 
                " | libro: " + libro.getTitulo() +
                " | socio: " + socio.getNombre() + socio.getApellido() + 
                " | fechaPrestamo: " + fechaPrestamo + 
                " | fechaDevolucion: " + fechaDevolucion;
    } 
}
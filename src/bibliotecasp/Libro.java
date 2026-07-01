package bibliotecasp;

import java.io.Serializable;

public class Libro implements Serializable{
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;

    public Libro(String codigo, String titulo, String autor, int anioPublicacion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Libro){
            Libro otro = (Libro) obj;
            return this.codigo.equalsIgnoreCase(otro.codigo);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Libro: " + titulo +
                " | codigo: " + codigo +
                " | autor: " + autor +
                " | anioPublicacion: " + anioPublicacion +
                " | disponible=" + disponible;
    }

}

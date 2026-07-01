package bibliotecasp;

import java.io.Serializable;
import java.util.ArrayList;

public class Repositorio <T> implements Serializable {
        private ArrayList<T> elementos;
    
    public Repositorio(){
        elementos = new ArrayList<>();
    }
    
    public void agregar(T elemento){
        if (elementos.contains(elemento)){
            System.out.println("Elemento Duplicado");
        }
        else{
            elementos.add(elemento);
            System.out.println("Elemento agregado");
        }
    }
    
    public ArrayList<T> obtenerTodos(){
        return elementos;
    }
}

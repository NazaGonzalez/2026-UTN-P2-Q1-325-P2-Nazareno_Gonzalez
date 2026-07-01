package bibliotecasp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        Biblioteca biblioteca = Biblioteca.cargarDatos("biblioteca.dat");
        
        int opcion;
        
        do{

            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1. Agregar libro");
            System.out.println("2. Agregar socio");
            System.out.println("3. Realizar préstamo");
            System.out.println("4. Devolver libro");
            System.out.println("5. Listar libros");
            System.out.println("6. Listar socios");
            System.out.println("7. Listar préstamos");
            System.out.println("8. Exportar TXT");
            System.out.println("9. Guardar datos");
            System.out.println("0. Salir");

            opcion = teclado.nextInt();
            teclado.nextLine();
            
            switch(opcion){ 
                case 1:
                    System.out.println("Codigo: ");
                    String codigo = teclado.nextLine();
                    
                    System.out.println("Titulo: ");
                    String titulo = teclado.nextLine();
                    
                    System.out.println("Autor: ");
                    String autor = teclado.nextLine();
                    
                    System.out.println("Año: ");
                    int anio = teclado.nextInt();
                    teclado.nextLine();
                    
                    biblioteca.agregarLibro(new Libro(codigo, titulo, autor, anio));
                    
                    break;
                    
                case 2:
                    System.out.println("Numero de socio; ");
                    int numero = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Apellido: ");
                    String apellido = teclado.nextLine();

                    System.out.print("DNI: ");
                    String dni = teclado.nextLine();
                    
                    biblioteca.agregarSocio(new Socio(numero, nombre, apellido, dni));
                    
                    break;
                    
                case 3:
                    System.out.print("Código del libro: ");
                    codigo = teclado.nextLine();

                    System.out.print("DNI del socio: ");
                    dni = teclado.nextLine();

                    biblioteca.realizarPrestamo(codigo,dni);

                    break;
                    
                case 4:
                    System.out.print("Código del libro: ");

                    codigo = teclado.nextLine();

                    biblioteca.devolverLibro(codigo);
                    
                    break;
                    
                case 5:
                    biblioteca.listarLibros();
                    break;
                    
                case 6:
                    biblioteca.listarSocios();
                    break;
                    
                case 7: 
                    biblioteca.listarPrestamos();
                    break;
                    
                case 8: 
                    try{
                        biblioteca.exportarTxT("biblioteca.txt");
                        System.out.println("Informacion exportada");
                    }catch(Exception e){
                        System.out.println("No se pudo exportar");
                    }
                    break;
                
                case 9:
                    biblioteca.guardarDatos("biblioteca.dat");
                    break;
                    
                case 0:
                    biblioteca.guardarDatos("biblioteca.dat");
                    System.out.println("hasta luego.");
            }

        }while(opcion!=0);   
        
    }
    
}

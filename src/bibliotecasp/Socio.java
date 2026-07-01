package bibliotecasp;

public class Socio extends Persona{
    private int nroSocio;

    public Socio(int nroSocio, String nombre, String apellido, String dni) {
        super(nombre, apellido, dni);
        this.nroSocio = nroSocio;
    }

    public int getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(int nroSocio) {
        this.nroSocio = nroSocio;
    }

    @Override
    public String toString() {
        return "Socio Numero: " + nroSocio + " | " + super.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Socio otro = (Socio) obj;
        return getDni().equalsIgnoreCase(otro.getDni());
    }
}

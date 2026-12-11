public class NucleoEnergia implements Prototype {
    private String nombre;
    private int capacidad;

    public NucleoEnergia(String nombre, int capacidad){
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    public static NucleoEnergia crearInicial(){
        return new NucleoEnergia("Núcleo principal", 300);
    }
    @Override 
    public NucleoEnergia clonar(){
        return new NucleoEnergia(nombre, capacidad);
    }
}

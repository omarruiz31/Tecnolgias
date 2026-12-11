import java.util.*; 

public class App{
	public static void main(String[] args) throws Exception {
		NucleoEnergia nucleoOriginal = NucleoEnergia.crearInicial();
		Motor motorOriginal = new Motor("Motor principal", 500, nucleoOriginal); 
		Nave naveOriginal = new Nave("Interceptor", 100, motorOriginal, new ArrayList<> (List.of(new Arma("Laser", 60), new Arma("Misil", 120)  )), 
		new Tripulacion("Ordis", "7741") );

		List <Nave> naves = new ArrayList<>(); 
		naves.add(naveOriginal); 

		Nave clon1 = new Nave(naveOriginal.getNombre(), naveOriginal.getEscudo(), naveOriginal.getMotor(), naveOriginal.getArmas(), naveOriginal.getTripulacion());
		Nave clon2 = new Nave(naveOriginal.getNombre(), naveOriginal.getEscudo(), naveOriginal.getMotor(), naveOriginal.getArmas(), naveOriginal.getTripulacion());
		Nave clon3 = new Nave(naveOriginal.getNombre(), naveOriginal.getEscudo(), naveOriginal.getMotor(), naveOriginal.getArmas(), naveOriginal.getTripulacion());
		naves.add(clon1); naves.add(clon2); naves.add(clon3); 

		clon1.setEscudo(150); 
		
		mostrarTodas(naves, "Estado inicial"); 

		clon1.getMotor().setPotencia(750); 
		mostrarTodas(naves, "Se modifica potencia del motor"); 
		
	}
	public static void mostrarTodas( List<Nave> naves, String Titulo ){
		System.out.println("\n === " + Titulo + " ==="); 
		for(int i = 0; i < naves.size(); i++) naves.get(i).mostrar(i); 
	}
}

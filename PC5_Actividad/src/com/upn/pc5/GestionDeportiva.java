package com.upn.pc5;
import java.util.ArrayList;
import java.util.List;

public class GestionDeportiva {

	private List<Jugador> listaJugadores = new ArrayList<>();
	
	public void Registro(String nombre) throws Exception {
        
        if (nombre.isEmpty()) {
            throw new Exception("FATAL ERROR: EL NOMBRE DEBE ESTAR LLENO");
        }
        Jugador nuevo = new Jugador(nombre);
        listaJugadores.add(nuevo);
        System.out.println("SE REGISTRO CON EXITO");
	}
	
	public void Registro(String nombre, String posicion) throws Exception {
        if (nombre == null || posicion == null) {
            throw new Exception("DATOS INCOMPLETOS");
        }
        
        Jugador nuevo = new Jugador(nombre, posicion);
        listaJugadores.add(nuevo);
        System.out.println("REGISTRO DE NOMBRE Y POSICIÓN EXITOSOS");
    }
	
	public void mostrarEquipo() {
        System.out.println("\n LISTA DEL EQUIPO");
        for (Jugador j : listaJugadores) {
            System.out.println(j);
        }
    }
	
}
	
	


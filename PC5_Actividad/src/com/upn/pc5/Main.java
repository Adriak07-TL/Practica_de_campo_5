package com.upn.pc5;

public class Main {

	public static void main(String[] args) {
		GestionDeportiva sistema = new GestionDeportiva();
		
		
	          try {
            sistema.Registro("Adrián"); 
            sistema.Registro("Julio", "Delantero");

           
            sistema.Registro(""); 
	          } catch (Exception e) {
		            System.out.println("ALERTA: " + e.getMessage());
		        }
      

        
        sistema.mostrarEquipo();

	}

}

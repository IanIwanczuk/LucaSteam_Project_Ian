package service;

import java.util.ArrayList;

import data.JuegoDataImpl;
import data.JuegoDataInt;
import model.Juego;
import utils.enums.Plataformas;

public class JuegoServiceImpl implements JuegoServiceInt {
	
	JuegoDataInt jd = new JuegoDataImpl();

	@Override
	public boolean altaJuego() {
		System.out.println("Creamos un juego con datos del usuario o de un fichero");
		Juego p = new Juego();
		System.out.println("Mandamos el Juego al area de datos");
		
		return jd.altaJuego(p);
	}

	@Override
	public Juego getJuegoPorNombre() {
		String nombre = "nombre";
		System.out.println("Seleccionamos un nombre por el cual buscar");
		
		return jd.getJuegoPorNombre(nombre);
	}

	@Override
	public Juego getJuegoPorPlataforma() {
		System.out.println("Seleciconamos una plataforma");
		Plataformas pl = Plataformas.PC;
		System.out.println("Buscamos en la base de datos");
		
		return jd.getJuegosPorPlataforma(pl);
	}

	@Override
	public boolean actualizarJuego() {
		System.out.println("Primero buscamos un juego en la bbdd");
		String nombre = "nombre";
		ArrayList<Juego> listaJuegos = jd.getJuegosPorNombre(nombre);
		
		System.out.println("Lo actualizamos y lo enviamos al area de datos");
		juego.setEditor("Activision");
		
		return jd.actualizarJuego(juego);
	}

	@Override
	public boolean borrarJuegoPorId() {
		System.out.println("Seleccionamos una ID numerica");
		int id = 35;
		
		System.out.println("Lo borramos en bbdd");
		return jd.borrarJuegoPorId(id);
	}

	@Override
	public boolean borrarJuegoPorNombre() {
		System.out.println("Seleccionamos un nombre y lo borramos en bbdd");
		String nombre = "nombre";
		
		return jd.borrarJuegoPorNombre(nombre);
	}
	
	
}

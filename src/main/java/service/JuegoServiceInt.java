package service;

import model.Juego;

public interface JuegoServiceInt {
	
	public boolean altaJuego();
	
	public Juego getJuegoPorNombre();
	
	public Juego getJuegoPorPlataforma();
	
	public boolean actualizarJuego();
	
	public boolean borrarJuegoPorId();

	public boolean borrarJuegoPorNombre();
}

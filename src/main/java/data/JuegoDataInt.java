package data;

import java.util.ArrayList;

import model.Juego;
import utils.enums.Plataformas;

public interface JuegoDataInt {
	// Create -------------------------------------
	/**
	 * Dado un objeto Juego recibido como parametro, lo subiremos a la base de datos
	 * @param juego
	 * @return
	 */
	public boolean altaJuego(Juego juego);
	
	
	
	// Read ---------------------------------------
	/**
	 * Obtenemos un juego de la base de datos a partir de su nombre
	 * @param nombre
	 * @return (LISTA)
	 */
	public ArrayList<Juego> getJuegosPorNombre(String nombre);
	
	/**
	 * Obtenemos un juego de la base de datos con una plataforma (Enum) recibida como parametro
	 * @param plataforma
	 * @return (LISTA)
	 */
	public ArrayList<Juego> getJuegosPorPlataforma(Plataformas plataforma);
	
	
	
	// Update -------------------------------------
	/**
	 * Actualizamos los datos de un juego recibido como parametro, en la base de datos
	 * @param juego
	 * @return
	 */
	public boolean actualizarJuego(Juego juego);
	
	
	
	// Delete -------------------------------------
	/**
	 * Borramos un juego en la base de datos según la ID recibida por parametro
	 * @param id
	 * @return
	 */
	public boolean borrarJuegoPorId(int id);
	
	/**
	 * Borramos un juego en la base de datos según el nombre recibido por parametro
	 * @param nombre
	 * @return
	 */
	public boolean borrarJuegoPorNombre(String nombre);
}

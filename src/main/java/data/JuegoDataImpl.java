package data;

import java.util.ArrayList;
import java.util.List;

import model.Juego;
import utils.enums.Plataformas;

public class JuegoDataImpl implements JuegoDataInt {
	
	private List<Juego> listaJuegos = new ArrayList<>();
	
	@Override
	public boolean altaJuego(Juego juego) {
		System.out.println(">> Damos de alta un juego");
		listaJuegos.add(juego);
		return true;
	}

	@Override
	public ArrayList<Juego> getJuegosPorNombre(String nombre) {
		System.out.println(">> Buscamos por nombre");
		return new ArrayList<Juego>();
	}

	@Override
	public ArrayList<Juego> getJuegosPorPlataforma(Plataformas plataforma) {
		System.out.println(">> Obtenemos un juego por plataforma");
		return new ArrayList<Juego>();
	}

	@Override
	public boolean actualizarJuego(Juego juego) {
		System.out.println(">> Actualizamos el juego recibido por parametro");
		return false;
	}

	@Override
	public boolean borrarJuegoPorId(int id) {
		System.out.println(">> Borramos un juego por ID");
		return false;
	}

	@Override
	public boolean borrarJuegoPorNombre(String nombre) {
		System.out.println(">> Borramos un juego por nombre");
		return false;
	}

	public List<Juego> getListaJuegos() {
		return listaJuegos;
	}

	public void setListaJuegos(List<Juego> listaJuegos) {
		this.listaJuegos = listaJuegos;
	}
}

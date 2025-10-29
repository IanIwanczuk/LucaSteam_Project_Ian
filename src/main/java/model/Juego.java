package model;

import java.util.List;

import utils.enums.Plataformas;
import utils.enums.Generos;

public class Juego {
	private int id;
	private int ranking;
	private String nombre;
	private List<Generos> generos;
	private int ano;
	private List<Plataformas> plataformas;
	private String editor;
	private int na_sales;
	private int eu_sales;
	private int jp_sales;
	private int other_sales;
	private int global_sales;
	
	public Juego() {
		super();
	}
	
	public Juego(int id, int ranking, String nombre, List<Generos> generos, int ano, List<Plataformas> plataformas,
			String editor, int na_sales, int eu_sales, int jp_sales, int other_sales, int global_sales) {
		super();
		this.id = id;
		this.ranking = ranking;
		this.nombre = nombre;
		this.generos = generos;
		this.ano = ano;
		this.plataformas = plataformas;
		this.editor = editor;
		this.na_sales = na_sales;
		this.eu_sales = eu_sales;
		this.jp_sales = jp_sales;
		this.other_sales = other_sales;
		this.global_sales = global_sales;
	}
	
	public int getRanking() {
		return ranking;
	}
	public void setRanking(int ranking) {
		this.ranking = ranking;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<Generos> getGeneros() {
		return generos;
	}
	public void setGeneros(List<Generos> generos) {
		this.generos = generos;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public List<Plataformas> getPlataformas() {
		return plataformas;
	}
	public void setPlataformas(List<Plataformas> plataformas) {
		this.plataformas = plataformas;
	}
	public String getEditor() {
		return editor;
	}
	public void setEditor(String editor) {
		this.editor = editor;
	}
	public int getNa_sales() {
		return na_sales;
	}
	public void setNa_sales(int na_sales) {
		this.na_sales = na_sales;
	}
	public int getEu_sales() {
		return eu_sales;
	}
	public void setEu_sales(int eu_sales) {
		this.eu_sales = eu_sales;
	}
	public int getJp_sales() {
		return jp_sales;
	}
	public void setJp_sales(int jp_sales) {
		this.jp_sales = jp_sales;
	}
	public int getOther_sales() {
		return other_sales;
	}
	public void setOther_sales(int other_sales) {
		this.other_sales = other_sales;
	}
	public int getGlobal_sales() {
		return global_sales;
	}
	public void setGlobal_sales(int global_sales) {
		this.global_sales = global_sales;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Juego [id="+ id +", ranking=" + ranking + ", nombre=" + nombre + ", generos=" + generos + ", ano=" + ano
				+ ", plataformas=" + plataformas + ", editor=" + editor + ", na_sales=" + na_sales + ", eu_sales="
				+ eu_sales + ", jp_sales=" + jp_sales + ", other_sales=" + other_sales + ", global_sales="
				+ global_sales + "]";
	}
	
}

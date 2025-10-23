package frasecelebre;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FraseCelebre implements Comparable <FraseCelebre>{
	private int anio;
	private String autor;
	private String frase;
	
	public FraseCelebre(int anio, String autor, String frase) {
		this.anio=anio;
		this.autor=autor;
		this.frase=frase;
	}
	public int getAnio() {
		return anio;
	}
	
	public String getAutor() {
		return autor;
	}

	@Override
	public int compareTo(FraseCelebre o) {
		int diferenciaAnios= this.anio - o.getAnio();
		if(diferenciaAnios!=0)
			return -diferenciaAnios;
		else {
			return this.autor.compareTo(o.getAutor());
		}
	}
	
	public static String calcularModaDeAutores(ArrayList <FraseCelebre> array) {
		String autorModal=null;
		int maximasApariciones=0;
		Map<String,Integer> map=new HashMap <String,Integer>();
		for(FraseCelebre a:array) {
			int contador=0;
			String autor=a.getAutor();
			
			if(map.containsKey(autor)) 
				contador = map.get(autor);
			
			map.put(autor,++contador);
			
			if(contador>maximasApariciones) {
				maximasApariciones=contador;
				autorModal= autor;
			}
		}
		return autorModal;
		}
		
			
				
			
				
		
	
	}
}

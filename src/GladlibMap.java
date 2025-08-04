import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import edu.duke.FileResource;
import edu.duke.URLResource;

public class GladlibMap {

	private HashMap<String, ArrayList<String>> myMap;
	private ArrayList<String> cont;
	private ArrayList<String> contArrayList;
	private String[] categorias;

	private Random myRandom;
	private static String dataSourceURL = "http://dukelearntoprogram.com/course3/data";
	private static String dataSourceDirectory = "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\data";

	public GladlibMap() {
		this.myRandom = new Random();
		this.myMap = new HashMap<>();
		this.cont = new ArrayList<>();
		this.contArrayList = new ArrayList<>();
		this.categorias = new String[] { "adjective", "animal", "colo", "country", "fruit", "name", "noun", "timeframe",
				"verb" };
		this.initializeFromSource(dataSourceDirectory);
	}

	public GladlibMap(String source) {
		this.contArrayList = new ArrayList<>();
		this.cont = new ArrayList<>();
		this.myRandom = new Random();
		this.myMap = new HashMap<>();
		this.categorias = new String[] { "adjective", "animal", "colo", "country", "fruit", "name", "noun", "timeframe",
				"verb" };
		initializeFromSource(source);
	}

	// initializeFromSource -> almacena el contenido de los archivos palabra por
	// palabra.
	private void initializeFromSource(String source) {
		for (String Ct : categorias) {
			myMap.put(Ct, readIt(Ct));
			contArrayList.add(Ct);
		}
	}

	// randomFrom -> devuelve una palabra aleatoria que está dentro de un
	// ArrayList<String>
	private String randomFrom(ArrayList<String> source) {
		int index = myRandom.nextInt(source.size());
		return source.get(index);
	}

	// getSubstitute ->selecciona y devuelve un reemplazo adecuado para un marcador
	// de posición
	private String getSubstitute(String label) {
		initializeFromSource(label);

		if (myMap.containsKey(label)) {
			return randomFrom(myMap.get(label));
		}
		return "Etiqueta erronea";
	}

	// ----------------------------------------------------------------------------------------------------
	// Devuelve el número total de palabras en todas las ArrayList del HashMap.
	private int totalPalabrasEnMapa() {
		int cont = 0;
		for (String ct : categorias) {
			ArrayList<String> lista = myMap.get(ct);
			if (lista != null) {
				cont += lista.size();
			}
		}
		return cont;
	}

	// --------------------------------------------------------------------------------------------------
	// Devuelve el número total de palabras en las ArrayLists de las categorías que
	// se utilizaron para un GladLib concreto.
	private int totalPalabrasConsideradas() {
		int cont = 0;
		for (String ct : contArrayList) {
			cont += myMap.get(ct).size();
		}
		return cont;
	}

	// reemplaza una cadena que contiene un marcador de posición
	private String processWord(String w) {

		int first = w.indexOf("<");
		int last = w.indexOf(">", first);
		if (first == -1 || last == -1) {
			return w;
		}
		String prefix = w.substring(0, first);
		String suffix = w.substring(last + 1);

		String sub;

		do {
			sub = getSubstitute(w.substring(first + 1, last));
		} while (cont.contains(sub)); // Sigue buscando mientras la palabra ya esté usada
		cont.add(sub);

		return prefix + sub + suffix;
	}

	// ----------------------------------------------------------------------------------------------------------
	// printOut -> asegura que el texto se imprima con un formato legible,
	// respetando el ancho máximo de líneas
	private void printOut(String s, int lineWidth) {
		int charsWritten = 0;
		// s.split("\\s+" -> divide la cadena en palabras
		for (String w : s.split("\\s+")) {
			if (charsWritten + w.length() > lineWidth) {
				System.out.println();
				charsWritten = 0;
			}
			System.out.print(w + " ");
			charsWritten += w.length() + 1;
		}
	}

	// ---------------------------------------------------------------------------------------------
	// fromTemplate -> Este método lee el contenido de un archivo o URL, procesa
	// cada palabra de la plantilla y reemplaza
	// los marcadores de posición con palabras aleatorias seleccionadas de las
	// listas correspondientes.
	private String fromTemplate(String source) {
		String story = "";
		if (source.startsWith("http")) {
			URLResource resource = new URLResource(source);
			// words-> Divide el contenido del archivo o recurso en palabras
			for (String word : resource.words()) {
				story = story + processWord(word) + " ";
			}
		} else {
			FileResource resource = new FileResource(source);
			for (String word : resource.words()) {
				story = story + processWord(word) + " ";
			}
		}
		return story;
	}

	// -----------------------------------------------------------------------------------
	// readIt -> Leer contenido de archivos locales o páginas web y almacenarlo en
	// un ArrayList<String>.
	private ArrayList<String> readIt(String source) {
		ArrayList<String> list = new ArrayList<String>();
		// startsWith -> verifica si una cadena comiensa con un prefijo.
		if (source.startsWith("http")) {
			// URLResource -> accede y procesa el contenido de un recurso en linea.
			URLResource resource = new URLResource(source);
			for (String line : resource.lines()) {
				list.add(line);
			}
		} else {
			FileResource resource = new FileResource("C:\\Users\\n" + //
					"athaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\__MACOSX\\data\\._"
					+ source + ".txt");
			for (String palabras : resource.words()) {
				list.add(palabras);
			}
		}
		return list;
	}

	public void makeStory() {
		cont.clear();
		System.out.println("\n");
		String story = fromTemplate(
				"C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\data\\madtemplate3.txt");
		printOut(story, 60);
	}

	public static void main(String[] args) {
		GladlibMap ObjGladMap = new GladlibMap();
		// ObjGladMap.makeStory();
		System.out.println("Total de palabras es: " + ObjGladMap.totalPalabrasEnMapa());
	}

}

import edu.duke.*;
import java.util.*;

public class GladLib {
	private ArrayList<String> adjectiveList;
	private ArrayList<String> nounList;
	private ArrayList<String> colorList;
	private ArrayList<String> countryList;
	private ArrayList<String> nameList;
	private ArrayList<String> animalList;
	private ArrayList<String> timeList;
	private ArrayList<String> verbList;
	private ArrayList<String> fruitList;
	private ArrayList<String> cont;
	
	
	private Random myRandom;
	
	private static String dataSourceURL = "http://dukelearntoprogram.com/course3/data";
	private static String dataSourceDirectory = "C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\data";
	
	public GladLib(){
		initializeFromSource(dataSourceDirectory);
		myRandom = new Random();
		cont = new ArrayList<>();
	}
		
	public GladLib(String source){
		initializeFromSource(source);
		myRandom = new Random();
		cont = new ArrayList<>();
	}
	//initializeFromSource -> almacena el contenido de lso archivos palabra por palabra.
	private void initializeFromSource(String source) {
		adjectiveList= readIt(source+"/adjective.txt");	
		nounList = readIt(source+"/noun.txt");
		colorList = readIt(source+"/color.txt");
		countryList = readIt(source+"/country.txt");
		nameList = readIt(source+"/name.txt");		
		animalList = readIt(source+"/animal.txt");
		timeList = readIt(source+"/timeframe.txt");	
		verbList = readIt(source+"/verb.txt");	
		fruitList = readIt(source+"/fruit.txt");	
	}
	//randomFrom -> devuelve una palabra aleatoria que está dentro de un ArrayList<String>
	private String randomFrom(ArrayList<String> source){
		int index = myRandom.nextInt(source.size());
		return source.get(index);
	}
	//getSubstitute ->selecciona y devuelve un reemplazo adecuado para un marcador de posición
	private String getSubstitute(String label) {
		if (label.equals("country")) {
			return randomFrom(countryList);
		}
		if (label.equals("color")){
			return randomFrom(colorList);
		}
		if (label.equals("noun")){
			return randomFrom(nounList);
		}
		if (label.equals("name")){
			return randomFrom(nameList);
		}
		if (label.equals("adjective")){
			return randomFrom(adjectiveList);
		}
		if (label.equals("animal")){
			return randomFrom(animalList);
		}
		if (label.equals("timeframe")){
			return randomFrom(timeList);
		}
		if (label.equals("number")){
			return ""+myRandom.nextInt(50)+5;
		}
		if (label.equals("verb")){
			return randomFrom(verbList);
		}
		if (label.equals("fruit")){
			return randomFrom(fruitList);
		}
		return "**UNKNOWN**";
	}

	//reemplaza una cadena que contiene un marcador de posición 
	private String processWord(String w){

		int first = w.indexOf("<");
		int last = w.indexOf(">",first);
		if (first == -1 || last == -1){                                         
			return w;
		}
		String prefix = w.substring(0,first);
		String suffix = w.substring(last+1);

		String sub;
        
		 do {
			sub = getSubstitute(w.substring(first + 1, last));
        } while (cont.contains(sub)); // Sigue buscando mientras la palabra ya esté usada
		cont.add(sub);

		return prefix+sub+suffix;
	}
			
	//printOut -> asegura que el texto se imprima con un formato legible, respetando el ancho máximo de líneas
	private void printOut(String s, int lineWidth){
		int charsWritten = 0;
		//s.split("\\s+" -> divide la cadena en palabras
		for(String w : s.split("\\s+")){
			if (charsWritten + w.length() > lineWidth){
				System.out.println();
				charsWritten = 0;
			}
			System.out.print(w+" ");
			charsWritten += w.length() + 1;
		}
	}
	// fromTemplate -> Este método lee el contenido de un archivo o URL, procesa cada palabra de la plantilla y reemplaza 
	//los marcadores de posición con palabras aleatorias seleccionadas de las listas correspondientes.
	private String fromTemplate(String source){
		String story = "";
		if (source.startsWith("http")) {
			URLResource resource = new URLResource(source);
			// words-> Divide el contenido del archivo o recurso en palabras
			for(String word : resource.words()){
				story = story + processWord(word) + " ";
			}
		}
		else {
			FileResource resource = new FileResource(source);
			for(String word : resource.words()){
				story = story + processWord(word) + " ";
			}
		}
		return story;
	}
	// readIt ->  Leer contenido de archivos locales o páginas web y almacenarlo en un ArrayList<String>.
	private ArrayList<String> readIt(String source){
		ArrayList<String> list = new ArrayList<String>();
		//startsWith -> verifica si una cadena comiensa con un prefijo.
		if (source.startsWith("http")) {
			//URLResource -> accede y procesa el contenido de un recurso en linea.
			URLResource resource = new URLResource(source);
			for(String line : resource.lines()){
				list.add(line);
			}
		}
		else {
			FileResource resource = new FileResource(source);
			for(String line : resource.lines()){
				list.add(line);
			}
		}
		return list;
	}
	
	public void makeStory(){
		cont.clear();
	    System.out.println("\n");
		String story = fromTemplate("C:\\Users\\nathaniel\\OneDrive\\Documentos\\JAVA\\UNVofCalifornia\\GladLib\\gladlid\\data\\madtemplate3.txt");
		printOut(story, 60);
	}
	
	public static void main(String[] args) {
		GladLib gladLib = new GladLib();
		gladLib.makeStory();
	}


}

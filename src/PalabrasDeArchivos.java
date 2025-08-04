import java.io.File;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.duke.DirectoryResource;
import edu.duke.FileResource;

public class PalabrasDeArchivos {

    private HashMap<String, ArrayList<String>> map;
    private List<File> archivosSeleccionados;

    public PalabrasDeArchivos() {
        this.map = new HashMap<>();
        this.archivosSeleccionados = new ArrayList<>();

    }

    // Limpia y normaliza la palabra (minúsculas, sin signos ni tildes)
    private String limpiarPalabra(String palabra) {
        palabra = palabra.toLowerCase();
        palabra = Normalizer.normalize(palabra, Normalizer.Form.NFD)
                            .replaceAll("[\\p{InCombiningDiacriticalMarks}]", ""); // quita tildes
        palabra = palabra.replaceAll("^[^a-zñ]+|[^a-zñ]+$", ""); // elimina signos al inicio y final
        return palabra;
    }

    //Lee todas las palabras de un archivo, las limpia (minúsculas, sin signos),
    private void addWordsFromFile(File f) {
        FileResource fr = new FileResource(f);
        // 1 Añade todas las palabras del archivo al mapa.

        // lee las palabras del archivo.
        for (String palabras : fr.words()) {
            palabras = limpiarPalabra(palabras);

            // 2 Si una palabra no esta en el mapa crea otro ArrayList con esta palabra y
            // mapea en este ArrayList
            if (!map.containsKey(palabras)) {
                ArrayList<String> nuevaLista = new ArrayList<>();
                nuevaLista.add(f.getName());
                map.put(palabras, nuevaLista);

            } else {
                // listFile es la lista de nombres de archivos donde ya se ha encontrado esa
                // palabra hasta ahora.
                ArrayList<String> listFile = map.get(palabras);
                if (!listFile.contains((f.getName()))) {
                    listFile.add(f.getName());
                }

            }

        }

    }
    //Abre un diálogo para seleccionar archivos.
    public void buildWordFileMap() {
        map.clear();
        DirectoryResource DirResource = new DirectoryResource();
         archivosSeleccionados = new ArrayList<>();

        for (File f : DirResource.selectedFiles()) {
            archivosSeleccionados.add(f);
            addWordsFromFile(f);
        }
    }
   //Devuelve el mayor número de archivos en los que aparece alguna palabra 
    public int maxNumber() {
        int max = 0;
        // el número máximo de archivos en los que aparece cualquier palabra,
        // considerando todas las palabras de un grupo de archivos.
        for (ArrayList<String> archivos : map.values()) {
            if (archivos.size() > max) {
                max = archivos.size();
            }
        }
        return max;
    }

  //Devuelve una lista de palabras que aparecen exactamente en number archivos.
    public ArrayList wordsInNumFiles(int number) {
        ArrayList<String> palabras = new ArrayList<>();

        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {

            if (entry.getValue().size() == number) {

                if (!palabras.contains(entry.getKey())) {
                    palabras.add(entry.getKey());

                }
            }
        }
        return palabras;
    }
    //Imprime los nombres de los archivos donde aparece la palabra dada.
    public void printFilesIn(String word) {

        if (map.containsKey(word)) {
            ArrayList<String> archivos = map.get(word);

            for (String nombreArchivo : archivos) {
                System.out.println("La palabra " + word + " aparece en el archivo " + nombreArchivo);
            }
        } else {
            System.out.println("La palabra no esta en el mapa");
        }
    }

    public void tester() {
        buildWordFileMap();

        // Mostrar cuántos archivos seleccionaste
        System.out.println("Archivos seleccionados: " + archivosSeleccionados.size());

        // Mostrar el máximo real de archivos en los que aparece alguna palabra
        int maxArchivos = maxNumber();
        System.out.println("El máximo número de archivos en los que aparece una palabra es: " + maxArchivos);

        // Buscar palabras que aparecen en exactamente maxArchivos archivos
        ArrayList<String> palabrasMax = wordsInNumFiles(maxArchivos);

        System.out.println("\nLa cantidad de palabras que se repiten en los " + maxArchivos + " archivos es: "
                + palabrasMax.size());
        /* 
        System.out.println("Palabras que aparecen en " + maxArchivos + " archivos:");
        for (String palabra : palabrasMax) {
            System.out.println("\nPalabra: " + palabra);
            printFilesIn(palabra);
        }
        */
        // Si quieres buscar para 7 archivos aunque no sea el máximo:
        int buscados = 4;
        ArrayList<String> palabras7 = wordsInNumFiles(buscados);
        System.out.println("\nPalabras que aparecen en exactamente en los " + buscados + " archivos: " + palabras7.size());

        //La palabra x aparece en  estos archivos.
        printFilesIn("laid");
      
        
    }
    public static void main(String[] args) {
        PalabrasDeArchivos objPalaArch = new PalabrasDeArchivos();
        objPalaArch.tester();
    }
        

}
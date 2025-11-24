package com.googolplex;

import GUI.VentanaPrincipal;
import com.estructuras.StackBusqueda;
import com.estructuras.Cola;
import com.estructuras.Documento;
import com.estructuras.Pila;
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class Programa {

    private Cola documentosRegistrados;
    private Pila documentosMasBuscados;
    private StackBusqueda cacheDeBusquedas;
    private final String pathRelativoDelPrograma;
    private final String pathRelativoDeLosDocumentos;
    private final String pathDeRegistros;

    public String getPathRelativoDelPrograma() {
        return pathRelativoDelPrograma;
    }

    public String getPathRelativoDeLosDocumentos() {
        return pathRelativoDeLosDocumentos;
    }

    public String getPathDeRegistros() {
        return pathDeRegistros;
    }

    public Cola getDocumentosRegistrados() {
        return documentosRegistrados;
    }

    public Pila getDocumentosMasBuscados() {
        return documentosMasBuscados;
    }

    public StackBusqueda getCacheDeBusquedas() {
        return cacheDeBusquedas;
    }

    public Programa() {
        this.documentosRegistrados = new Cola();
        this.pathRelativoDelPrograma = System.getProperty("user.dir");
        this.pathRelativoDeLosDocumentos = "\\src\\main\\java\\docs\\";
        this.pathDeRegistros = "/src/main/java/registros/";
        this.cacheDeBusquedas = new StackBusqueda();
    }

    public File leerArchivoExistente() {
        File archivo = null;
        JFileChooser selectorDeArchivos = new JFileChooser();
        selectorDeArchivos.setPreferredSize(new Dimension(1000, 900));
        try {
            selectorDeArchivos.setCurrentDirectory(new 
                    File("D:\\Universidad\\2023 1Q\\Estructura de datos\\Archivos Demo"));
        } catch (Exception e) {
            System.out.println(e.getStackTrace());
        }
        int resultadoDelDialogo = selectorDeArchivos.showOpenDialog(null);
        if (resultadoDelDialogo == JFileChooser.APPROVE_OPTION) {
            archivo = selectorDeArchivos.getSelectedFile();
        }
        return archivo;
    }

    public void documentoExistente(String nombreDelDocumento) {
        Date fechaAdicion = new Date();
        Googolplex.consecutivoDeDocumentos++;
        Documento nuevo = new Documento(Googolplex.consecutivoDeDocumentos, nombreDelDocumento, fechaAdicion);
        nuevo.toString();
        documentosMasBuscados.apilar(nuevo);
        documentosMasBuscados.ordenarPilaMayorAMenor(documentosMasBuscados);
        documentosRegistrados.encolar(nuevo);
        List<Documento> documentos = new ArrayList<Documento>();
        documentos.add(nuevo);
        addDocumentosARegistroPersistente(documentos);
        editarConsecutivoPersistente();
    }

    public void addDocumentosARegistroPersistente(List<Documento> documentos) {
        File archivo = new File(pathRelativoDelPrograma + pathDeRegistros + "ArchivosRegistrados.txt");
        FileWriter writer = null;
        try {
            writer = new FileWriter(archivo, true);
            for (Documento documento : documentos) {
                if (archivo.length() == 0) {
                    writer.write(documento.toString());
                } else {
                    writer.write(System.lineSeparator());
                    writer.write(documento.toString());
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido.", "Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        }
    }

    public void editarConsecutivoPersistente() {
        File archivo = new File(pathRelativoDelPrograma + pathDeRegistros + "ConsecutivoDeArchivos.txt");
        FileWriter writer = null;
        try {
            writer = new FileWriter(archivo);
            writer.write(Integer.toString(Googolplex.consecutivoDeDocumentos));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido.", "Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        }
    }

    public List<String[]> popularTabla() {
        return documentosRegistrados.imprimirCola();
    }

    public List<String[]> popularTablaOrdenAlfabetico() {
        File origen = new File(pathRelativoDelPrograma + pathDeRegistros + "ArchivosRegistrados.txt");
        File archivoOrdenado = new File(pathRelativoDelPrograma + pathDeRegistros + "ArchivosOrdenadosAlfabeticamente.txt");
        List<String[]> resultado = new ArrayList<>();

        if (!origen.exists()) {
            return resultado;
        }

        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            reader = new BufferedReader(new FileReader(origen));
            writer = new BufferedWriter(new FileWriter(archivoOrdenado));
            String linea;
            while ((linea = reader.readLine()) != null) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido al copiar registros.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return resultado;
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        aplicarMezclaDirectaAlfabetica(archivoOrdenado);

        try (BufferedReader lectorOrdenado = new BufferedReader(new FileReader(archivoOrdenado))) {
            String linea;
            while ((linea = lectorOrdenado.readLine()) != null) {
                String[] campos = linea.split(",");
                if (campos.length >= 4) {
                    String[] fila = new String[3];
                    fila[0] = campos[0];
                    fila[1] = campos[1];
                    fila[2] = campos[2] + "     " + campos[3];
                    resultado.add(fila);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: Ocurrio un error desconocido al leer registros ordenados.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return resultado;
    }

    private void aplicarMezclaDirectaAlfabetica(File archivo) {
        int totalRegistros = contarRegistros(archivo);
        if (totalRegistros <= 1) {
            return;
        }

        File f1 = new File(pathRelativoDelPrograma + pathDeRegistros + "AuxMezcla1.txt");
        File f2 = new File(pathRelativoDelPrograma + pathDeRegistros + "AuxMezcla2.txt");

        int longitudSubcadena = 1;
        while (longitudSubcadena < totalRegistros) {
            distribuir(archivo, f1, f2, longitudSubcadena);
            mezclar(archivo, f1, f2, longitudSubcadena);
            longitudSubcadena *= 2;
        }
    }

    private int contarRegistros(File archivo) {
        int contador = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    contador++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return contador;
    }

    private void distribuir(File origen, File f1, File f2, int longitudSubcadena) {
        try (BufferedReader reader = new BufferedReader(new FileReader(origen));
             BufferedWriter writerF1 = new BufferedWriter(new FileWriter(f1));
             BufferedWriter writerF2 = new BufferedWriter(new FileWriter(f2))) {

            String linea;
            boolean haciaF1 = true;
            int contador = 0;

            while ((linea = reader.readLine()) != null) {
                if (haciaF1) {
                    writerF1.write(linea);
                    writerF1.newLine();
                } else {
                    writerF2.write(linea);
                    writerF2.newLine();
                }
                contador++;
                if (contador == longitudSubcadena) {
                    haciaF1 = !haciaF1;
                    contador = 0;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void mezclar(File destino, File f1, File f2, int longitudSubcadena) {
        try (BufferedReader readerF1 = new BufferedReader(new FileReader(f1));
             BufferedReader readerF2 = new BufferedReader(new FileReader(f2));
             BufferedWriter writerDestino = new BufferedWriter(new FileWriter(destino))) {

            String linea1 = readerF1.readLine();
            String linea2 = readerF2.readLine();

            boolean finF1 = (linea1 == null);
            boolean finF2 = (linea2 == null);

            while (!finF1 || !finF2) {
                int contador1 = 0;
                int contador2 = 0;

                while ((contador1 < longitudSubcadena && !finF1) || (contador2 < longitudSubcadena && !finF2)) {
                    if (finF1 || contador1 >= longitudSubcadena) {
                        writerDestino.write(linea2);
                        writerDestino.newLine();
                        linea2 = readerF2.readLine();
                        if (linea2 == null) {
                            finF2 = true;
                        }
                        contador2++;
                    } else if (finF2 || contador2 >= longitudSubcadena) {
                        writerDestino.write(linea1);
                        writerDestino.newLine();
                        linea1 = readerF1.readLine();
                        if (linea1 == null) {
                            finF1 = true;
                        }
                        contador1++;
                    } else {
                        if (compararPorNombre(linea1, linea2) <= 0) {
                            writerDestino.write(linea1);
                            writerDestino.newLine();
                            linea1 = readerF1.readLine();
                            if (linea1 == null) {
                                finF1 = true;
                            }
                            contador1++;
                        } else {
                            writerDestino.write(linea2);
                            writerDestino.newLine();
                            linea2 = readerF2.readLine();
                            if (linea2 == null) {
                                finF2 = true;
                            }
                            contador2++;
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private int compararPorNombre(String linea1, String linea2) {
        String nombre1 = "";
        String nombre2 = "";
        if (linea1 != null) {
            String[] partes1 = linea1.split(",");
            if (partes1.length > 1) {
                nombre1 = partes1[1];
            }
        }
        if (linea2 != null) {
            String[] partes2 = linea2.split(",");
            if (partes2.length > 1) {
                nombre2 = partes2[1];
            }
        }
        return nombre1.compareToIgnoreCase(nombre2);
    }

    public void editarLineaDeDocumentoEditado(Documento aEditar) {
        List<String> documentos = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(getPathRelativoDelPrograma() + getPathDeRegistros() + "ArchivosRegistrados.txt"))) {
            String documento;
            while ((documento = reader.readLine()) != null) {
                documentos.add(documento);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        int numeroDeDocumento = aEditar.getNumeroDeDocumento();
        try {
            for (String documento : documentos) {
                if (documento.startsWith(numeroDeDocumento + ",")) {
                    String[] propiedadesDelDocumento = documento.split(",");
                    propiedadesDelDocumento[4] = Integer.toString(aEditar.getNumeroDeBusquedas());
                    String modifiedLine = String.join(",", propiedadesDelDocumento);
                    documentos.set(numeroDeDocumento - 1, modifiedLine);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("El registro de archivos tiene un consecutivo corrupto, con una linea faltante.");
        }
        try (FileWriter writer = new FileWriter(getPathRelativoDelPrograma() + getPathDeRegistros() + "ArchivosRegistrados.txt")) {
            for (String line : documentos) {
                writer.write(line + System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        inicializadorDeRecursos("ArchivosRegistrados.txt");
        inicializadorDeRecursos("ConsecutivoDeArchivos.txt");
        inicializadorDeVariables();
        VentanaPrincipal createDOC = new VentanaPrincipal();
        createDOC.interfazG();
    }

    private void crearFolder(File folder) {
        if (!folder.exists()) {
            folder.mkdir();
            System.out.println(
                    "El folder \"" + folder.getName() + "\" fue creado");
        }
    }

    public void inicializadorDeRecursos(String nombreDeRegistro) {

        File folderRegistro = new File(pathRelativoDelPrograma + pathDeRegistros);
        File folderArchivos = new File(pathRelativoDelPrograma + pathRelativoDeLosDocumentos);
        crearFolder(folderRegistro);
        crearFolder(folderArchivos);

        File registro = new File(pathRelativoDelPrograma + pathDeRegistros + nombreDeRegistro);
        if (!registro.exists()) {
            try {
                registro.createNewFile();
                System.out.println("Log creado: " + registro.getName());
            } catch (IOException e) {
                System.out.println("Ocurrio un error.");
                e.printStackTrace();
            }
        } else {
            System.out.println("El log " + nombreDeRegistro + " ya existe.");
        }
    }

    public void inicializadorDeVariables() {
        File consecutivoDeArchivos = new File(pathRelativoDelPrograma + pathDeRegistros + "ConsecutivoDeArchivos.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(consecutivoDeArchivos))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                Googolplex.consecutivoDeDocumentos = Integer.parseInt(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        File archivosRegistrados = new File(pathRelativoDelPrograma + pathDeRegistros + "ArchivosRegistrados.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(archivosRegistrados))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] documentos = linea.split(",");
                if (documentos.length >= 5) {
                    Date fecha = formatoFecha.parse(documentos[2] + " " + documentos[3]);
                    documentosRegistrados.encolar(new Documento(
                            Integer.parseInt(documentos[0]),
                            documentos[1],
                            fecha,
                            Integer.parseInt(documentos[4])
                    ));
                } else {
                    System.err.println("Linea ignorada por formato incorrecto: " + linea);
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException f) {
            f.printStackTrace();
        }

        documentosMasBuscados = documentosRegistrados.toPila();
        documentosMasBuscados.ordenarPilaMayorAMenor(documentosMasBuscados);
    }
}

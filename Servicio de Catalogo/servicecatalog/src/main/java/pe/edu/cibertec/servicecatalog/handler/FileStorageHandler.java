package pe.edu.cibertec.servicecatalog.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class FileStorageHandler {
    private static final String UPLOAD_DIR_CAT = "C:/imagenes/categorias/";
    private static final String UPLOAD_DIR_MAR = "C:/imagenes/marcas/";
    private String uploadDir;

    public String guardarImagen(MultipartFile archivo, String entidad) throws IOException {

        if(entidad.equalsIgnoreCase("Categoria")){
            uploadDir = UPLOAD_DIR_CAT;
        } else if (entidad.equalsIgnoreCase("Marca")){
            uploadDir = UPLOAD_DIR_MAR;
        }

        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        File carpeta = new File(uploadDir);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        String nombreOriginal = archivo.getOriginalFilename().trim();
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.')).toLowerCase();

        // Validar tipo de archivo (solo imágenes)
        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IOException("Tipo de archivo no permitido: " + extension);
        }

        Path rutaArchivo = Paths.get(uploadDir, nombreOriginal);
        int contador = 1;

        while (Files.exists(rutaArchivo)) {
            String nombreSinExt = nombreOriginal.substring(0, nombreOriginal.lastIndexOf('.'));
            nombreOriginal = nombreSinExt + "_" + contador + extension;
            rutaArchivo = Paths.get(uploadDir, nombreOriginal);
            contador++;
        }

        archivo.transferTo(rutaArchivo);
        return nombreOriginal;
    }

    public void eliminarImagen(String nombreArchivo, String entidad) {

        if(entidad.equalsIgnoreCase("Categoria")){
            uploadDir = UPLOAD_DIR_CAT;
        } else if (entidad.equalsIgnoreCase("Marca")){
            uploadDir = UPLOAD_DIR_MAR;
        }

        if (nombreArchivo == null || nombreArchivo.isEmpty()) return;
        Path ruta = Paths.get(uploadDir, nombreArchivo);
        try {
            Files.deleteIfExists(ruta);
        } catch (IOException e) {
            System.err.println("No se pudo eliminar la imagen: " + e.getMessage());
        }
    }
}

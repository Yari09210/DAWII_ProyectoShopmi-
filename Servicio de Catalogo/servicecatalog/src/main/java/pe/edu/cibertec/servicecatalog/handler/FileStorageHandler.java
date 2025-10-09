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

    public String guardarImagen(MultipartFile archivo, String entidad) throws IOException {

        String rutaImagen = evaluarEntidadImagen(entidad);

        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        File carpeta = new File(rutaImagen);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        String nombreOriginal = archivo.getOriginalFilename().trim();
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.')).toLowerCase();

        // Validar tipo de archivo (solo imágenes)
        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IOException("Tipo de archivo no permitido: " + extension);
        }

        Path rutaArchivo = Paths.get(rutaImagen, nombreOriginal);
        int contador = 1;

        while (Files.exists(rutaArchivo)) {
            String nombreSinExt = nombreOriginal.substring(0, nombreOriginal.lastIndexOf('.'));
            nombreOriginal = nombreSinExt + "_" + contador + extension;
            rutaArchivo = Paths.get(rutaImagen, nombreOriginal);
            contador++;
        }

        archivo.transferTo(rutaArchivo);
        return nombreOriginal;
    }

    public void eliminarImagen(String nombreArchivo, String entidad) {
        String rutaImagen = evaluarEntidadImagen(entidad);

        if (nombreArchivo == null || nombreArchivo.isEmpty()) return;
        Path ruta = Paths.get(rutaImagen, nombreArchivo);
        try {
            Files.deleteIfExists(ruta);
        } catch (IOException e) {
            System.err.println("No se pudo eliminar la imagen: " + e.getMessage());
        }
    }

    private String evaluarEntidadImagen(String entidad){
        if (entidad.equalsIgnoreCase("categoria")) {
            return UPLOAD_DIR_CAT;
        }
        return UPLOAD_DIR_MAR;
    }
}

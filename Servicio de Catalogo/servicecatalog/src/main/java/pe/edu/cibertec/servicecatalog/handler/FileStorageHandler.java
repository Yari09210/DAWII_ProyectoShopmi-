package pe.edu.cibertec.servicecatalog.handler;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class FileStorageHandler {

    @Value("${file.upload-dir.categorias}")
    private String uploadDirCat;

    @Value("${file.upload-dir.marcas}")
    private String uploadDirMar;

    public String guardarImagen(MultipartFile archivo, String entidad) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        String rutaImagen = evaluarEntidadImagen(entidad);

        // Crear carpeta si no existe
        Path directorio = Paths.get(rutaImagen);
        if (!Files.exists(directorio)) {
            Files.createDirectories(directorio);
        }

        String nombreOriginal = archivo.getOriginalFilename().trim();
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.')).toLowerCase();

        // Validar tipo de archivo (solo imágenes permitidas)
        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IOException("Tipo de archivo no permitido: " + extension);
        }

        Path rutaArchivo = directorio.resolve(nombreOriginal);
        int contador = 1;

        // Evita sobrescribir archivos con el mismo nombre
        while (Files.exists(rutaArchivo)) {
            String nombreSinExt = nombreOriginal.substring(0, nombreOriginal.lastIndexOf('.'));
            nombreOriginal = nombreSinExt + "_" + contador + extension;
            rutaArchivo = directorio.resolve(nombreOriginal);
            contador++;
        }

        archivo.transferTo(rutaArchivo);
        return nombreOriginal;
    }

    public void eliminarImagen(String nombreArchivo, String entidad) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) return;

        String rutaImagen = evaluarEntidadImagen(entidad);
        Path ruta = Paths.get(rutaImagen, nombreArchivo);

        try {
            Files.deleteIfExists(ruta);
        } catch (IOException e) {
            System.err.println("No se pudo eliminar la imagen: " + e.getMessage());
        }
    }

    private String evaluarEntidadImagen(String entidad) {
        if ("categoria".equalsIgnoreCase(entidad)) {
            return uploadDirCat;
        }
        return uploadDirMar;
    }
}
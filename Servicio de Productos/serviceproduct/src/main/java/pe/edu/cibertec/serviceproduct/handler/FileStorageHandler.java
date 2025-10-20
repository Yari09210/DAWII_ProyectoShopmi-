package pe.edu.cibertec.serviceproduct.handler;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class FileStorageHandler {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String guardarImagen(MultipartFile archivo) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        Path directorio = Paths.get(uploadDir);
        if (!Files.exists(directorio)) {
            Files.createDirectories(directorio);
        }

        String nombreOriginal = archivo.getOriginalFilename().trim();
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.')).toLowerCase();

        // Validar tipo de archivo (solo imágenes)
        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IOException("Tipo de archivo no permitido: " + extension);
        }

        Path rutaArchivo = directorio.resolve(nombreOriginal);
        int contador = 1;

        while (Files.exists(rutaArchivo)) {
            String nombreSinExt = nombreOriginal.substring(0, nombreOriginal.lastIndexOf('.'));
            nombreOriginal = nombreSinExt + "_" + contador + extension;
            rutaArchivo = directorio.resolve(nombreOriginal);
            contador++;
        }

        archivo.transferTo(rutaArchivo);
        return nombreOriginal;
    }

    public void eliminarImagen(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) return;

        try {
            Path ruta = Paths.get(uploadDir).resolve(nombreArchivo);
            Files.deleteIfExists(ruta);
        } catch (IOException e) {
            System.err.println("No se pudo eliminar la imagen: " + e.getMessage());
        }
    }
}

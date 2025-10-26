package pe.edu.cibertec.serviceproduct.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FileStorageHandler {

    private final S3Client s3Client;

    @Value("${aws.s3.bucket}")
    private String bucketName;

    public String guardarImagen(MultipartFile archivo) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        String nombreOriginal = archivo.getOriginalFilename().trim();
        String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf('.')).toLowerCase();

        // Validar tipo de archivo (solo imágenes)
        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IOException("Tipo de archivo no permitido: " + extension);
        }

        // Generar nombre único para evitar colisiones
        String nombreFinal = UUID.randomUUID() + extension;

        try {
            PutObjectRequest putRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(nombreFinal)
                    .contentType(archivo.getContentType())
                    .acl(ObjectCannedACL.PUBLIC_READ) // opcional si quieres que sea pública
                    .build();

            s3Client.putObject(putRequest, RequestBody.fromInputStream(archivo.getInputStream(), archivo.getSize()));

            return nombreFinal;

        } catch (S3Exception e) {
            throw new IOException("Error al subir archivo a S3: " + e.awsErrorDetails().errorMessage(), e);
        }
    }

    /**
     * Elimina una imagen del bucket S3.
     */
    public void eliminarImagen(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) return;

        try {
            DeleteObjectRequest deleteRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(nombreArchivo)
                    .build();

            s3Client.deleteObject(deleteRequest);

        } catch (NoSuchKeyException e) {
            System.err.println("No se encontró la imagen en S3: " + nombreArchivo);
        } catch (S3Exception e) {
            System.err.println("Error al eliminar de S3: " + e.awsErrorDetails().errorMessage());
        }
    }
}

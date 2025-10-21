package pe.edu.cibertec.servicecatalog.service;

import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.repository.MarcaRepository;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MarcaService {

    private final MarcaRepository repo;

    public MarcaService(MarcaRepository repo) {
        this.repo = repo;
    }

    public List<Marca> listar() {
        return repo.findAll();
    }

    public Marca buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Marca no encontrada: " + id));
    }
}

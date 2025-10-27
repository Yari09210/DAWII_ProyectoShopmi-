package pe.edu.cibertec.servicecatalog.service;

import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicecatalog.entity.Categoria;
import pe.edu.cibertec.servicecatalog.repository.CategoriaRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    public List<Categoria> listar() {
        return repo.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Categoria no encontrada: " + id));
    }
}

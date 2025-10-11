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

    public Categoria crear(Categoria c) {
        return repo.save(c);
    }

    public Categoria actualizar(Long id, Categoria request) {
        Categoria existente = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Categoria no encontrada: " + id));
        existente.setNombre(request.getNombre());
        existente.setImg(request.getImg());
        existente.setEstado(request.isEstado());
        return repo.save(existente);
    }

    public Categoria buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Categoria no encontrada: " + id));
    }

    public boolean eliminar(Long id) {
        Optional<Categoria> exist = repo.findById(id);
        if (exist.isEmpty()) return false;
        exist.get().setEstado(false);
        repo.save(exist.get());
        return true;
    }

    public boolean cambiarEstado(Long id) {
        return repo.findById(id).map(c -> {
            c.setEstado(!c.isEstado());
            repo.save(c);
            return true;
        }).orElse(false);
    }
}

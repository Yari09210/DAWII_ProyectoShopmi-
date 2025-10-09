package pe.edu.cibertec.servicecatalog.service;

import org.springframework.stereotype.Service;
import pe.edu.cibertec.servicecatalog.entity.Marca;
import pe.edu.cibertec.servicecatalog.repository.MarcaRepository;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class MarcaService {

    private final MarcaRepository repo;

    public MarcaService(MarcaRepository repo) {
        this.repo = repo;
    }

    public List<Marca> listar() {
        return repo.findAll();
    }

    public Marca crear(Marca m) {
        return repo.save(m);
    }

    public Marca actualizar(Long id, Marca request) {
        Marca existente = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Marca no encontrada: " + id));
        existente.setNombre(request.getNombre());
        existente.setImg(request.getImg());
        existente.setEstado(request.isEstado());
        return repo.save(existente);
    }

    public Marca buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Marca no encontrada: " + id));
    }

    public boolean eliminar(Long id) {
        Optional<Marca> exist = repo.findById(id);
        if(exist.isEmpty()){
            return false;
        }
        exist.get().setEstado(false);
        repo.save(exist.get());
        return true;
    }
}

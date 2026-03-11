package Service;




import com.example.demo.exceptions.ResourceNotFoundException;

import entities.Restaurante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.RestauranteRepository;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository repository;

    public List<Restaurante> listar() {
        return repository.findAll();
    }

    public Restaurante buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado"));
    }

    public Restaurante salvar(Restaurante restaurante) {
        return repository.save(restaurante);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
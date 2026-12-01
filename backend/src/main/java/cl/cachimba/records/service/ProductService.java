package cl.cachimba.records.service;
import cl.cachimba.records.dto.ProductRequest;
import cl.cachimba.records.dto.ProductResponse;
import cl.cachimba.records.model.Product;
import cl.cachimba.records.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse)
            .sorted(Comparator.comparing(ProductResponse::title, String.CASE_INSENSITIVE_ORDER)).toList();
    }
    public ProductResponse findById(String id) { return toResponse(findRequired(id)); }

    public ProductResponse create(ProductRequest request) {
        if (repository.existsById(request.id())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El ID ya existe");
        }
        Product product = new Product(request.id());
        fill(product, request);
        return toResponse(repository.save(product));
    }

    public ProductResponse update(String id, ProductRequest request) {
        if (!id.equals(request.id())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El ID no se puede modificar");
        }
        Product product = findRequired(id);
        fill(product, request);
        return toResponse(repository.save(product));
    }

    public void delete(String id) {
        Product product = findRequired(id);
        repository.delete(product);
    }

    private Product findRequired(String id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinilo no encontrado"));
    }
    private void fill(Product p, ProductRequest r) {
        p.setTitle(r.title().trim());
        p.setArtist(r.artist().trim());
        p.setGenre(r.genre().trim());
        p.setPrice(r.price());
        p.setImage(r.image());
        p.setImages(r.images() == null ? new String[0] : r.images().toArray(String[]::new));
        p.setDescription(r.description() == null ? "" : r.description());
        p.setTracks(r.tracks() == null ? new String[0] : r.tracks().toArray(String[]::new));
        p.setFeatured(Boolean.TRUE.equals(r.featured()));
        p.setIsNew(Boolean.TRUE.equals(r.isNew()));
        p.setIsOffer(Boolean.TRUE.equals(r.isOffer()));
    }
    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getTitle(), p.getArtist(), p.getGenre(),
            p.getPrice(), p.getImage(), Arrays.asList(p.getImages()),
            p.getDescription(), Arrays.asList(p.getTracks()),
            p.getFeatured(), p.getIsNew(), p.getIsOffer());
    }
}

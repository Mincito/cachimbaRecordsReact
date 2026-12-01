package cl.cachimba.records.controller;
import cl.cachimba.records.dto.ProductRequest;
import cl.cachimba.records.dto.ProductResponse;
import cl.cachimba.records.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }

    @Operation(summary="Catálogo público de vinilos")
    @GetMapping public List<ProductResponse> list() { return service.findAll(); }

    @Operation(summary="Detalle público de un vinilo")
    @GetMapping("/{id}") public ProductResponse one(@PathVariable String id) { return service.findById(id); }

    @SecurityRequirement(name="BearerJWT")
    @Operation(summary="Crear vinilo (ADMIN)")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping public ProductResponse create(@Valid @RequestBody ProductRequest product) { return service.create(product); }

    @SecurityRequirement(name="BearerJWT")
    @Operation(summary="Actualizar vinilo (ADMIN)")
    @PutMapping("/{id}") public ProductResponse update(@PathVariable String id, @Valid @RequestBody ProductRequest product) {
        return service.update(id, product);
    }

    @SecurityRequirement(name="BearerJWT")
    @Operation(summary="Eliminar vinilo (ADMIN)")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}") public void delete(@PathVariable String id) { service.delete(id); }
}

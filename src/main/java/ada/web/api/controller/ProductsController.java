package ada.web.api.controller;

import ada.web.api.domain.dtos.request.ProductRequestDto;
import ada.web.api.application.services.ProductService;
import jakarta.websocket.server.PathParam;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URISyntaxException;

@RestController
@RequestMapping("/products")
public class ProductsController{
    private final ProductService service;

    public ProductsController(ProductService service) {
        this.service = service;
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> get(@PathVariable long id){
        return service.get(id).build();
    }

    @GetMapping("/page")
    public ResponseEntity<?> get(Pageable query){
        return service.getPaged(query).build();
    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody ProductRequestDto body) throws URISyntaxException {
        return service.add(body).build() ;

    }

    @PutMapping
    public ResponseEntity<?> put(@PathParam("id") long id, @RequestBody ProductRequestDto body){
        return service.update(id, body).build();
    }

    @PutMapping(path = "/external/sync")
    public ResponseEntity<?> put(){
        return service.implementExternalData().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        return service.remove(id).build();
    }
}

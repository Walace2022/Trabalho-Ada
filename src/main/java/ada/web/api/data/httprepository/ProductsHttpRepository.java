package ada.web.api.data.httprepository;

import ada.web.api.domain.dtos.request.ProductRequestDto;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ProductsHttpRepository {
    private final WebClient webClient;

    public ProductsHttpRepository(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<ProductRequestDto> getProducts(){
        return webClient.get()
                .uri("/products")
                .retrieve()
                .bodyToFlux(ProductRequestDto.class)
                .collectList()
                .block();
    }
}




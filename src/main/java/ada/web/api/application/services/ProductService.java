package ada.web.api.application.services;

import ada.web.api.domain.entities.Product;
import ada.web.api.domain.dtos.request.ProductRequestDto;
import ada.web.api.domain.dtos.response.ProductResponseDto;
import ada.web.api.domain.errors.BadRequestError;
import ada.web.api.domain.errors.EntityNotFoundError;
import ada.web.api.data.httprepository.ProductsHttpRepository;
import ada.web.api.data.repository.ProductRepository;
import ada.web.api.wrappers.enums.Context;
import ada.web.api.wrappers.result.Result;
import ada.web.api.wrappers.success.CreatedSuccess;
import ada.web.api.wrappers.success.NoContentSuccess;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class ProductService {
    private final ProductRepository repository;
    private final ProductsHttpRepository productsHttpRepository;

    public ProductService(ProductRepository repository, ProductsHttpRepository productsHttpRepository) {
        this.repository = repository;
        this.productsHttpRepository = productsHttpRepository;
    }

    public Result<ProductResponseDto> get(long id){
        var product = repository.findById(id).orElse(null);

        if(product == null)
            return Result.fail(new EntityNotFoundError(id, Context.APPLICATION));

        return Result.ok(new ProductResponseDto(product.getId(), product.getName(), product.getPrice()));
    }

    @CacheEvict(cacheNames = "products", allEntries = true)
    public Result<ProductResponseDto> add(ProductRequestDto requestDto){
        var product = new Product(requestDto.name(), requestDto.price());

        var result = repository.save(product);

        return new CreatedSuccess<>(new ProductResponseDto(result.getId(), result.getName(), result.getPrice())) ;
    }

    @CacheEvict(cacheNames = "products", allEntries = true)
    public Result<ProductResponseDto> update(long id, ProductRequestDto requestDto){
        var product = repository.findById(id).orElse(null);

        if(product == null)
            return Result.fail(new EntityNotFoundError(id, Context.APPLICATION));

        var resultUpdate = product.update(requestDto.name(), requestDto.price());

        if(!resultUpdate.getSuccess())
            return Result.fail(resultUpdate.getErrors());

        product = repository.save(product);

        return Result.ok(new ProductResponseDto(product.getId(), product.getName(), product.getPrice()));
    }

    @CacheEvict(cacheNames = "products", allEntries = true)
    public Result<?> remove(long id){
        var optProduct = repository.findById(id);

        if(optProduct.isEmpty())
            return Result.fail(new EntityNotFoundError(id, Context.APPLICATION));

        repository.delete(optProduct.get());

        return new NoContentSuccess<>();
    }

    @Cacheable(cacheNames = "products", keyGenerator = "keyGen")
    public Result<?> getPaged(Pageable query) {
        var page = repository.findAll(query);
        return Result.ok(page);
    }

    @CacheEvict(cacheNames = "products", allEntries = true)
    public Result<?> implementExternalData(){
        var productDtos = productsHttpRepository.getProducts();

        if(productDtos.isEmpty()) return Result.fail(new BadRequestError("produtos não encontrados", Context.APPLICATION));

        var products = productDtos.stream().map(x -> new Product(x.name(), x.price())).toList();

        repository.saveAll(products);

        return Result.ok(null);
    }

    @Bean
    public KeyGenerator keyGen() {
        return (target, method, params) -> method.getName() + "::" + Arrays.hashCode(params);
    }

}

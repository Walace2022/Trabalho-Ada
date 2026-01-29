package ada.web.api.domain.entities;


import ada.web.api.domain.errors.InvalidArgError;
import ada.web.api.wrappers.enums.Context;
import ada.web.api.wrappers.result.Result;
import jakarta.persistence.*;
import lombok.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "ada.product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    public Product( String name, Double price) {
        this.name = name;
        this.price = price;
    }

    public Result<Product> update(String name, Double price) {
        return Result.merge(
            setName(name),
            setPrice(price)
        );
    }

    public Result<Product> setName(String name) {
        if(name.length() < 3)
            return Result.fail(new InvalidArgError(Context.DOMAIN));

        this.name = name;

        return Result.ok(this);
    }

    public Result<Product> setPrice(Double price) {
        if(price <= 0)
            return Result.fail(new InvalidArgError(Context.DOMAIN));

        this.price = price;

        return Result.ok(this);
    }
}

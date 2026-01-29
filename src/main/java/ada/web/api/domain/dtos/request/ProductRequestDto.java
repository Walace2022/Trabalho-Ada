package ada.web.api.domain.dtos.request;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public record ProductRequestDto(
        @Size(min = 3, max = 256) @NotNull String name,
        @DecimalMin("0.0") @NotNull Double price)
{ }



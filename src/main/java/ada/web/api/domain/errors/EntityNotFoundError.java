package ada.web.api.domain.errors;

import ada.web.api.wrappers.enums.Context;
import ada.web.api.wrappers.error.Error;

public class EntityNotFoundError extends Error {
    public EntityNotFoundError(long id, Context context) {
        super("entidade não encontrada para o id " + id, context);
    }
}

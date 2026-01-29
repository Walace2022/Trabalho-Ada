package ada.web.api.domain.errors;

import ada.web.api.wrappers.enums.Context;
import ada.web.api.wrappers.error.Error;

public class InvalidArgError extends Error {
    public InvalidArgError(Context context) {
        super("argumento invalido", context);
    }
}

package ada.web.api.domain.errors;

import ada.web.api.wrappers.enums.Context;
import ada.web.api.wrappers.error.Error;

public class BadRequestError extends Error {
    public BadRequestError(String message, Context context) {
        super(message, context);
    }
}

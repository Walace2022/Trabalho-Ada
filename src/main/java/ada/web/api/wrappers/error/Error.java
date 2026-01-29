package ada.web.api.wrappers.error;

import ada.web.api.wrappers.enums.Context;

public abstract class Error{
    public final String message;
    public final Context context;

    public Error(String message, Context context) {
        this.message = message;
        this.context = context;
    }
}

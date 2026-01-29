package ada.web.api.wrappers.success;

import ada.web.api.wrappers.enums.ResultCode;
import ada.web.api.wrappers.result.Result;

public class NoContentSuccess<T> extends Result<T> {
    public NoContentSuccess() {
        super(null, ResultCode.NO_CONTENT);
    }
}

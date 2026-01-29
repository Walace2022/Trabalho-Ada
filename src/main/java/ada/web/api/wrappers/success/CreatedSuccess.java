package ada.web.api.wrappers.success;

import ada.web.api.wrappers.enums.ResultCode;
import ada.web.api.wrappers.result.Result;

public class CreatedSuccess<T> extends Result<T> {
    public CreatedSuccess(T data) {
        super(data, ResultCode.CREATED);
    }
}


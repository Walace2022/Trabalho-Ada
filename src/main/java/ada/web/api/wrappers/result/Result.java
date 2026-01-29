package ada.web.api.wrappers.result;

import ada.web.api.wrappers.enums.ResultCode;
import ada.web.api.wrappers.error.Error;
import lombok.Getter;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public abstract class Result<T>{
    @Getter
    private Boolean success = null;
    @Getter
    private List<Error> errors = null;
    @Getter
    private final T data;
    private final ResultCode code;

    protected Result(Error error){
        this.success = false;
        this.errors = List.of(error);
        this.data = null;
        this.code = ResultCode.BAD_REQUEST;
    }

    protected Result(List<Error> errors){
        this.success = false;
        this.errors = errors;
        this.data = null;
        this.code = ResultCode.BAD_REQUEST;
    }

    protected Result(T data, ResultCode code){
        this.success = true;
        this.errors = null;
        this.data = data;
        this.code = code;
    }


    public static <T> Result<T> ok(T data){
        return new Result<>(data, ResultCode.OK) {
        };
    }

    public static <T> Result<T> fail(Error error){
        return new Result<>(error) {
        };
    }

    public static <T> Result<T> fail(List<Error> errors){
        return new Result<>(errors) {
        };
    }

    @SafeVarargs
    public static <T> Result<T> merge(Result<T>... results){
        if(Arrays.stream(results).anyMatch(x -> x.success)){
            var errors = Arrays.stream(results).flatMap(x -> x.errors.stream()).collect(Collectors.toList());
            return Result.fail(errors);
        }

        return results[0];
    }

    public ResponseEntity<Result<T>> build(){
        return new ResponseEntity<>(this, HttpStatusCode.valueOf(code.code));
    }

}


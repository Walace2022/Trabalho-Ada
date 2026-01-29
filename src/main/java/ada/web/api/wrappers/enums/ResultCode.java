package ada.web.api.wrappers.enums;

public enum ResultCode {
    OK(200, "OK"),
    CREATED(201, "Created"),
    NO_CONTENT(204, "No Content"),
    BAD_REQUEST(400, "Bad Request"),
    UNAUTHORIZED(401, "Unauthorized"),
    METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
    INTERNAL_SERVER_ERROR(500, "Internal Server Error");

    public final int code;
    public final String description;

    ResultCode(int code, String description) {
        this.code = code;
        this.description = description;
    }
}

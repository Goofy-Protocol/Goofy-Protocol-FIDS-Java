package com.masl.goofy_protocol_fids.exception.base;

import com.masl.goofy_protocol_fids.exception.base.swagger.FidsHttpErrorCode;

import java.util.Map;

public class BaseClassFidsException extends Exception {
    public final int httpCode;
    public final int errorCode;
    public final String message;
    public final Map<String, Object> errorDetails;

    public BaseClassFidsException(int httpCode, int errorCode, String message, Map<String, Object> errorDetails) {
        super(message);
        this.httpCode = httpCode;
        this.errorCode = errorCode;
        this.message = message;
        this.errorDetails = errorDetails;
    }

    public BaseClassFidsException(int httpCode, int errorCode, String message) {
        this(httpCode, errorCode, message, Map.of());
    }

    public BaseClassFidsException(String message, Map<String, Object> errorDetails) {
        super(message);
        this.httpCode = httpStatusFor(getClass());
        this.errorCode = errorCodeFor(getClass());
        this.message = message;
        this.errorDetails = errorDetails;
    }

    public BaseClassFidsException(String message) {
        this(message, Map.of());
    }


    // ---- Magic Helper Methods for Annotation ----

    public static int httpStatusFor(Class<?> _class) {
        // Check Base Class
        FidsHttpErrorCode ann = _class.getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        if (ann.httpStatus() != 0)
            return ann.httpStatus();

        // Check Super Class
        ann = _class.getSuperclass().getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        if (ann.httpStatus() != 0)
            return ann.httpStatus();

        throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
    }

    public static int errorCodeFor(Class<?> _class) {
        // Check Base Class
        FidsHttpErrorCode ann = _class.getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        if (ann.errorCode() != 0)
            return ann.errorCode();

        // Check Super Class
        ann = _class.getSuperclass().getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        if (ann.errorCode() != 0)
            return ann.errorCode();

        throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
    }

    public static String[] detailFieldsFor(Class<?> _class) {
        // Check Base Class
        FidsHttpErrorCode ann = _class.getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        return ann.detailFields();
    }

    public static String descriptionFor(Class<?> _class) {
        // Check Base Class
        FidsHttpErrorCode ann = _class.getAnnotation(FidsHttpErrorCode.class);
        if (ann == null)
            throw new IllegalArgumentException("Class " + _class.getName() + " is not annotated with @FidsHttpErrorCode");
        return ann.description();
    }
}


package com.max.bank.dto.apiresponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SuppressWarnings("ALL")
public final class APIResponse {

    private static final String MSG_SUCCESS = "Success";
    private static final String MSG_CREATED = "Created";
    private static final String MSG_NOT_FOUND = "Not Found";
    private static final String MSG_BAD_REQUEST = "Bad Request";
    private static final String MSG_CONFLICT = "Conflict";
    private static final String MSG_INTERNAL_SERVER_ERROR = "Internal Server Error";
    private static final String MSG_UNAUTHORIZED = "Unauthorized Access";
    private static final String MSG_FORBIDDEN = "Forbidden";
    private static final String MSG_METHOD_NOT_ALLOWED = "Method Not Allowed";
    private static final String MSG_CONTENT_NOT_SUPPORTED = "Content Not Supported";


    // OK
    // OK - For default message
    public static <T> ResponseEntity<APIContent<T>> ok(){
        return new ResponseEntity<>(new APIContent<>(200, MSG_SUCCESS, true), HttpStatus.OK);
    }

    // OK - For custom message
    public static <T> ResponseEntity<APIContent<T>> ok(String message){
        return new ResponseEntity<>(new APIContent<>(200, message, true), HttpStatus.OK);
    }

    // OK - For custom data with default message
    public static <T> ResponseEntity<APIContent<T>> ok(T data){
        return new ResponseEntity<>(new APIContent<>(200, MSG_SUCCESS, true, data), HttpStatus.OK);
    }

    // OK - For custom data and custom message
    public static <T> ResponseEntity<APIContent<T>> ok(T data, String message){
        return new ResponseEntity<>(new APIContent<>(200, message, true, data), HttpStatus.OK);
    }



    // CREATED
    // CREATED - For default message
    public static <T> ResponseEntity<APIContent<T>> created(){
        return new ResponseEntity<>(new APIContent<>(201, MSG_CREATED, true), HttpStatus.CREATED);
    }

    // CREATED - For custom message
    public static <T> ResponseEntity<APIContent<T>> created(String message){
        return new ResponseEntity<>(new APIContent<>(201, message, true), HttpStatus.CREATED);
    }

    // CREATED - For custom data with default message
    public static <T> ResponseEntity<APIContent<T>> created(T data){
        return new ResponseEntity<>(new APIContent<>(201, MSG_CREATED, true, data), HttpStatus.CREATED);
    }

    // CREATED - For custom data and custom message
    public static <T> ResponseEntity<APIContent<T>> created(T data, String message){
        return new ResponseEntity<>(new APIContent<>(201, message, true, data), HttpStatus.CREATED);
    }




    // NOT FOUND
    // NOT FOUND - For default message
    public static <T> ResponseEntity<APIContent<T>> notFound(){
        return new ResponseEntity<>(new APIContent<>(404, MSG_NOT_FOUND, false), HttpStatus.NOT_FOUND);
    }

    // NOT FOUND - For custom message
    public static <T> ResponseEntity<APIContent<T>> notFound(String message){
        return new ResponseEntity<>(new APIContent<>(404, message, false), HttpStatus.NOT_FOUND);
    }

    // NOT FOUND - For custom data with default message
    public static <T> ResponseEntity<APIContent<T>> notFound(T data){
        return new ResponseEntity<>(new APIContent<>(404, MSG_NOT_FOUND, false), HttpStatus.NOT_FOUND);
    }

    // NOT FOUND - For custom data and custom message
    public static <T> ResponseEntity<APIContent<T>> notFound(T data, String message){
        return new ResponseEntity<>(new APIContent<>(404, message, false), HttpStatus.NOT_FOUND);
    }



    // BAD REQUEST
    // BAD REQUEST - For default message
    public static <T> ResponseEntity<APIContent<T>> bad(){
        return new ResponseEntity<>(new APIContent<>(400, MSG_BAD_REQUEST, false), HttpStatus.BAD_REQUEST);
    }

    // BAD REQUEST - For custom message
    public static <T> ResponseEntity<APIContent<T>> bad(String message){
        return new ResponseEntity<>(new APIContent<>(400, message, false), HttpStatus.BAD_REQUEST);
    }

    // BAD REQUEST - For custom data with default message
    public static <T> ResponseEntity<APIContent<T>> bad(T data){
        return new ResponseEntity<>(new APIContent<>(400, MSG_BAD_REQUEST, false), HttpStatus.BAD_REQUEST);
    }

    // BAD REQUEST - For custom data and custom message
    public static <T> ResponseEntity<APIContent<T>> bad(T data, String message){
        return new ResponseEntity<>(new APIContent<>(400, message, false), HttpStatus.BAD_REQUEST);
    }



    // CONFLICT
    // CONFLICT - For default message
    public static  <T> ResponseEntity<APIContent<T>> conflict(){
        return new ResponseEntity<>(new APIContent<>(409, MSG_CONFLICT, false), HttpStatus.CONFLICT);
    }

    // CONFLICT - For custom message
    public static  <T> ResponseEntity<APIContent<T>> conflict(String message){
        return new ResponseEntity<>(new APIContent<>(409, message, false), HttpStatus.CONFLICT);
    }

    // CONFLICT - For custom data with default message
    public static <T> ResponseEntity<APIContent<T>> conflict(T data){
        return new ResponseEntity<>(new APIContent<>(409, MSG_CONFLICT, false), HttpStatus.CONFLICT);
    }

    // CONFLICT - For custom data and custom message
    public static <T> ResponseEntity<APIContent<T>> conflict(T data, String message){
        return new ResponseEntity<>(new APIContent<>(409, message, false), HttpStatus.CONFLICT);
    }



    // SERVER ERROR
    // SERVER ERROR - For default message
    public static <T> ResponseEntity<APIContent<T>> serverError(){
        return new ResponseEntity<>(new APIContent<>(500, MSG_INTERNAL_SERVER_ERROR, false), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // SERVER ERROR - For custom message
    public static <T> ResponseEntity<APIContent<T>> serverError(String message){
        return new ResponseEntity<>(new APIContent<>(500, message, false), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // SERVER ERROR - For custom data
    public static <T> ResponseEntity<APIContent<T>> serverError(T data){
        return new ResponseEntity<>(new APIContent<>(500, MSG_INTERNAL_SERVER_ERROR, false, data), HttpStatus.INTERNAL_SERVER_ERROR);
    }



    // UNAUTHORIZED
    // UNAUTHORIZED - For default message
    public static <T> ResponseEntity<APIContent<T>> unauthorized(){
        return new ResponseEntity<>(new APIContent<>(401, MSG_UNAUTHORIZED, false), HttpStatus.UNAUTHORIZED);
    }

    // UNAUTHORIZED - For custom message
    public static <T> ResponseEntity<APIContent<T>> unauthorized(String message){
        return new ResponseEntity<>(new APIContent<>(401, message, false), HttpStatus.UNAUTHORIZED);
    }



    // FORBIDDEN
    // FOR - For default message
    public static ResponseEntity<APIContent<String>> forbidden(){
        return new ResponseEntity<>(new APIContent<>(403, MSG_FORBIDDEN, false), HttpStatus.FORBIDDEN);
    }

    // UNAUTHORIZED - For custom message
    public static ResponseEntity<APIContent<String>> forbidden(String message){
        return new ResponseEntity<>(new APIContent<>(403, message, false), HttpStatus.FORBIDDEN);
    }



    // METHOD NOT ALLOWED
    // METHOD NOT ALLOWED - For default message
    public static ResponseEntity<APIContent<String>> methodNotAllowed(){
        return new ResponseEntity<>(new APIContent<>(405, MSG_METHOD_NOT_ALLOWED, false), HttpStatus.METHOD_NOT_ALLOWED);
    }

    // METHOD NOT ALLOWED - For custom message
    public static ResponseEntity<APIContent<String>> methodNotAllowed(String message){
        return new ResponseEntity<>(new APIContent<>(405, message, false), HttpStatus.METHOD_NOT_ALLOWED);
    }



    // CONTENT NOT ALLOWED
    // CONTENT NOT ALLOWED - For default message
    public static ResponseEntity<APIContent<String>> contentNotAllowed(){
        return new ResponseEntity<>(new APIContent<>(415, MSG_METHOD_NOT_ALLOWED, false), HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    }

    // CONTENT NOT ALLOWED - For custom message
    public static ResponseEntity<APIContent<String>> contentNotAllowed(String message){
        return new ResponseEntity<>(new APIContent<>(415, message, false), HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    }


}


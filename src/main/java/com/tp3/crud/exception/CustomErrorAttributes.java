package com.tp3.crud.exception;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.DefaultErrorAttributes;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

import java.util.Map;

@Component
public class CustomErrorAttributes extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(WebRequest webRequest, ErrorAttributeOptions options) {
        // Mantém apenas a mensagem da exceção
        Map<String, Object> errorAttributes = super.getErrorAttributes(webRequest, options);
        String message = (String) errorAttributes.get("message");
        return Map.of("message", message != null ? message : "Ocorreu um erro.");
    }
}

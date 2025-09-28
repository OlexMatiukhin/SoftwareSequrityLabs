package edu3431.matiukhin.softwaresecurity1.utils;/*
@author sasha
@project SoftwareSecurity1
@class Utils
@version 1.0.0
@since 28.09.2025 - 11 - 19
*/
import com.fasterxml.jackson.core.JsonProcessingException;
import com .fasterxml.jackson.databind.ObjectMapper;
public class Utils {
    public static String toJson(Object object) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(object);
    }

}

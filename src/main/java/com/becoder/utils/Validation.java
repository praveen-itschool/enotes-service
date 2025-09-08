package com.becoder.utils;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.becoder.dto.CategoryDto;

/**
 * Validation utility for CategoryDto fields
 */
@Component
public class Validation {

    /**
     * Validates CategoryDto fields
     * 
     * @param categoryDto the DTO to validate
     * @throws IllegalArgumentException if categoryDto is null
     * @throws ValidationException      if there are field validation errors
     */
    public void categoryValidation(CategoryDto categoryDto) {

        Map<String, Object> error = new LinkedHashMap<>();

        if (ObjectUtils.isEmpty(categoryDto)) {
            throw new IllegalArgumentException("Category object/JSON shouldn't be null or empty");
        } else {

            // validate name field
            if (ObjectUtils.isEmpty(categoryDto.getName())) {
                error.put("name", "name field is empty or null");
            } else {
                if (categoryDto.getName().length() < 3) {
                    error.put("name", "name length must be at least 3 characters");
                }
                if (categoryDto.getName().length() > 100) {
                    error.put("name", "name length must not exceed 100 characters");
                }
            }

            // validate description
            if (ObjectUtils.isEmpty(categoryDto.getDescription())) {
                error.put("description", "description field is empty or null");
            }

            // validate isActive
            if (ObjectUtils.isEmpty(categoryDto.getIsActive())) {
                error.put("isActive", "isActive field is empty or null");
            }
        }

        if (!error.isEmpty()) {
            throw new ValidationException(error);
        }
    }

    /**
     * Custom ValidationException class to handle field-level errors
     */
    public static class ValidationException extends RuntimeException {
        private final Map<String, Object> errors;

        public ValidationException(Map<String, Object> errors) {
            super("Validation failed: " + errors.toString());
            this.errors = errors;
        }

        public Map<String, Object> getErrors() {
            return errors;
        }
    }
}

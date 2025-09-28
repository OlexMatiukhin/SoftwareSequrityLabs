package edu3431.matiukhin.softwaresecurity1.request;/*
@author sasha
@project SoftwareSecurity1
@class UpdateProductRequest
@version 1.0.0
@since 28.09.2025 - 11 - 23
*/
public record UpdateProductRequest (String id, String category, String type, String name, double price, String code, String description) {
}

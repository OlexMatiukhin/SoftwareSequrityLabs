package edu3431.matiukhin.softwaresecurity1.request;/*
@author sasha
@project SoftwareSecurity1
@class CreateProductRequest
@version 1.0.0
@since 28.09.2025 - 11 - 22
*/

public record CreateProductRequest(String category, String type, String name, double price, String code, String description) {
}

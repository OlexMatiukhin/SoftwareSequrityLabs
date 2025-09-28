package edu3431.matiukhin.softwaresecurity1.request;/*
@author sasha
@project SoftwareSecurity1
@class ProductRequest
@version 1.0.0
@since 28.09.2025 - 11 - 23
*/

import java.time.LocalDateTime;
import java.util.List;

public record ProductRequest(String id, String category, String type, String name, double price, String code, String description, LocalDateTime createDate, List<LocalDateTime> updateDates) {

}
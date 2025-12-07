package edu3431.matiukhin.softwaresecurity1.controller;/*
@author sasha
@project SoftwareSecurity1
@class ProductRestController
@version 1.0.0
@since 28.09.2025 - 11 - 51
*/


import edu3431.matiukhin.softwaresecurity1.request.CreateProductRequest;
import edu3431.matiukhin.softwaresecurity1.request.ProductRequest;
import edu3431.matiukhin.softwaresecurity1.request.UpdateProductRequest;
import edu3431.matiukhin.softwaresecurity1.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@AllArgsConstructor
@RestController

@RequestMapping({"/api/v1/products"})
public class ProductRestController {
    private final ProductService itemService;

   //1 Permited to ALL
    @GetMapping
    public List<ProductRequest> getAllItems() {
        return this.itemService.getAll();
    }

    //1 Permited to ALL
    @GetMapping({"/{id}"})
    public ProductRequest getItemById(@PathVariable String id) {
        return this.itemService.getById(id);
    }

    //2 Permited to Admin and supersuser
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERUSER')")
    @PostMapping ("/create_product")
    public ProductRequest createItem(@RequestBody CreateProductRequest item) {
        return this.itemService.createItem(item);
    }

    //3  Permited to Admin and Superuser only

    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERUSER')")
    @PutMapping("/update_product")
    public ProductRequest updateItem(@RequestBody UpdateProductRequest item) {
        return this.itemService.updateItem(item);
    }

    //4 Permited to Superuser only
    @PreAuthorize("hasRole('SUPERUSER')")
    @DeleteMapping({"/delte_product/{id}"})
    public void deleteItem(@PathVariable String id) {
        this.itemService.deleteById(id);
    }

    //5  Permited to user only
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello User!";
    }

    //6  Permited to Admin only
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("hello/admin")
    public String helloAdmin() {
        return "Hello Admin!";
    }

    //6  Permited to Super user only
    @PreAuthorize("hasRole('SUPERUSER')")
    @GetMapping("hello/superuser")
    public String helloUnknown() {
        return "Hello superuser!";
    }

    //7 Permited to Admin and super user only only
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERUSER')")
    @PostMapping("/users/{id}/role")
    public String assignRole(@PathVariable String id, @RequestParam String role) {
        return "Role " + role + " assigned to user " + id;
    }


    //8 Permited to Super User only
    @PreAuthorize("hasRole('SUPERUSER')")
    @PutMapping("/superuser/users/{id}/block")
    public String blockUser(@PathVariable String id) {
        return "User " + id + " has been blocked.";
    }

    //9 Permited to Super User only
    @PreAuthorize("hasRole('SUPERUSER')")
    @PutMapping("/superuser/users/{id}/unblock")
    public String unblockUser(@PathVariable String id) {
        return "User " + id + " has been unblocked.";
    }

    //10 Permited to Super User and admin
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERUSER')")
    public String createUser(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam(defaultValue = "USER") String role) {
        return "New user created: " + username + " with role: " + role;
    }














}
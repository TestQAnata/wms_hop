package org.example.demo;

public class Product {
    private int id;
    private String name;
    private String category;
    private String gender;
    private String supplier;
    private String model;

    // Конструкторы
    public Product(int id, String name, String category, String gender) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.gender = gender;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
}
package com.hbu.library.domain;

/**
 * 图书分类。
 */
public class Category {

    private Integer categoryId;
    private String clcCode;
    private String name;

    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public String getClcCode() { return clcCode; }
    public void setClcCode(String clcCode) { this.clcCode = clcCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

package com.hbu.library.domain;

import java.math.BigDecimal;

/**
 * 书目列表/详情视图对象，对应视图 v_book_stock。
 */
public class BookRow {

    private Long bookId;
    private String isbn;
    private String title;
    private String subtitle;
    private String authors;
    private String categoryName;
    private String publisherName;
    private Integer publishYear;
    private Integer pages;
    private BigDecimal price;
    private String language;
    private String summary;
    private Integer totalCopies;
    private Integer availableCopies;
    private Integer onLoanCopies;
    private Integer reservedCopies;

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public String getAuthors() { return authors; }
    public void setAuthors(String authors) { this.authors = authors; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getPublisherName() { return publisherName; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }
    public Integer getPublishYear() { return publishYear; }
    public void setPublishYear(Integer publishYear) { this.publishYear = publishYear; }
    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public Integer getTotalCopies() { return totalCopies; }
    public void setTotalCopies(Integer totalCopies) { this.totalCopies = totalCopies; }
    public Integer getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(Integer availableCopies) { this.availableCopies = availableCopies; }
    public Integer getOnLoanCopies() { return onLoanCopies; }
    public void setOnLoanCopies(Integer onLoanCopies) { this.onLoanCopies = onLoanCopies; }
    public Integer getReservedCopies() { return reservedCopies; }
    public void setReservedCopies(Integer reservedCopies) { this.reservedCopies = reservedCopies; }

    public boolean isAvailable() {
        return availableCopies != null && availableCopies > 0;
    }

    public String getFullTitle() {
        return subtitle == null || subtitle.isBlank() ? title : title + "：" + subtitle;
    }
}

package com.hbu.library.domain;

import java.math.BigDecimal;

/**
 * 馆藏副本视图对象。
 */
public class CopyRow {

    private Long copyId;
    private Long bookId;
    private String barcode;
    private String location;
    private String shelfCode;
    private String status;
    private BigDecimal price;

    public Long getCopyId() { return copyId; }
    public void setCopyId(Long copyId) { this.copyId = copyId; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getShelfCode() { return shelfCode; }
    public void setShelfCode(String shelfCode) { this.shelfCode = shelfCode; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getBadgeClass() {
        if (status == null) return "";
        return switch (status) {
            case "AVAILABLE" -> "ok";
            case "ON_LOAN" -> "warn";
            case "LOST", "DAMAGED" -> "danger";
            default -> "";
        };
    }

    public String getStatusText() {
        if (status == null) return "";
        return switch (status) {
            case "AVAILABLE" -> "在架";
            case "ON_LOAN" -> "借出";
            case "RESERVED" -> "预约保留";
            case "LOST" -> "遗失";
            case "DAMAGED" -> "污损";
            case "WITHDRAWN" -> "注销";
            default -> status;
        };
    }
}

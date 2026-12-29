package com.hbu.library.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 读者视图对象，对应视图 v_reader_account。
 */
public class ReaderRow {

    private Long readerId;
    private String cardNo;
    private String name;
    private String gender;
    private String college;
    private String major;
    private String grade;
    private String phone;
    private String email;
    private String typeName;
    private String status;
    private Integer maxBorrow;
    private Integer currentLoans;
    private Integer borrowQuotaLeft;
    private Integer totalLoans;
    private Integer activeReservations;
    private BigDecimal unpaidFine;
    private BigDecimal paidFine;
    private LocalDate expireDate;

    public Long getReaderId() { return readerId; }
    public void setReaderId(Long readerId) { this.readerId = readerId; }
    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getMaxBorrow() { return maxBorrow; }
    public void setMaxBorrow(Integer maxBorrow) { this.maxBorrow = maxBorrow; }
    public Integer getCurrentLoans() { return currentLoans; }
    public void setCurrentLoans(Integer currentLoans) { this.currentLoans = currentLoans; }
    public Integer getBorrowQuotaLeft() { return borrowQuotaLeft; }
    public void setBorrowQuotaLeft(Integer borrowQuotaLeft) { this.borrowQuotaLeft = borrowQuotaLeft; }
    public Integer getTotalLoans() { return totalLoans; }
    public void setTotalLoans(Integer totalLoans) { this.totalLoans = totalLoans; }
    public Integer getActiveReservations() { return activeReservations; }
    public void setActiveReservations(Integer activeReservations) { this.activeReservations = activeReservations; }
    public BigDecimal getUnpaidFine() { return unpaidFine; }
    public void setUnpaidFine(BigDecimal unpaidFine) { this.unpaidFine = unpaidFine; }
    public BigDecimal getPaidFine() { return paidFine; }
    public void setPaidFine(BigDecimal paidFine) { this.paidFine = paidFine; }
    public LocalDate getExpireDate() { return expireDate; }
    public void setExpireDate(LocalDate expireDate) { this.expireDate = expireDate; }

    public String getGenderText() {
        return switch (gender == null ? "U" : gender) {
            case "M" -> "男";
            case "F" -> "女";
            default -> "未填写";
        };
    }

    public String getStatusBadgeClass() {
        if (status == null) return "";
        return switch (status) {
            case "ACTIVE" -> "ok";
            case "EXPIRED", "SUSPENDED" -> "warn";
            default -> "danger";
        };
    }

    public String getStatusText() {
        if (status == null) return "";
        return switch (status) {
            case "ACTIVE" -> "正常";
            case "LOST" -> "挂失";
            case "SUSPENDED" -> "冻结";
            case "EXPIRED" -> "过期";
            case "CANCELLED" -> "注销";
            default -> status;
        };
    }
}

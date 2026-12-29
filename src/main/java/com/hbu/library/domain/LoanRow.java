package com.hbu.library.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 借阅记录视图对象，对应视图 v_loan_detail。
 */
public class LoanRow {

    private Long loanId;
    private Long copyId;
    private Long bookId;
    private Long readerId;
    private String barcode;
    private String title;
    private String cardNo;
    private String readerName;
    private String college;
    private String readerType;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Integer renewCount;
    private String status;
    private String operatorName;
    private Integer overdueDays;
    private BigDecimal estimatedFine;
    private BigDecimal finePerDay;

    public Long getLoanId() { return loanId; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }
    public Long getCopyId() { return copyId; }
    public void setCopyId(Long copyId) { this.copyId = copyId; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public Long getReaderId() { return readerId; }
    public void setReaderId(Long readerId) { this.readerId = readerId; }
    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }
    public String getReaderName() { return readerName; }
    public void setReaderName(String readerName) { this.readerName = readerName; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public String getReaderType() { return readerType; }
    public void setReaderType(String readerType) { this.readerType = readerType; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public Integer getRenewCount() { return renewCount; }
    public void setRenewCount(Integer renewCount) { this.renewCount = renewCount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }
    public Integer getOverdueDays() { return overdueDays; }
    public void setOverdueDays(Integer overdueDays) { this.overdueDays = overdueDays; }
    public BigDecimal getEstimatedFine() { return estimatedFine; }
    public void setEstimatedFine(BigDecimal estimatedFine) { this.estimatedFine = estimatedFine; }
    public BigDecimal getFinePerDay() { return finePerDay; }
    public void setFinePerDay(BigDecimal finePerDay) { this.finePerDay = finePerDay; }

    public String getStatusText() {
        if (status == null) return "";
        return switch (status) {
            case "ON_LOAN" -> overdueDays != null && overdueDays > 0 ? "逾期未还" : "在借";
            case "RETURNED" -> "已归还";
            case "OVERDUE" -> "逾期";
            case "LOST" -> "遗失";
            default -> status;
        };
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public String getBadgeClass() {
        if ("RETURNED".equals(status)) return "";
        if (overdueDays != null && overdueDays > 0) return "danger";
        return "ok";
    }
}

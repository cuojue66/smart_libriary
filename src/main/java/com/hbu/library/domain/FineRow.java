package com.hbu.library.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 罚款单视图对象，对应视图 v_fine_detail。
 */
public class FineRow {

    private static final DateTimeFormatter MINUTE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Long fineId;
    private Long readerId;
    private String cardNo;
    private String readerName;
    private Long loanId;
    private String title;
    private String fineType;
    private BigDecimal amount;
    private Integer overdueDays;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime paidAt;
    private String operatorName;

    public Long getFineId() { return fineId; }
    public void setFineId(Long fineId) { this.fineId = fineId; }
    public Long getReaderId() { return readerId; }
    public void setReaderId(Long readerId) { this.readerId = readerId; }
    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }
    public String getReaderName() { return readerName; }
    public void setReaderName(String readerName) { this.readerName = readerName; }
    public Long getLoanId() { return loanId; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getFineType() { return fineType; }
    public void setFineType(String fineType) { this.fineType = fineType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Integer getOverdueDays() { return overdueDays; }
    public void setOverdueDays(Integer overdueDays) { this.overdueDays = overdueDays; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getTypeText() {
        if (fineType == null) return "";
        return switch (fineType) {
            case "OVERDUE" -> "逾期罚金";
            case "COMPENSATION" -> "遗失赔偿";
            case "DAMAGE" -> "污损赔偿";
            default -> fineType;
        };
    }

    public String getStatusText() {
        if (status == null) return "";
        return switch (status) {
            case "UNPAID" -> "未缴纳";
            case "PAID" -> "已缴纳";
            case "WAIVED" -> "已减免";
            default -> status;
        };
    }

    public String getCreatedAtText() {
        return createdAt == null ? "" : MINUTE.format(createdAt);
    }

    public String getPaidAtText() {
        return paidAt == null ? "" : MINUTE.format(paidAt);
    }
}

package com.hbu.library.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 预约队列视图对象，对应视图 v_reservation_queue。
 */
public class ReservationRow {

    private static final DateTimeFormatter MINUTE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Long reservationId;
    private Long bookId;
    private String title;
    private Long readerId;
    private String cardNo;
    private String readerName;
    private LocalDateTime reserveTime;
    private Integer queueNo;
    private String status;
    private LocalDateTime readyTime;
    private LocalDateTime expireTime;
    private Integer queuePosition;

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Long getReaderId() { return readerId; }
    public void setReaderId(Long readerId) { this.readerId = readerId; }
    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }
    public String getReaderName() { return readerName; }
    public void setReaderName(String readerName) { this.readerName = readerName; }
    public LocalDateTime getReserveTime() { return reserveTime; }
    public void setReserveTime(LocalDateTime reserveTime) { this.reserveTime = reserveTime; }
    public Integer getQueueNo() { return queueNo; }
    public void setQueueNo(Integer queueNo) { this.queueNo = queueNo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getReadyTime() { return readyTime; }
    public void setReadyTime(LocalDateTime readyTime) { this.readyTime = readyTime; }
    public LocalDateTime getExpireTime() { return expireTime; }
    public void setExpireTime(LocalDateTime expireTime) { this.expireTime = expireTime; }
    public Integer getQueuePosition() { return queuePosition; }
    public void setQueuePosition(Integer queuePosition) { this.queuePosition = queuePosition; }

    public String getStatusText() {
        if (status == null) return "";
        return switch (status) {
            case "WAITING" -> "排队中";
            case "READY" -> "已到书";
            case "FULFILLED" -> "已借出";
            case "CANCELLED" -> "已取消";
            case "EXPIRED" -> "已过期";
            default -> status;
        };
    }

    public String getReserveTimeText() {
        return reserveTime == null ? "" : MINUTE.format(reserveTime);
    }

    public String getExpireTimeText() {
        return expireTime == null ? "" : MINUTE.format(expireTime);
    }
}

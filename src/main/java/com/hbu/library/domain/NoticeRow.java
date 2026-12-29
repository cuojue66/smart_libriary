package com.hbu.library.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 读者通知。
 */
public class NoticeRow {

    private static final DateTimeFormatter MINUTE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Long noticeId;
    private String noticeType;
    private String title;
    private String content;
    private Boolean isRead;
    private LocalDateTime createdAt;

    public Long getNoticeId() { return noticeId; }
    public void setNoticeId(Long noticeId) { this.noticeId = noticeId; }
    public String getNoticeType() { return noticeType; }
    public void setNoticeType(String noticeType) { this.noticeType = noticeType; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getCreatedAtText() {
        return createdAt == null ? "" : MINUTE.format(createdAt);
    }

    public String getTypeText() {
        if (noticeType == null) return "";
        return switch (noticeType) {
            case "RESERVATION_READY" -> "到书通知";
            case "OVERDUE" -> "逾期提醒";
            case "FINE" -> "罚款通知";
            default -> "系统通知";
        };
    }
}

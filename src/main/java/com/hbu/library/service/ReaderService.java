package com.hbu.library.service;

import com.hbu.library.domain.ReaderRow;
import com.hbu.library.mapper.ReaderMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 读者查询与证件状态管理。
 */
@Service
public class ReaderService {

    private final ReaderMapper readerMapper;

    public ReaderService(ReaderMapper readerMapper) {
        this.readerMapper = readerMapper;
    }

    public List<ReaderRow> search(String keyword) {
        String value = keyword == null ? null : keyword.trim();
        return readerMapper.search(value == null || value.isEmpty() ? null : value);
    }

    public ReaderRow findById(long readerId) {
        return readerMapper.findById(readerId);
    }

    public void updateStatus(long readerId, String status) {
        readerMapper.updateStatus(readerId, status);
    }
}

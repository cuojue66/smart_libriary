package com.hbu.library.service;

import com.hbu.library.mapper.StatsMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 统计报表服务。
 */
@Service
public class ReportService {

    private final StatsMapper statsMapper;

    public ReportService(StatsMapper statsMapper) {
        this.statsMapper = statsMapper;
    }

    public Map<String, Object> dashboard() {
        return statsMapper.dashboard();
    }

    public List<Map<String, Object>> monthly() {
        return statsMapper.monthly();
    }

    public List<Map<String, Object>> bookRank() {
        return statsMapper.bookRank();
    }

    public List<Map<String, Object>> categoryStats() {
        return statsMapper.categoryStats();
    }

    public List<Map<String, Object>> topReaders() {
        return statsMapper.topReaders();
    }

    public List<Map<String, Object>> fineStats() {
        return statsMapper.fineStats();
    }
}

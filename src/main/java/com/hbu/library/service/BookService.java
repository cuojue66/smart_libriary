package com.hbu.library.service;

import com.hbu.library.domain.BookRow;
import com.hbu.library.domain.Category;
import com.hbu.library.domain.CopyRow;
import com.hbu.library.mapper.BookMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 馆藏书目查询服务。
 */
@Service
public class BookService {

    private final BookMapper bookMapper;

    public BookService(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    public List<BookRow> search(String keyword, Integer categoryId, boolean onlyAvailable) {
        return bookMapper.search(normalize(keyword), categoryId, onlyAvailable);
    }

    public BookRow findById(long bookId) {
        return bookMapper.findById(bookId);
    }

    public List<Category> categories() {
        return bookMapper.listCategories();
    }

    public List<CopyRow> copies(long bookId) {
        return bookMapper.listCopies(bookId);
    }

    private String normalize(String keyword) {
        if (keyword == null) return null;
        String trimmed = keyword.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

package com.hbu.library.web;

import com.hbu.library.domain.BookRow;
import com.hbu.library.domain.CopyRow;
import com.hbu.library.mapper.ReservationMapper;
import com.hbu.library.security.LoginUserDetails;
import com.hbu.library.service.BookService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    private final BookService bookService;
    private final ReservationMapper reservationMapper;

    public BookController(BookService bookService, ReservationMapper reservationMapper) {
        this.bookService = bookService;
        this.reservationMapper = reservationMapper;
    }

    @GetMapping("/books")
    public String books(@RequestParam(required = false) String keyword,
                        @RequestParam(required = false) Integer categoryId,
                        @RequestParam(defaultValue = "false") boolean onlyAvailable,
                        Model model) {
        model.addAttribute("books", bookService.search(keyword, categoryId, onlyAvailable));
        model.addAttribute("categories", bookService.categories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("onlyAvailable", onlyAvailable);
        return "books";
    }

    @GetMapping("/books/{bookId}")
    public String detail(@PathVariable long bookId, Model model,
                         @AuthenticationPrincipal LoginUserDetails loginUser) {
        BookRow book = bookService.findById(bookId);
        if (book == null) {
            return "redirect:/books";
        }
        List<CopyRow> copies = bookService.copies(bookId);
        model.addAttribute("book", book);
        model.addAttribute("copies", copies);
        model.addAttribute("queue", reservationMapper.findByBook(bookId));
        if (loginUser.isReader()) {
            boolean reserved = reservationMapper.findByReader(loginUser.getId()).stream()
                    .anyMatch(r -> r.getBookId().equals(bookId));
            model.addAttribute("alreadyReserved", reserved);
        }
        return "book-detail";
    }
}

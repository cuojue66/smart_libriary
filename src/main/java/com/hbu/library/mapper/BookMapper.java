package com.hbu.library.mapper;

import com.hbu.library.domain.BookRow;
import com.hbu.library.domain.Category;
import com.hbu.library.domain.CopyRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BookMapper {

    String BASE_COLUMNS = """
            SELECT b.book_id, b.isbn, b.title, b.subtitle, b.price,
                   b.publish_year, b.pages, b.language, b.summary,
                   b.total_copies, b.available_copies,
                   c.name AS category_name,
                   p.name AS publisher_name,
                   (SELECT COUNT(*) FROM book_copy bc
                     WHERE bc.book_id = b.book_id AND bc.status = 'ON_LOAN') AS on_loan_copies,
                   (SELECT COUNT(*) FROM book_copy bc
                     WHERE bc.book_id = b.book_id AND bc.status = 'RESERVED') AS reserved_copies,
                   (SELECT GROUP_CONCAT(a.name ORDER BY ba.author_order SEPARATOR '、')
                      FROM book_author ba JOIN author a ON a.author_id = ba.author_id
                     WHERE ba.book_id = b.book_id) AS authors
              FROM book b
              JOIN category  c ON c.category_id  = b.category_id
              JOIN publisher p ON p.publisher_id = b.publisher_id
            """;

    @Select("""
            <script>
            """ + BASE_COLUMNS + """
            <where>
                <if test="keyword != null and keyword != ''">
                    AND (b.title LIKE CONCAT('%', #{keyword}, '%')
                         OR b.isbn LIKE CONCAT('%', #{keyword}, '%')
                         OR EXISTS (SELECT 1 FROM book_author ba JOIN author a ON a.author_id = ba.author_id
                                     WHERE ba.book_id = b.book_id AND a.name LIKE CONCAT('%', #{keyword}, '%')))
                </if>
                <if test="categoryId != null">
                    AND b.category_id = #{categoryId}
                </if>
                <if test="onlyAvailable">
                    AND b.available_copies &gt; 0
                </if>
            </where>
            ORDER BY b.available_copies DESC, b.title
            LIMIT 100
            </script>
            """)
    List<BookRow> search(@Param("keyword") String keyword,
                         @Param("categoryId") Integer categoryId,
                         @Param("onlyAvailable") boolean onlyAvailable);

    @Select(BASE_COLUMNS + " WHERE b.book_id = #{bookId}")
    BookRow findById(@Param("bookId") Long bookId);

    @Select("SELECT category_id, clc_code, name FROM category ORDER BY sort_no")
    List<Category> listCategories();

    @Select("""
            SELECT copy_id, book_id, barcode, location, shelf_code, status, price
              FROM book_copy
             WHERE book_id = #{bookId}
             ORDER BY barcode
            """)
    List<CopyRow> listCopies(@Param("bookId") Long bookId);

    @Select("""
            SELECT book_id, title, available_copies
              FROM book
             WHERE title LIKE CONCAT('%', #{keyword}, '%')
             ORDER BY title
             LIMIT 20
            """)
    List<BookRow> quickSearch(@Param("keyword") String keyword);
}

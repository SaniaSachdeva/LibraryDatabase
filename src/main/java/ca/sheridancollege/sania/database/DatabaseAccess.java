package ca.sheridancollege.sania.database;

import ca.sheridancollege.sania.beans.Book;
import ca.sheridancollege.sania.beans.Review;
import ca.sheridancollege.sania.beans.User;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DatabaseAccess {

    private final NamedParameterJdbcTemplate jdbc;

    // ---------- BOOKS ----------

    public List<Book> getBooks() {
        return jdbc.query("""
                SELECT * FROM books ORDER BY id
                """, (rs, rowNum) -> {
            Book b = new Book();
            b.setId(rs.getLong("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthor(rs.getString("author"));
            return b;
        });
    }

    public Book getBookById(Long id) {
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);

        List<Book> list = jdbc.query("""
                SELECT * FROM books WHERE id = :id
                """, params, (rs, rowNum) -> {
            Book b = new Book();
            b.setId(rs.getLong("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthor(rs.getString("author"));
            return b;
        });

        return list.isEmpty() ? null : list.get(0);
    }

    public void addBook(Book book) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("title", book.getTitle());
        params.addValue("author", book.getAuthor());

        jdbc.update("""
                INSERT INTO books (title, author)
                VALUES (:title, :author)
                """, params);
    }

    // ---------- REVIEWS ---------

    public void addReview(Review review) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("text", review.getText());
        params.addValue("bookId", review.getBookId());

        jdbc.update("""
                INSERT INTO reviews (text, bookId)
                VALUES (:text, :bookId)
                """, params);
    }

    public List<Review> getReviewsByBookId(Long bookId) {
        MapSqlParameterSource params = new MapSqlParameterSource("bookId", bookId);

        return jdbc.query("""
                SELECT * FROM reviews WHERE bookId = :bookId ORDER BY id
                """, params, (rs, rowNum) -> {
            Review r = new Review();
            r.setId(rs.getLong("id"));
            r.setBookId(rs.getLong("bookId"));
            r.setText(rs.getString("text"));
            return r;
        });
    }

    // ---------- SECURITY: USERS & ROLES ----------

    public User findUserAccount(String email) {
        MapSqlParameterSource params = new MapSqlParameterSource("email", email);

        try {
            return jdbc.queryForObject("""
                    SELECT * FROM users WHERE email = :email
                    """, params, (rs, rowNum) -> {
                User u = new User();
                u.setUserid(rs.getLong("userid"));
                u.setEmail(rs.getString("email"));
                u.setEncryptedpassword(rs.getString("encryptedpassword"));
                u.setEnabled(rs.getBoolean("enabled"));
                return u;
            });
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<String> getRolesByUserId(Long userId) {
        MapSqlParameterSource params = new MapSqlParameterSource("userid", userId);

        return jdbc.query("""
                SELECT r.rolename FROM roles r
                JOIN user_role ur ON r.roleid = ur.roleid
                WHERE ur.userid = :userid
                """, params,
                (rs, rowNum) -> rs.getString("rolename"));
    }

    public void addUser(User user) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("email", user.getEmail());
        params.addValue("encryptedpassword", user.getEncryptedpassword());
        params.addValue("enabled", user.isEnabled());

        jdbc.update("""
                INSERT INTO users (email, encryptedpassword, enabled)
                VALUES (:email, :encryptedpassword, :enabled)
                """, params);
    }

    public Long findUserIdByEmail(String email) {
        MapSqlParameterSource params = new MapSqlParameterSource("email", email);

        return jdbc.queryForObject("""
                SELECT userid FROM users WHERE email = :email
                """, params, Long.class);
    }

    public void addRoleToUser(Long userId, Long roleId) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("userid", userId);
        params.addValue("roleid", roleId);

        jdbc.update("""
                INSERT INTO user_role (userid, roleid)
                VALUES (:userid, :roleid)
                """, params);
    }
}

package ca.sheridancollege.sania.controllers;

import ca.sheridancollege.sania.beans.Book;
import ca.sheridancollege.sania.database.DatabaseAccess;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class BookController {

    private final DatabaseAccess da;

    @GetMapping("/add-book")
    public String showAddBook(Model model) {
        model.addAttribute("book", new Book());
        return "admin/add-book";
    }

    @PostMapping("/add-book")
    public String processAddBook(@ModelAttribute Book book) {
        da.addBook(book);
        return "redirect:/";
    }
}

package ca.sheridancollege.sania.controllers;

import ca.sheridancollege.sania.database.DatabaseAccess;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final DatabaseAccess da;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("books", da.getBooks());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/view/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        model.addAttribute("book", da.getBookById(id));
        model.addAttribute("reviews", da.getReviewsByBookId(id));
        return "view-book";
    }
}

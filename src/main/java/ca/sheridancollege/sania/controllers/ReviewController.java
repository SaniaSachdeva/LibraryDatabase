package ca.sheridancollege.sania.controllers;

import ca.sheridancollege.sania.beans.Review;
import ca.sheridancollege.sania.database.DatabaseAccess;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class ReviewController {

    private final DatabaseAccess da;

    @GetMapping("/add-review/{id}")
    public String showAddReview(@PathVariable Long id, Model model) {
        Review r = new Review();
        r.setBookId(id);
        model.addAttribute("review", r);
        return "user/add-review";
    }

    @PostMapping("/add-review/{id}")
    public String processAddReview(@PathVariable Long id,
                                   @ModelAttribute Review review) {
        review.setBookId(id);
        da.addReview(review);
        return "redirect:/view/" + id;
    }
}



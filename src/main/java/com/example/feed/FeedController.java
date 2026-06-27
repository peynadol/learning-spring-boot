package com.example.feed;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class FeedController {

    @GetMapping("/")
    public String home(Model model){
        List<Post> posts = List.of(
                new Post("Alice", "This is my first post"),
                new Post("Bob", "I'm learning Spring Boot")
        );
        model.addAttribute("posts", posts);
        return "feed";
    }
}

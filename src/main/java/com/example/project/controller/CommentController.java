package com.example.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class CommentController {

    @GetMapping("/comments")
    public String commentsPage() {
        return "comments";
    }
}

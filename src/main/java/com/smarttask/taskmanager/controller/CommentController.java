package com.smarttask.taskmanager.controller;

import com.smarttask.taskmanager.dto.comment.CommentRequestDTO;
import com.smarttask.taskmanager.dto.comment.CommentResponseDTO;
import com.smarttask.taskmanager.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/tasks/{taskId}/comments/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDTO createComment(@PathVariable Long taskId , @PathVariable Long userId, @Valid @RequestBody CommentRequestDTO request) {
        return commentService.createComment(taskId, userId, request);
    }

    @GetMapping("/tasks/{taskId}/comments")
    public List<CommentResponseDTO> getCommentsByTask(@PathVariable Long taskId) {
        return commentService.getCommentsByTask(taskId);
    }
}

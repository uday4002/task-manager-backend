package com.smarttask.taskmanager.service;

import com.smarttask.taskmanager.dto.comment.CommentRequestDTO;
import com.smarttask.taskmanager.dto.comment.CommentResponseDTO;
import com.smarttask.taskmanager.entity.Comment;
import com.smarttask.taskmanager.entity.Task;
import com.smarttask.taskmanager.entity.User;
import com.smarttask.taskmanager.exception.TaskNotFoundException;
import com.smarttask.taskmanager.exception.UserNotFoundException;
import com.smarttask.taskmanager.mapper.CommentMapper;
import com.smarttask.taskmanager.repository.CommentRepository;
import com.smarttask.taskmanager.repository.TaskRepository;
import com.smarttask.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public CommentService(CommentRepository commentRepository,
                          UserRepository userRepository, TaskRepository taskRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    public CommentResponseDTO createComment(Long taskId, Long userId, CommentRequestDTO request) {
        Comment comment = CommentMapper.toEntity(request);
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("User Not Found")
        );
        Task task = taskRepository.findById(taskId).orElseThrow(
                () -> new TaskNotFoundException("Task Not Found")
        );
        comment.setUser(user);
        comment.setTask(task);

        Comment savedComment = commentRepository.save(comment);
        return CommentMapper.toDTO(savedComment);
    }

    public List<CommentResponseDTO> getCommentsByTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new TaskNotFoundException("Task Not Found");
        }
        List<Comment> comments = commentRepository.findByTaskId(taskId);
        return comments.stream()
                .map(CommentMapper::toDTO)
                .toList();
    }
}

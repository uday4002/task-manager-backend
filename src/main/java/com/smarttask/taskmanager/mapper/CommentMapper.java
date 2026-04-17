package com.smarttask.taskmanager.mapper;

import com.smarttask.taskmanager.dto.comment.CommentRequestDTO;
import com.smarttask.taskmanager.dto.comment.CommentResponseDTO;
import com.smarttask.taskmanager.dto.user.PartialUserResponseDTO;
import com.smarttask.taskmanager.entity.Comment;
import com.smarttask.taskmanager.entity.User;

public class CommentMapper {
    public static CommentResponseDTO toDTO(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setMessage(comment.getMessage());
        dto.setCreatedAt(comment.getCreatedAt());

        User user = comment.getUser();
        if(user != null){
            PartialUserResponseDTO userDTO = new PartialUserResponseDTO();
            userDTO.setId(user.getId());
            userDTO.setName(user.getName());
            dto.setUser(userDTO);
        }
        return dto;
    }

    public static Comment toEntity(CommentRequestDTO dto) {
        Comment comment = new Comment();
        comment.setMessage(dto.getMessage());
        return comment;
    }
}

package com.example.ecom.service;

import com.example.ecom.dto.CommentDTO;
import com.example.ecom.exception.ResourceNotFoundException;
import com.example.ecom.mapper.CommentMapper;
import com.example.ecom.model.Comment;
import com.example.ecom.model.Product;
import com.example.ecom.model.User;
import com.example.ecom.repository.CommentRepository;
import com.example.ecom.repository.ProductRepository;
import com.example.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;


    public CommentDTO addComment(Long productId, Long userId, CommentDTO commentDTO) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product Not found"));
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Not found"));
        Comment comment = commentMapper.toEntity(commentDTO);

        comment.setProduct(product);
        comment.setUser(user);

        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toDTO(savedComment);
    }

    public List<CommentDTO> getCommentsByProduct(Long productId) {

        List<Comment> comments = commentRepository.findByProductId(productId);
        return comments.stream().map(commentMapper::toDTO).collect(Collectors.toList());
    }


}

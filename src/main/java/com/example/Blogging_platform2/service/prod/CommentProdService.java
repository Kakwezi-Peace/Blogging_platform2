package com.example.Blogging_platform2.service.prod;

import com.example.Blogging_platform2.exception.CommentNotFoundException;
import com.example.Blogging_platform2.model.Comment;
import com.example.Blogging_platform2.repository.CommentRepository;
import com.example.Blogging_platform2.service.inter_face.CommentServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Profile("prod")
public class CommentProdService implements CommentServices {
    private final CommentRepository repo;

    public CommentProdService(CommentRepository repo) {
        this.repo = repo;
    }

@Override
    public List<Comment> getCommentsByPost(int postId) {
        return repo.findAllByPostId(postId);
    }
@Override
    public Comment getComment(int id) {
        Comment comment = repo.findById(id);
        if (comment == null) {
            throw new CommentNotFoundException(id);
        }
        return comment;
    }

@Override
    public Comment createComment(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return repo.save(comment);
    }
@Override
    public boolean deleteComment(int id) {
        return repo.delete(id) > 0;
    }
}

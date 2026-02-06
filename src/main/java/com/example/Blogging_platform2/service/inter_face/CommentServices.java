package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.Comment;

import java.util.List;

public interface CommentServices {

    public List<Comment> getCommentsByPost(int postId) ;
    public Comment getComment(int id) ;
    public Comment createComment(Comment comment);
    public boolean deleteComment(int id);
}




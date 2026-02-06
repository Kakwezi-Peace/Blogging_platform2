package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.Post;

import java.util.List;

public interface PostServices {

    public List<Post> getAllPosts();
    public Post getPostById(int id, Integer userId) ;
    public Post createPost(Post post, int userId) ;
    public void updatePost(int id, Post updatedPost, int userId) ;
    public boolean deletePost(int id, int userId);










}

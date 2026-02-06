package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.PostView;

import java.util.List;

public interface PostViewServices {

    public List<PostView> getViewsByPost(int postId) ;
    public PostView getView(int id) ;
    public PostView createView(PostView view) ;
    public boolean deleteView(int id) ;




}

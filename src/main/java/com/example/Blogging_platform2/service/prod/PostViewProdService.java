package com.example.Blogging_platform2.service.prod;

import com.example.Blogging_platform2.exception.PostViewNotFoundException;
import com.example.Blogging_platform2.model.PostView;
import com.example.Blogging_platform2.repository.PostViewRepository;
import com.example.Blogging_platform2.service.inter_face.PostViewServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Profile("prod")
public class PostViewProdService implements PostViewServices {

    private final PostViewRepository repo;


    public PostViewProdService(PostViewRepository repo) {
        this.repo = repo;
    }
@Override
    public List<PostView> getViewsByPost(int postId) {
        return repo.findByPostId(postId);
    }
@Override
    public PostView getView(int id) {
        PostView view = repo.findById(id);
        if (view == null) {
            throw new PostViewNotFoundException(id);
        }
        return view;
    }

@Override
    public PostView createView(PostView view) {
        view.setViewedAt(LocalDateTime.now());
        return repo.save(view);
    }
@Override
    public boolean deleteView(int id) {
        return repo.delete(id) > 0;
    }

















}

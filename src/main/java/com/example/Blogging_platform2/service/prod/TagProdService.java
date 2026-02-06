package com.example.Blogging_platform2.service.prod;

import com.example.Blogging_platform2.exception.TagNotFoundException;
import com.example.Blogging_platform2.model.Tag;
import com.example.Blogging_platform2.repository.TagRepository;
import com.example.Blogging_platform2.service.inter_face.TagServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("Prod")
public class TagProdService implements TagServices {

    private final TagRepository repo;

    public TagProdService(TagRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Tag> getAllTags() {
        return repo.findAll();
    }

    @Override
    public Tag getTag(int id) {
        Tag tag = repo.findById(id);
        if (tag == null) {
            throw new TagNotFoundException(id);
        }
        return tag;
    }

    @Override
    public Tag createTag(Tag tag) {
        return repo.save(tag);
    }

    @Override
    public boolean deleteTag(int id) {
        return repo.delete(id) > 0;
    }

}

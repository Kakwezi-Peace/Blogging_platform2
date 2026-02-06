package com.example.Blogging_platform2.service.inter_face;

import com.example.Blogging_platform2.model.Tag;

import java.util.List;

public interface TagServices {

    public List<Tag> getAllTags();
    public Tag getTag(int id) ;
    public Tag createTag(Tag tag) ;
    public boolean deleteTag(int id) ;

}

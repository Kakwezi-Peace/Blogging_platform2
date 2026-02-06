package com.example.Blogging_platform2.repository;

import com.example.Blogging_platform2.model.Tag;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class TagRepository {

    private final JdbcTemplate jdbc;

    public TagRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Tag> findAll() {
        return jdbc.query("SELECT * FROM tags", new BeanPropertyRowMapper<>(Tag.class));
    }

    public Tag findById(int id) {
        List<Tag> tags = jdbc.query("SELECT * FROM tags WHERE id = ?",
                new BeanPropertyRowMapper<>(Tag.class), id);
        return tags.isEmpty() ? null : tags.get(0);
    }

// to return ID from the db
    public Tag save(Tag tag) {

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO tags (name) VALUES (?)", new String[]{"id"} // column(s) that will return generated keys
            );
            ps.setString(1, tag.getName());
            return ps;
        }, keyHolder); // Retrieve the generated ID and set it on the object
         Number key = keyHolder.getKey();
         if (key != null) { tag.setId(key.intValue()); } return tag;
    }
    public int delete(int id) {
        return jdbc.update("DELETE FROM tags WHERE id = ?", id);
    }

    public Tag update(int id,String name) {
        int rowsAffected= jdbc.update("UPDATE tags set name =? WHERE id=?",name, id);

        if (rowsAffected>0) return new Tag(id,name) ;
        return null;
    }
}
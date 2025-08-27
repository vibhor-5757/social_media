package com.vibhor.RestApi.RestApi.repository;

import com.vibhor.RestApi.RestApi.Models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {
    Post findByUserIdAndId(int userId, int postId);

    void deleteByUserIdAndId(int userId, int postId);


//    List<Post> findByUserId(int userId);
//
//    void deleteByIdAndUserId(int postId, int userId);
//
//    @Query("SELECT p FROM Post p WHERE p.description LIKE %:keyword%")
//    List<Post> findByDescriptionContaining(@Param("keyword") String keyword);
}

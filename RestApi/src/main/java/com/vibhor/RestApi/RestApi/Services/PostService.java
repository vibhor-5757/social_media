package com.vibhor.RestApi.RestApi.Services;


import com.vibhor.RestApi.RestApi.Models.Post;
import com.vibhor.RestApi.RestApi.repository.PostRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    private final PostRepository postRepo;

    public PostService(PostRepository postRepo) {
        this.postRepo = postRepo;
    }

    public Post findPostByUserAndPostId(int userId, int postId) {
        return postRepo.findByUserIdAndId(userId, postId);
    }

    @Transactional
    public Post save(Post post) {
        return postRepo.save(post);
    }

    @Transactional
    public void deleteByUserAndPostId(int userId, int postId) {
        postRepo.deleteByUserIdAndId(userId, postId);
    }
}

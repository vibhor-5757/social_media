package com.vibhor.RestApi.RestApi.Controllers;

import com.vibhor.RestApi.RestApi.Models.Post;
import com.vibhor.RestApi.RestApi.Models.User;
import com.vibhor.RestApi.RestApi.Services.PostService;
import com.vibhor.RestApi.RestApi.Services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class postController {
    private final UserService userService;
    private final PostService postService;

    public postController(UserService userService, PostService postService) {
        this.userService = userService;
        this.postService = postService;
    }

    @GetMapping("/users/{id}/posts")
    public List<Post> getAllUserPosts(@PathVariable int id){
        return userService.findUserById(id).getPosts();
    }

    @GetMapping("/users/{userId}/posts/{postId}")
    public Post getPost(@PathVariable int userId, @PathVariable int postId){
        return postService.findPostByUserAndPostId(userId, postId);
    }

    @PostMapping("/users/{id}/posts")
    public Post createPost(@PathVariable int id, @RequestBody Post post){
        User user = userService.findUserById(id);
        if(user==null){
            System.out.println("User does not exist");
        }
        post.setUser(user);
        return postService.save(post);
    }

    @PutMapping("/users/{userId}/posts/{postId}")
    public Post updatePost(@PathVariable int userId, @PathVariable int postId, @RequestBody Post postDetails){
        Post post = postService.findPostByUserAndPostId(userId, postId);
        if(post==null){
            System.out.println("Post does not exist");
        }
        post.setDate(postDetails.getDate());
        post.setDescription(postDetails.getDescription());
        return postService.save(post);
    }

    @DeleteMapping("/users/{userId}/posts/{postId}")
    public void deletePost(@PathVariable int userId, @PathVariable int postId){
        postService.deleteByUserAndPostId(userId, postId);
    }
}

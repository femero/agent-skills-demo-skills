package dev.sivalabs.demo.api;

import dev.sivalabs.demo.domain.PagedResult;
import dev.sivalabs.demo.domain.PostDto;
import dev.sivalabs.demo.domain.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
class PostController {
    private final PostService postService;

    PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    PagedResult<PostDto> getPosts(@RequestParam(name = "page", defaultValue = "1") int pageNo,
                                  @RequestParam(name = "size", defaultValue = "10") int size) {
        return postService.getPosts(pageNo, size);
    }
}

package dev.sivalabs.demo.domain;

import java.time.Instant;
import java.util.List;

public record PostDto(
        Long id,
        String title,
        String content,
        Instant createdAt,
        List<CommentDto> comments) {

    public static PostDto from(Post post) {
        List<CommentDto> comments = post.getComments().stream()
                .map(CommentDto::from)
                .toList();
        return new PostDto(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                comments);
    }
}

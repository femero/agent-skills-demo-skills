package dev.sivalabs.demo.domain;

import java.time.Instant;

public record CommentDto(
        Long id,
        String content,
        Instant createdAt) {

    public static CommentDto from(Comment comment) {
        return new CommentDto(
                comment.getId(),
                comment.getContent(),
                comment.getCreatedAt());
    }
}

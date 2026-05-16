package dev.sivalabs.demo.domain;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public PagedResult<PostDto> getPosts(int pageNo, int size) {
        Pageable pageable = PageRequest.of(pageNo <= 0 ? 0 : pageNo - 1, size, Sort.by(Sort.Direction.ASC, "id"));
        Page<Long> idPage = postRepository.findPostIds(pageable);
        if (idPage.isEmpty()) {
            return PagedResult.from(Page.empty(pageable));
        }
        List<Post> posts = postRepository.findAllByIdInWithComments(idPage.getContent());
        Page<PostDto> postDtoPage = new PageImpl<>(posts, pageable, idPage.getTotalElements()).map(PostDto::from);
        return PagedResult.from(postDtoPage);
    }
}

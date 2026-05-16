package dev.sivalabs.demo.domain;

import java.util.Collection;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("select p.id from Post p order by p.id asc")
    Page<Long> findPostIds(Pageable pageable);

    @Query("select distinct p from Post p left join fetch p.comments where p.id in :ids order by p.id asc")
    List<Post> findAllByIdInWithComments(@Param("ids") Collection<Long> ids);
}

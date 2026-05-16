---
name: spring-data-jpa-skill
description: Implement persistence layer using Spring Data JPA in Spring Boot applications.
---

Follow the below principles when using Spring Data JPA:

1. Turn off OSIV Filter by adding the configuration property `spring.jpa.open-in-view=false`.
2. Disable in-memory pagination by adding the configuratioin property `spring.jpa.properties.hibernate.query.fail_on_pagination_over_collection_fetch=true`
3. Avoid N + 1 SELECT Issue: While loading an associated entity collection, use "join fetch" to load the associated child collection in a single query.
4. Avoid In-Memory Pagination Issue: While loading a paginated list of entities along with their associated child collection, implement the logic as follows:
    * First, load only the ID's of parent entities using pagination
    * Using a separate query, load a list of parent entities along with their child collections using join fetch for the paginated collection of IDs.
    * Assemble the paginated result from the paginated ID's and list of entities


## Pagination while loading Child Collection Example:

**PostRepository.java**

```java
public interface PostRepository extends JpaRepository<Post, Long> {
    @Query("select p.id from Post p order by p.id")
    Page<Long> findPostIds(Pageable pageable);
    
    @Query("select distinct p from Post p left join fetch p.comments where p.id in :ids")
    List<Post> findAllByIdInWithComments(@Param("ids") Collection<Long> ids);
}
```

**PostService.java**

```java
@Service
public class PostService {
    private final PostRepository postRepository;
    
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }
    
    @Transactional(readOnly = true)
    public Page<Post> findPosts(Pageable pageable) {
        Page<Long> idPage = postRepository.findPostIds(pageable);
        if (idPage.isEmpty()) {
            return Page.empty(pageable);
        }
        List<Post> posts = postRepository.findAllByIdInWithComments(idPage.getContent());
        return new PageImpl<>(posts, pageable, idPage.getTotalElements());
    }
}
```

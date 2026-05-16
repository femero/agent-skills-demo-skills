create table posts (
    id bigserial primary key,
    title varchar(255) not null,
    content text not null,
    created_at timestamptz not null
);

create table comments (
    id bigserial primary key,
    post_id bigint not null references posts(id),
    content text not null,
    created_at timestamptz not null
);

create index idx_comments_post_id on comments(post_id);

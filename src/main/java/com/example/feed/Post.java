package com.example.feed;

public class Post {
    private String author;
    private String content;

    public Post(String author, String content){
        this.author = author;
        this.content = content;
    }

    public String getAuthor(){return author;}
    public String getContent(){return content;}
}

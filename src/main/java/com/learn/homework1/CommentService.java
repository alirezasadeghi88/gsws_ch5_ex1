package com.learn.homework1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    public void sendComment(Comment c) {
        CommentProcessor p = new CommentProcessor();
        p.setComment(c);
        p.processComment(c);
        p.validateComment(c);
        c = p.getComment();

    }

}



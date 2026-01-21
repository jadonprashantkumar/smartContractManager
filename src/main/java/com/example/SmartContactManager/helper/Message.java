package com.example.SmartContactManager.helper;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Message {

    private String content;
    private String type;


    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}

package com.example.myapplication;

public class TextNote extends Note{
    private String content;
    public void getSummary(){
        System.out.println("Title : " + getTitle());
        System.out.println("Date : " + getCreatedDate());
        System.out.println("Content : " + content);
    }
    public String getContent(){
        return content;
    }
    public void setContent(String content){
        this.content = content;
    }


}

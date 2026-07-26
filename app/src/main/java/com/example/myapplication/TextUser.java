package com.example.myapplication;

public class TextUser extends User{
    private int TextId;
    private String Title;
    private String content;

    public int getTextId() {
        return TextId;
    }
    public void setTextId(int textId) {
        TextId = textId;
    }
    public String getTitle() {
        return Title;
    }
    public void setTitle(String title) {
        Title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

}

package com.example.myapplication;

public class CheckListNote extends Note{
    private String item;
    public void getSummary(){
        System.out.println("Title : " + getTitle());
        System.out.println("Date : " + getCreatedDate());
        System.out.println("Item : " + item);
    }
    public void addItem(String item){
        this.item = item;
    }
    public String getItem(){
        return item;
    }


}

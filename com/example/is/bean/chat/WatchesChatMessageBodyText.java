package com.example.is.bean.chat;

public class WatchesChatMessageBodyText implements WatchesChatMessageBody {
    private String textContent;

    public String getTextContent() {
        return this.textContent;
    }

    public void setTextContent(String str) {
        this.textContent = str;
    }
}
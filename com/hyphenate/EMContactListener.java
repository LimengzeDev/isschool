package com.hyphenate;

public interface EMContactListener {
    void onContactAdded(String str);

    void onContactDeleted(String str);

    void onContactInvited(String str, String str2);

    void onFriendRequestAccepted(String str);

    void onFriendRequestDeclined(String str);
}
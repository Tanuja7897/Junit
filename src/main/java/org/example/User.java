package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private List<Channel> subscribedChannels;

    public User(String username) {
        this.username = username;
        this.subscribedChannels = new ArrayList<>();
    }

    public String getUsername() { return username; }

    public void subscribe(Channel channel) {
        subscribedChannels.add(channel);
    }

    public List<Channel> getSubscribedChannels() {
        return subscribedChannels;
    }
}

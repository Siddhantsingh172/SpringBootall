package com.example.dto;

public class OrderCreatedEvent {

    private Long userid;
    private Long orderuserid;
    private String username;

    public OrderCreatedEvent() {
    }

    public OrderCreatedEvent(Long userid, Long orderuserid, String username) {
        this.userid = userid;
        this.orderuserid = orderuserid;
        this.username = username;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public Long getOrderuserid() {
        return orderuserid;
    }

    public void setOrderuserid(Long orderuserid) {
        this.orderuserid = orderuserid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
package com.example.singclub.data.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "payments")
public class PaymentEntity {
    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "member_id")
    private long memberId;

    @ColumnInfo(name = "amount")
    private double amount;

    @ColumnInfo(name = "type") // "inscription" ou "mensuel"
    private String type;

    @ColumnInfo(name = "date")
    private String date;

    @ColumnInfo(name = "status") // "payé", "en retard", etc.
    private String status;

    @ColumnInfo(name = "comment")
    private String comment;

    public PaymentEntity(long memberId, double amount, String type, String date, String status, String comment) {
        this.memberId = memberId;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.status = status;
        this.comment = comment;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
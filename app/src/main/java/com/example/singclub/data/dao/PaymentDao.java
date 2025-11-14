package com.example.singclub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.singclub.data.entity.PaymentEntity;
import java.util.List;

@Dao
public interface PaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(PaymentEntity payment);

    @Update
    void update(PaymentEntity payment);

    @Delete
    void delete(PaymentEntity payment);

    @Query("SELECT * FROM payments ORDER BY date DESC")
    LiveData<List<PaymentEntity>> getAllPayments();

    @Query("SELECT * FROM payments WHERE member_id = :memberId ORDER BY date DESC")
    LiveData<List<PaymentEntity>> getPaymentsByMember(long memberId);

    @Query("SELECT * FROM payments WHERE type = :type ORDER BY date DESC")
    LiveData<List<PaymentEntity>> getPaymentsByType(String type);

    @Query("SELECT * FROM payments WHERE status = :status ORDER BY date DESC")
    LiveData<List<PaymentEntity>> getPaymentsByStatus(String status);
}
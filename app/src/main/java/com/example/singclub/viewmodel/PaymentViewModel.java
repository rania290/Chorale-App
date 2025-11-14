package com.example.singclub.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.singclub.data.dao.PaymentDao;
import com.example.singclub.data.database.AppDatabase;
import com.example.singclub.data.entity.PaymentEntity;
import java.util.List;

public class PaymentViewModel extends AndroidViewModel {
    private final PaymentDao paymentDao;
    private final LiveData<List<PaymentEntity>> allPayments;

    public PaymentViewModel(Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        paymentDao = db.paymentDao();
        allPayments = paymentDao.getAllPayments();
    }

    public LiveData<List<PaymentEntity>> getAllPayments() {
        return allPayments;
    }

    public LiveData<List<PaymentEntity>> getPaymentsByMember(long memberId) {
        return paymentDao.getPaymentsByMember(memberId);
    }

    public void insert(PaymentEntity payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> paymentDao.insert(payment));
    }

    public void update(PaymentEntity payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> paymentDao.update(payment));
    }

    public void delete(PaymentEntity payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> paymentDao.delete(payment));
    }
}
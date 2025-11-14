package com.example.singclub.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.singclub.data.dao.MemberDao;
import com.example.singclub.data.database.AppDatabase;
import com.example.singclub.data.entity.MemberEntity;
import java.util.List;

public class MemberViewModel extends AndroidViewModel {
    private final MemberDao memberDao;
    private final LiveData<List<MemberEntity>> allMembers;

    public MemberViewModel(Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        memberDao = db.memberDao();
        allMembers = memberDao.getAllMembers();
    }

    public LiveData<List<MemberEntity>> getAllMembers() {
        return allMembers;
    }

    public void insert(MemberEntity member) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            memberDao.insert(member);
        });
    }

    public void update(MemberEntity member) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            memberDao.update(member);
        });
    }

    public void delete(MemberEntity member) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            memberDao.delete(member);
        });
    }

    public LiveData<MemberEntity> getMemberById(long id) {
        return memberDao.getMemberById(id);
    }

    public LiveData<List<MemberEntity>> getMembersByVoiceType(String voiceType) {
        return memberDao.getMembersByVoiceType(voiceType);
    }
}
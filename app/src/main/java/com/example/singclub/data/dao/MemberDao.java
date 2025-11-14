package com.example.singclub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.singclub.data.entity.MemberEntity;

import java.util.List;

@Dao
public interface MemberDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(MemberEntity member);

    @Update
    void update(MemberEntity member);

    @Delete
    void delete(MemberEntity member);

    @Query("SELECT * FROM members ORDER BY name ASC")
    LiveData<List<MemberEntity>> getAllMembers();

    @Query("SELECT * FROM members WHERE id = :id")
    LiveData<MemberEntity> getMemberById(long id);

    @Query("DELETE FROM members WHERE id = :id")
    void deleteById(long id);

    @Query("SELECT * FROM members WHERE voice_type = :voiceType ORDER BY name ASC")
    LiveData<List<MemberEntity>> getMembersByVoiceType(String voiceType);
}
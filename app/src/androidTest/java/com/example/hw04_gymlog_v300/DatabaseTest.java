package com.example.hw04_gymlog_v300;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.hw04_gymlog_v300.database.GymLogDAO;
import com.example.hw04_gymlog_v300.database.GymLogDatabase;
import com.example.hw04_gymlog_v300.database.entities.GymLog;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;


@RunWith(AndroidJUnit4.class)
public class DatabaseTest {

    private GymLogDatabase db;
    private GymLogDAO gymLogDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, GymLogDatabase.class).allowMainThreadQueries().build();
        gymLogDao = db.gymLogDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    @Test
    public void insertLog_andReadItBack() {
        GymLog log = new GymLog("Bench", 135.0, 8, 1);
        gymLogDao.insert(log);

        List<GymLog> logs = gymLogDao.getAllRecords();
        assertEquals(1, logs.size());
    }
}
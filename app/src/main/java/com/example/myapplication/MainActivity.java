package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        User User1 = new User();
        User1.setUserId("6812247016");
        User1.setUsername("Phee");
        User1.setEmail("pamot.c68@psru.ac.th");
        User1.setPassword("123456");
        User1.getSummary();
        User1.login();
        TextNote note1 = new TextNote();
        note1.setTitle("lab4");
        note1.setCreatedDate("26/07/2026");
        note1.setContent("CPE68");
        note1.getSummary();
        CheckListNote list1 = new CheckListNote();
        list1.setTitle("Task Pamote");
        list1.setCreatedDate("26/07/2026");
        list1.addItem("Program");
        list1.getSummary();
        User1.logout();
    }
}
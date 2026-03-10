package com.example.studentmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Student> studentList;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        studentList = new ArrayList<>();

        // tạo 10 sinh viên
        studentList.add(new Student(1,"Nguyen Van A","a@gmail.com"));
        studentList.add(new Student(2,"Nguyen Van B","b@gmail.com"));
        studentList.add(new Student(3,"Nguyen Van C","c@gmail.com"));
        studentList.add(new Student(4,"Nguyen Van D","d@gmail.com"));
        studentList.add(new Student(5,"Nguyen Van E","e@gmail.com"));
        studentList.add(new Student(6,"Nguyen Van F","f@gmail.com"));
        studentList.add(new Student(7,"Nguyen Van G","g@gmail.com"));
        studentList.add(new Student(8,"Nguyen Van H","h@gmail.com"));
        studentList.add(new Student(9,"Nguyen Van I","i@gmail.com"));
        studentList.add(new Student(10,"Nguyen Van K","k@gmail.com"));

        adapter = new StudentAdapter(studentList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

    }
}
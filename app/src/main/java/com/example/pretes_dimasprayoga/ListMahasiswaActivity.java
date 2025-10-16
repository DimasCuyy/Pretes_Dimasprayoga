package com.example.pretes_dimasprayoga;

import androidx.appcompat.app.AppCompatActivity; import androidx.recyclerview.widget.LinearLayoutManager; import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;

import com.example.pretes_dimasprayoga.adapter.MahasiswaAdapter;
import com.example.pretes_dimasprayoga.model.Mahasiswa;
import java.util.ArrayList;
public class ListMahasiswaActivity extends AppCompatActivity {  private RecyclerView recyclerView;
    private MahasiswaAdapter adapter;
    private ArrayList<Mahasiswa> studentsArrayList;  private DBHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {  super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_mahasiswa);
        recyclerView = (RecyclerView) findViewById(R.id.rview);  adapter = new MahasiswaAdapter(this);
        dbHelper = new DBHelper(this);
        studentsArrayList = dbHelper.getAllUsers();  adapter.setListStudents(studentsArrayList);
        RecyclerView.LayoutManager layoutManager = new  LinearLayoutManager(ListMahasiswaActivity.this);  recyclerView.setLayoutManager(layoutManager);  recyclerView.setAdapter(adapter);
    }
    @Override
    protected void onResume() {
        super.onResume();
        studentsArrayList = dbHelper.getAllUsers();  adapter.setListStudents(studentsArrayList);  adapter.notifyDataSetChanged();
    }
}

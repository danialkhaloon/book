package com.example.assignment3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    FirebaseFirestore db;
    List<Book> list = new ArrayList<>();
    BookAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        RecyclerView rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookAdapter(list);
        rv.setAdapter(adapter);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            Map<String,Object> book = new HashMap<>();
            book.put("title",((EditText)findViewById(R.id.etTitle)).getText().toString());
            book.put("author",((EditText)findViewById(R.id.etAuthor)).getText().toString());
            book.put("isbn",((EditText)findViewById(R.id.etISBN)).getText().toString());
            book.put("year",((EditText)findViewById(R.id.etYear)).getText().toString());
            db.collection("books").add(book);
        });

        db.collection("books").addSnapshotListener((s,e)->{
            list.clear();
            for(DocumentSnapshot d:s){
                Book b1=d.toObject(Book.class);
                b1.id=d.getId();
                list.add(b1);
            }
            adapter.notifyDataSetChanged();
        });
    }
}
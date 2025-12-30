package com.example.assignment3;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    List<Book> bookList;
    FirebaseFirestore db;

    public BookAdapter(List<Book> bookList) {
        this.bookList = bookList;
        db = FirebaseFirestore.getInstance();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {

        Book book = bookList.get(position);

        holder.tvTitle.setText("Title: " + book.title);
        holder.tvAuthor.setText("Author: " + book.author);


        holder.btnDelete.setOnClickListener(v -> {
            db.collection("books")
                    .document(book.id)
                    .delete()
                    .addOnSuccessListener(a ->
                            Toast.makeText(v.getContext(),
                                    "Book Deleted", Toast.LENGTH_SHORT).show());
        });

        holder.btnUpdate.setOnClickListener(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("title", book.title + " (Updated)");

            db.collection("books")
                    .document(book.id)
                    .update(map)
                    .addOnSuccessListener(a ->
                            Toast.makeText(v.getContext(),
                                    "Book Updated", Toast.LENGTH_SHORT).show());
        });
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvAuthor;
        Button btnDelete, btnUpdate;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
        }
    }
}
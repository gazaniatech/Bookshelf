package com.example.bookshelf;

// Standard Android Imports
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Explicit imports for your custom classes to fix the "Cannot resolve" errors
import com.example.bookshelf.AppDatabase;
import com.example.bookshelf.Book;
import com.example.bookshelf.BookAdapter;
import com.example.bookshelf.AddEditActivity;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private BookAdapter adapter;
    private TextView tvTotalCount;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Database
        db = AppDatabase.getInstance(this);

        // Setup UI elements
        tvTotalCount = findViewById(R.id.tvTotalCount);
        etSearch = findViewById(R.id.etSearch);
        Button btnAddBook = findViewById(R.id.btnAddBook);
        Button btnSearch = findViewById(R.id.btnSearch);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookAdapter();
        recyclerView.setAdapter(adapter);

        // Load initial data
        loadBooks();

        // Handle "Add Book" button click
        btnAddBook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            startActivity(intent);
        });

        // Handle "Search" button click
        btnSearch.setOnClickListener(v -> {
            String query = etSearch.getText().toString().trim();
            if (query.isEmpty()) {
                loadBooks(); // If search is empty, show all books
            } else {
                searchBooks(query);
            }
        });

        // Handle clicking on a book item in the list (to edit/delete)
        adapter.setOnItemClickListener(book -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            intent.putExtra("BOOK_ID", book.getId());
            startActivity(intent);
        });
    }

    // We use onResume so the list refreshes every time we come back from Add/Edit screen
    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void loadBooks() {
        List<Book> books = db.bookDao().getAllBooks();
        adapter.setBooks(books);
        updateTotalCount();
    }

    private void searchBooks(String query) {
        List<Book> books = db.bookDao().searchBooksByTitle(query);
        adapter.setBooks(books);
        tvTotalCount.setText("Total Found: " + books.size());
    }

    private void updateTotalCount() {
        int count = db.bookDao().getBookCount();
        tvTotalCount.setText("Total Books: " + count);
    }
}
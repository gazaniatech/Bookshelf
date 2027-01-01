package com.example.bookshelf;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddEditActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etYear;
    private CheckBox cbAvailable;
    private AppDatabase db;
    private int bookId = -1; // -1 means we are adding a new book, not editing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        db = AppDatabase.getInstance(this);

        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etYear = findViewById(R.id.etYear);
        cbAvailable = findViewById(R.id.cbAvailable);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);

        // Check if we are editing an existing book
        if (getIntent().hasExtra("BOOK_ID")) {
            bookId = getIntent().getIntExtra("BOOK_ID", -1);
            loadBookForEditing(bookId);
            setTitle("Edit Book");
            btnDelete.setVisibility(View.VISIBLE); // Show delete button only when editing
        } else {
            setTitle("Add New Book");
        }

        // Handle Save button click
        btnSave.setOnClickListener(v -> saveBook());

        // Handle Delete button click (With AlertDialog confirmation)
        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Book")
                    .setMessage("Are you sure you want to delete this book?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        // Find the book and delete it
                        for (Book b : db.bookDao().getAllBooks()) {
                            if (b.getId() == bookId) {
                                db.bookDao().delete(b);
                                break;
                            }
                        }
                        Toast.makeText(this, "Book Deleted!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void loadBookForEditing(int id) {
        for (Book b : db.bookDao().getAllBooks()) {
            if (b.getId() == id) {
                etTitle.setText(b.getTitle());
                etAuthor.setText(b.getAuthor());
                etYear.setText(String.valueOf(b.getYearPublished()));
                cbAvailable.setChecked(b.isAvailable());
                break;
            }
        }
    }

    private void saveBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String yearStr = etYear.getText().toString().trim();
        boolean isAvailable = cbAvailable.isChecked();

        // Input Rules Validation from the Whiteboard
        if (title.isEmpty() || author.isEmpty() || yearStr.isEmpty()) {
            Toast.makeText(this, "No empty fields allowed!", Toast.LENGTH_SHORT).show();
            return;
        }

        int year = Integer.parseInt(yearStr);
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);

        if (year < 1000 || year > currentYear) {
            Toast.makeText(this, "Year must be between 1000 and " + currentYear, Toast.LENGTH_LONG).show();
            return;
        }

        // If validation passes, save to database
        Book book = new Book(title, author, year, isAvailable);

        if (bookId == -1) {
            // Insert new book
            db.bookDao().insert(book);
            Toast.makeText(this, "Book Added!", Toast.LENGTH_SHORT).show();
        } else {
            // Update existing book
            book.setId(bookId);
            db.bookDao().update(book);
            Toast.makeText(this, "Book Updated!", Toast.LENGTH_SHORT).show();
        }

        finish(); // Close this screen and go back to MainActivity
    }
}
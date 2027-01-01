package com.example.bookshelf;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private List<Book> bookList = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Book book);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book currentBook = bookList.get(position);
        holder.tvTitle.setText(currentBook.getTitle());
        holder.tvAuthor.setText("By: " + currentBook.getAuthor());
        holder.tvYear.setText("Year: " + currentBook.getYearPublished());

        if (currentBook.isAvailable()) {
            holder.tvAvailable.setText("Available");
            holder.tvAvailable.setTextColor(0xFF4CAF50); // Green
        } else {
            holder.tvAvailable.setText("Checked Out");
            holder.tvAvailable.setTextColor(0xFFF44336); // Red
        }
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    public void setBooks(List<Book> books) {
        this.bookList = books;
        notifyDataSetChanged();
    }

    public Book getBookAt(int position) {
        return bookList.get(position);
    }

    class BookViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle, tvAuthor, tvYear, tvAvailable;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvYear = itemView.findViewById(R.id.tvYear);
            tvAvailable = itemView.findViewById(R.id.tvAvailable);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(bookList.get(position));
                }
            });
        }
    }
}

package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.ReviewsAdapter;
import com.dombo.xhalungaapp.models.Review;
import java.util.ArrayList;
import java.util.List;

public class ReviewsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewReviews;
    private RatingBar ratingBarAverage;
    private TextView tvAverageRating, tvTotalReviews;
    private List<Review> reviews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reviews);

        initializeComponents();
        loadReviews();
    }

    private void initializeComponents() {
        recyclerViewReviews = findViewById(R.id.recyclerViewReviews);
        ratingBarAverage = findViewById(R.id.ratingBarAverage);
        tvAverageRating = findViewById(R.id.tvAverageRating);
        tvTotalReviews = findViewById(R.id.tvTotalReviews);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Avaliações");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        recyclerViewReviews.setLayoutManager(new LinearLayoutManager(this));
        reviews = new ArrayList<>();
    }

    private void loadReviews() {
        // TODO: Carregar avaliações do banco de dados
        reviews.clear();

        Review review1 = new Review();
        review1.setClienteNome("João Silva");
        review1.setRating(5);
        review1.setComentario("Excelente comida e atendimento! Frango à Zambeziana maravilhoso.");
        reviews.add(review1);

        Review review2 = new Review();
        review2.setClienteNome("Maria Santos");
        review2.setRating(4);
        review2.setComentario("Muito bom, mas o tempo de espera foi um pouco longo.");
        reviews.add(review2);

        Review review3 = new Review();
        review3.setClienteNome("Carlos Mendes");
        review3.setRating(5);
        review3.setComentario("Melhor restaurante moçambicano da cidade! Recomendo.");
        reviews.add(review3);

        // Calcular média
        double average = calculateAverageRating();
        ratingBarAverage.setRating((float) average);
        tvAverageRating.setText(String.format("%.1f", average));
        tvTotalReviews.setText(reviews.size() + " avaliações");

        ReviewsAdapter adapter = new ReviewsAdapter(reviews);
        recyclerViewReviews.setAdapter(adapter);
    }

    private double calculateAverageRating() {
        if (reviews.isEmpty()) return 0.0;

        double sum = 0.0;
        for (Review review : reviews) {
            sum += review.getRating();
        }
        return sum / reviews.size();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

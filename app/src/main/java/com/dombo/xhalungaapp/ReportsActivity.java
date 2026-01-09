/*
package com.dombo.xhalungaapp;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.NumberFormat;
import java.util.*;

public class ReportsActivity extends AppCompatActivity {

    private BarChart barChartSales;
    private PieChart pieChartCategories;
    private TextView tvTotalRevenue, tvTotalOrders, tvAverageOrder, tvPendingOrders;
    private Spinner spinnerTimeRange, spinnerRestaurant;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private String selectedRestaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupSpinners();
        loadReportData();
    }

    private void initializeComponents() {
        barChartSales = findViewById(R.id.barChartSales);
        pieChartCategories = findViewById(R.id.pieChartCategories);
        tvTotalRevenue = findViewById(R.id.tvTotalRevenue);
        tvTotalOrders = findViewById(R.id.tvTotalOrders);
        tvAverageOrder = findViewById(R.id.tvAverageOrder);
        tvPendingOrders = findViewById(R.id.tvPendingOrders);
        spinnerTimeRange = findViewById(R.id.spinnerTimeRange);
        spinnerRestaurant = findViewById(R.id.spinnerRestaurant);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Relatórios e Estatísticas");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        setupCharts();
    }

    private void setupSpinners() {
        // Spinner de período
        String[] timeRanges = {"Hoje", "Últimos 7 dias", "Últimos 30 dias", "Últimos 3 meses", "Este ano"};
        ArrayAdapter<String> timeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, timeRanges);
        timeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTimeRange.setAdapter(timeAdapter);

        // Spinner de restaurantes
        List<com.dombo.xhalungaapp.models.Restaurant> restaurants = new ArrayList<>();
        if (sessionManager.getTipoUsuario().equals("admin")) {
            restaurants = databaseHelper.getAllRestaurants();
        } else {
            restaurants = databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        }

        List<String> restaurantNames = new ArrayList<>();
        restaurantNames.add("Todos os Restaurantes");
        List<String> restaurantIds = new ArrayList<>();
        restaurantIds.add("all");

        for (com.dombo.xhalungaapp.models.Restaurant restaurant : restaurants) {
            restaurantNames.add(restaurant.getName());
            restaurantIds.add(restaurant.getId());
        }

        ArrayAdapter<String> restaurantAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, restaurantNames);
        restaurantAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRestaurant.setAdapter(restaurantAdapter);

        spinnerTimeRange.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                loadReportData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerRestaurant.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position > 0) {
                    selectedRestaurantId = restaurantIds.get(position);
                } else {
                    selectedRestaurantId = "all";
                }
                loadReportData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupCharts() {
        setupBarChart();
        setupPieChart();
    }

    private void setupBarChart() {
        barChartSales.getDescription().setEnabled(false);
        barChartSales.setDrawGridBackground(false);
        barChartSales.setDrawBarShadow(false);
        barChartSales.setDrawValueAboveBar(true);

        XAxis xAxis = barChartSales.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);

        barChartSales.getAxisLeft().setDrawGridLines(true);
        barChartSales.getAxisRight().setEnabled(false);
        barChartSales.getLegend().setEnabled(false);
    }

    private void setupPieChart() {
        pieChartCategories.getDescription().setEnabled(false);
        pieChartCategories.setDrawHoleEnabled(true);
        pieChartCategories.setHoleColor(Color.WHITE);
        pieChartCategories.setTransparentCircleColor(Color.WHITE);
        pieChartCategories.setTransparentCircleAlpha(110);
        pieChartCategories.setHoleRadius(58f);
        pieChartCategories.setTransparentCircleRadius(61f);
        pieChartCategories.setDrawCenterText(true);
        pieChartCategories.setRotationAngle(0);
        pieChartCategories.setRotationEnabled(true);
        pieChartCategories.setHighlightPerTapEnabled(true);
    }

    private void loadReportData() {
        // Dados reais do banco de dados
        double totalRevenue = calculateTotalRevenue();
        int totalOrders = calculateTotalOrders();
        int pendingOrders = calculatePendingOrders();
        double averageOrder = totalOrders > 0 ? totalRevenue / totalOrders : 0;

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "MZ"));
        format.setMaximumFractionDigits(2);

        tvTotalRevenue.setText("Receita Total: " + format.format(totalRevenue));
        tvTotalOrders.setText("Total de Pedidos: " + totalOrders);
        tvAverageOrder.setText("Ticket Médio: " + format.format(averageOrder));
        tvPendingOrders.setText("Pedidos Pendentes: " + pendingOrders);

        loadSalesChartData();
        loadCategoriesChartData();
    }

    private double calculateTotalRevenue() {
        // Em produção, calcular baseado no período e restaurante selecionado
        if (selectedRestaurantId != null && !selectedRestaurantId.equals("all")) {
            return databaseHelper.getTotalRevenue(selectedRestaurantId);
        } else {
            // Para múltiplos restaurantes, somar a receita de todos
            double total = 0;
            List<com.dombo.xhalungaapp.models.Restaurant> restaurants;
            if (sessionManager.getTipoUsuario().equals("admin")) {
                restaurants = databaseHelper.getAllRestaurants();
            } else {
                restaurants = databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
            }

            for (com.dombo.xhalungaapp.models.Restaurant restaurant : restaurants) {
                total += databaseHelper.getTotalRevenue(restaurant.getId());
            }
            return total;
        }
    }

    private int calculateTotalOrders() {
        // Implementação similar à calculateTotalRevenue
        return 342; // Valor simulado por enquanto
    }

    private int calculatePendingOrders() {
        if (selectedRestaurantId != null && !selectedRestaurantId.equals("all")) {
            return databaseHelper.getPendingOrdersCount(selectedRestaurantId);
        }
        return 15; // Valor simulado por enquanto
    }

    private void loadSalesChartData() {
        // Dados reais de vendas - simulado por enquanto
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 4500f));
        entries.add(new BarEntry(1, 5200f));
        entries.add(new BarEntry(2, 4800f));
        entries.add(new BarEntry(3, 6100f));
        entries.add(new BarEntry(4, 5500f));
        entries.add(new BarEntry(5, 7200f));
        entries.add(new BarEntry(6, 6800f));

        BarDataSet dataSet = new BarDataSet(entries, "Vendas Diárias");
        dataSet.setColors(Color.parseColor("#2196F3"));
        dataSet.setValueTextColor(Color.BLACK);
        dataSet.setValueTextSize(10f);

        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.8f);
        barData.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.format("%.0f MT", value);
            }
        });

        barChartSales.setData(barData);

        // Configurar labels do eixo X
        String[] days = {"Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom"};
        XAxis xAxis = barChartSales.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(days));
        xAxis.setLabelCount(days.length);

        barChartSales.invalidate();
    }

    private void loadCategoriesChartData() {
        // Dados reais por categoria - simulado por enquanto
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(35f, "Pratos Principais"));
        entries.add(new PieEntry(25f, "Bebidas"));
        entries.add(new PieEntry(20f, "Sobremesas"));
        entries.add(new PieEntry(15f, "Aperitivos"));
        entries.add(new PieEntry(5f, "Outros"));

        PieDataSet dataSet = new PieDataSet(entries, "Vendas por Categoria");
        dataSet.setColors(new int[]{
                Color.parseColor("#FF6384"),
                Color.parseColor("#36A2EB"),
                Color.parseColor("#FFCE56"),
                Color.parseColor("#4BC0C0"),
                Color.parseColor("#9966FF")
        });
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        PieData pieData = new PieData(dataSet);
        pieData.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.format("%.0f%%", value);
            }
        });

        pieChartCategories.setData(pieData);
        pieChartCategories.invalidate();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}


 */

package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.text.HtmlCompat;
import com.dombo.xhalungaapp.utils.ReportGenerator;

public class ReportsActivity extends AppCompatActivity {

    private Button btnSalesReport, btnCategoryReport;
    private TextView tvReportContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        btnSalesReport = findViewById(R.id.btnSalesReport);
        btnCategoryReport = findViewById(R.id.btnCategoryReport);
        tvReportContent = findViewById(R.id.tvReportContent);

        setupClickListeners();
    }

    private void setupClickListeners() {
        btnSalesReport.setOnClickListener(v -> showSalesReport());
        btnCategoryReport.setOnClickListener(v -> showCategoryReport());
    }

    private void showSalesReport() {
        // Dados de exemplo
        double[] salesData = {1500.50, 2300.75, 1800.25, 2900.80, 1200.40, 2100.60};
        String[] months = {"Jan", "Fev", "Mar", "Abr", "Mai", "Jun"};
        double total = 11802.30;

        tvReportContent.setText(ReportGenerator.generateSalesReportHtml(salesData, months, total));
    }

    private void showCategoryReport() {
        // Dados de exemplo
        double[] categoryData = {4500.50, 3200.75, 2800.25, 1900.80};
        String[] categories = {"Moçambicana", "Frutos do Mar", "Churrasco", "Vegetariana"};
        double total = 12402.30;

        tvReportContent.setText(ReportGenerator.generateCategoryReportHtml(categoryData, categories, total));
    }
}

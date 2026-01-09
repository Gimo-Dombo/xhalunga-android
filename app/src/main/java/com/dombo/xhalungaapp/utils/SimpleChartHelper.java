package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;

/**
 * Classe substituta temporária para funcionalidades de gráfico
 * Permite que o projeto compile enquanto resolvemos a dependência do MPAndroidChart
 */
public class SimpleChartHelper {

    public static void showSalesChart(Context context, String title, double[] values, String[] labels) {
        StringBuilder chartData = new StringBuilder();
        chartData.append(title).append("\n\n");

        for (int i = 0; i < values.length && i < labels.length; i++) {
            chartData.append(labels[i])
                    .append(": MT ")
                    .append(String.format("%.2f", values[i]))
                    .append("\n");
        }

        showTextChart(context, "Relatório de Vendas", chartData.toString());
    }

    public static void showCategoryChart(Context context, String title, double[] values, String[] labels) {
        StringBuilder chartData = new StringBuilder();
        chartData.append(title).append("\n\n");

        double total = 0;
        for (double value : values) {
            total += value;
        }

        for (int i = 0; i < values.length && i < labels.length; i++) {
            double percentage = total > 0 ? (values[i] / total) * 100 : 0;
            chartData.append(labels[i])
                    .append(": ")
                    .append(String.format("%.1f", percentage))
                    .append("% (MT ")
                    .append(String.format("%.2f", values[i]))
                    .append(")\n");
        }

        showTextChart(context, "Relatório por Categoria", chartData.toString());
    }

    private static void showTextChart(Context context, String title, String data) {
        TextView textView = new TextView(context);
        textView.setText(data);
        textView.setPadding(32, 32, 32, 32);
        textView.setTextSize(14);
        textView.setTextColor(Color.BLACK);

        new AlertDialog.Builder(context)
                .setTitle(title)
                .setView(textView)
                .setPositiveButton("OK", null)
                .show();
    }
}
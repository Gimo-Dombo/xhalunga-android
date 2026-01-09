package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.Spanned;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReportGenerator {

    public static Spanned generateSalesReportHtml(double[] sales, String[] periods, double total) {
        StringBuilder html = new StringBuilder();
        html.append("<h2>Relatório de Vendas</h2>");
        html.append("<p><strong>Total: MT ").append(String.format("%.2f", total)).append("</strong></p>");
        html.append("<table border='1' style='width:100%; border-collapse:collapse;'>");
        html.append("<tr style='background-color:#f0f0f0;'><th>Período</th><th>Valor</th><th>Percentual</th></tr>");

        for (int i = 0; i < sales.length && i < periods.length; i++) {
            double percentage = total > 0 ? (sales[i] / total) * 100 : 0;
            String rowColor = i % 2 == 0 ? "#ffffff" : "#f9f9f9";
            html.append("<tr style='background-color:").append(rowColor).append(";'>")
                    .append("<td>").append(periods[i]).append("</td>")
                    .append("<td>MT ").append(String.format("%.2f", sales[i])).append("</td>")
                    .append("<td>").append(String.format("%.1f", percentage)).append("%</td>")
                    .append("</tr>");
        }

        html.append("</table>");
        html.append("<p><em>Gerado em: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date())).append("</em></p>");

        return Html.fromHtml(html.toString(), Html.FROM_HTML_MODE_LEGACY);
    }

    public static Spanned generateCategoryReportHtml(double[] values, String[] categories, double total) {
        StringBuilder html = new StringBuilder();
        html.append("<h2>Relatório por Categoria</h2>");
        html.append("<p><strong>Total: MT ").append(String.format("%.2f", total)).append("</strong></p>");
        html.append("<table border='1' style='width:100%; border-collapse:collapse;'>");
        html.append("<tr style='background-color:#f0f0f0;'><th>Categoria</th><th>Valor</th><th>Percentual</th></tr>");

        for (int i = 0; i < values.length && i < categories.length; i++) {
            double percentage = total > 0 ? (values[i] / total) * 100 : 0;
            String rowColor = i % 2 == 0 ? "#ffffff" : "#f9f9f9";
            html.append("<tr style='background-color:").append(rowColor).append(";'>")
                    .append("<td>").append(categories[i]).append("</td>")
                    .append("<td>MT ").append(String.format("%.2f", values[i])).append("</td>")
                    .append("<td>").append(String.format("%.1f", percentage)).append("%</td>")
                    .append("</tr>");
        }

        html.append("</table>");
        html.append("<p><em>Gerado em: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date())).append("</em></p>");

        return Html.fromHtml(html.toString(), Html.FROM_HTML_MODE_LEGACY);
    }

    public static File generateCsvReport(Context context, String[] headers, String[][] data, String filename) {
        try {
            File file = new File(context.getExternalFilesDir(null), filename);
            FileWriter writer = new FileWriter(file);

            // Escrever cabeçalho
            for (int i = 0; i < headers.length; i++) {
                writer.append(headers[i]);
                if (i < headers.length - 1) writer.append(",");
            }
            writer.append("\n");

            // Escrever dados
            for (String[] row : data) {
                for (int i = 0; i < row.length; i++) {
                    writer.append(row[i]);
                    if (i < row.length - 1) writer.append(",");
                }
                writer.append("\n");
            }

            writer.flush();
            writer.close();
            return file;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

package com.example.universitasaisyahpringsewu;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class khs extends AppCompatActivity {

    Button btnsimpanpdf;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_khs);

        btnsimpanpdf = findViewById(R.id.btnsimpanpdf);

        btnsimpanpdf.setOnClickListener(v -> buatPdfKHS());
    }

    private void buatPdfKHS() {

        PdfDocument pdfDocument = new PdfDocument();
        Paint paint = new Paint();
        Paint boldPaint = new Paint();

        boldPaint.setFakeBoldText(true);

        PdfDocument.PageInfo pageInfo =
                new PdfDocument.PageInfo.Builder(595, 842, 1).create();

        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        Canvas canvas = page.getCanvas();

        int y;

        // HEADER
        boldPaint.setTextSize(16);
        boldPaint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("UNIVERSITAS AISYAH PRINGSEWU", 297, 40, boldPaint);

        paint.setTextSize(12);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("FAKULTAS TEKNOLOGI DAN INFORMATIKA- PROGRAM STUDI TEKNIK INFORMATIKA",
                297, 64, paint);

        boldPaint.setTextSize(14);
        canvas.drawText("KARTU HASIL STUDI (KHS)", 297, 90, boldPaint);

        paint.setTextAlign(Paint.Align.LEFT);

        // DATA MAHASISWA
        paint.setTextSize(11);
        y = 130;
        canvas.drawText("Nama", 50, y, paint);
        canvas.drawText(": Lu'lu' Anjeli", 150, y, paint);

        y += 20;
        canvas.drawText("NPM", 50, y, paint);
        canvas.drawText(": 230201018", 150, y, paint);

        y += 20;
        canvas.drawText("Program Studi", 50, y, paint);
        canvas.drawText(": Teknik Informatika", 150, y, paint);

        y += 30;
        canvas.drawLine(50, y, 545, y, paint);
        y += 20;

        //  TABEL HEADER
        boldPaint.setTextSize(11);

        int xNo = 50;
        int xMatkul = 90;
        int xSKS = 380;
        int xNilai = 460;

        canvas.drawText("No", xNo, y, boldPaint);
        canvas.drawText("Mata Kuliah", xMatkul, y, boldPaint);
        canvas.drawText("SKS", xSKS, y, boldPaint);
        canvas.drawText("Nilai", xNilai, y, boldPaint);

        y += 10;
        canvas.drawLine(50, y, 545, y, paint);
        y += 20;

        //  ISI TABEL
        paint.setTextSize(11);

        String[][] data = {
                {"1", "Pemrograman Web", "3", "A"},
                {"2", "Mobile Programming 1", "3", "A"},
                {"3", "Expert System", "3", "A"},
                {"4", "Kecerdasan Digital", "3", "A"}
        };

        for (String[] row : data) {
            canvas.drawText(row[0], xNo, y, paint);
            canvas.drawText(row[1], xMatkul, y, paint);
            canvas.drawText(row[2], xSKS, y, paint);
            canvas.drawText(row[3], xNilai, y, paint);

            y += 20;
            canvas.drawLine(50, y, 545, y, paint);
            y += 10;
        }

        // FOOTER
        y += 20;
        boldPaint.setTextSize(11);
        canvas.drawText("Total SKS : 12", 90, y, boldPaint);
        canvas.drawText("IP : 3.75", 300, y, boldPaint);
        canvas.drawText("IPK : 3.68", 500, y, boldPaint);

        y += 60;
        paint.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("Pringsewu, 22 Desember 2025", 545, y, paint);
        y += 60;
        canvas.drawText("Dosen Pembimbing Akademik", 545, y, paint);

        pdfDocument.finishPage(page);

        // SIMPAN PDF
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "KHS_Lulu_Anjeli.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));


            Uri uri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".provider",
                    file
            );

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(uri, "application/pdf");
            intent.setFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(intent);

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Gagal membuat PDF", Toast.LENGTH_SHORT).show();
        }
    }
}
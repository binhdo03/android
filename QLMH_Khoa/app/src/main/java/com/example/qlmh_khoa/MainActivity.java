package com.example.qlmh_khoa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qlmh_khoa.ui.khoa.KhoaListActivity;
import com.example.qlmh_khoa.ui.monhoc.MonHocListActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnKhoa).setOnClickListener(v ->
                startActivity(new Intent(this, KhoaListActivity.class)));

        findViewById(R.id.btnMonHoc).setOnClickListener(v ->
                startActivity(new Intent(this, MonHocListActivity.class)));
    }
}

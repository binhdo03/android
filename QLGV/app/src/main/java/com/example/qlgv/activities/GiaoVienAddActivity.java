package com.example.qlgv.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qlgv.R;
import com.example.qlgv.models.GiaoVienRequest;
import com.example.qlgv.models.Khoa;
import com.example.qlgv.network.ApiClient;
import com.example.qlgv.network.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GiaoVienAddActivity extends AppCompatActivity {

    private EditText edtMaGV, edtHoTen, edtHocHam, edtHocVi, edtEmail, edtSdt, edtAnh;
    private Spinner spKhoa;
    private Button btnSave;

    private ApiService api;
    private List<Khoa> khoaList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_giao_vien_add);

        api = ApiClient.api();

        // ===== ÁNH XẠ VIEW =====
        edtMaGV = findViewById(R.id.edtMaGV);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtHocHam = findViewById(R.id.edtHocHam);
        edtHocVi = findViewById(R.id.edtHocVi);
        edtEmail = findViewById(R.id.edtEmail);
        edtSdt = findViewById(R.id.edtSdt);
        edtAnh = findViewById(R.id.edtAnh);
        spKhoa = findViewById(R.id.spKhoaAdd);
        btnSave = findViewById(R.id.btnSave);

        loadKhoa();

        btnSave.setOnClickListener(v -> addGiaoVien());
    }

    // ================= LOAD KHOA =================
    private void loadKhoa() {
        api.getAllKhoa().enqueue(new Callback<List<Khoa>>() {
            @Override
            public void onResponse(Call<List<Khoa>> call,
                                   Response<List<Khoa>> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(GiaoVienAddActivity.this,
                            "Không tải được Khoa", Toast.LENGTH_SHORT).show();
                    return;
                }

                khoaList = response.body();

                ArrayAdapter<Khoa> adapter = new ArrayAdapter<>(
                        GiaoVienAddActivity.this,
                        android.R.layout.simple_spinner_item,
                        khoaList
                );
                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item);
                spKhoa.setAdapter(adapter);
            }

            @Override
            public void onFailure(Call<List<Khoa>> call, Throwable t) {
                Toast.makeText(GiaoVienAddActivity.this,
                        "Lỗi mạng khi tải Khoa", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= ADD GIÁO VIÊN =================
    private void addGiaoVien() {
        String maGV = edtMaGV.getText().toString().trim();
        String hoTen = edtHoTen.getText().toString().trim();
        String hocHam = edtHocHam.getText().toString().trim();
        String hocVi = edtHocVi.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String sdt = edtSdt.getText().toString().trim();
        String anh = edtAnh.getText().toString().trim();

        if (maGV.isEmpty() || hoTen.isEmpty()) {
            Toast.makeText(this,
                    "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        Khoa khoa = khoaList.get(spKhoa.getSelectedItemPosition());

        GiaoVienRequest body = new GiaoVienRequest(
                maGV,
                hoTen,
                hocHam,
                hocVi,
                email,
                sdt,
                anh,
                khoa.getMaKhoa(),
                khoa.getTenKhoa()
        );

        api.addGiaoVien(body).enqueue(new Callback<Object>() {
            @Override
            public void onResponse(Call<Object> call,
                                   Response<Object> response) {
                Toast.makeText(GiaoVienAddActivity.this,
                        "Thêm giáo viên thành công", Toast.LENGTH_SHORT).show();
                finish(); // quay về danh sách
            }

            @Override
            public void onFailure(Call<Object> call, Throwable t) {
                Toast.makeText(GiaoVienAddActivity.this,
                        "Lỗi khi thêm giáo viên", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

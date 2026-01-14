package com.example.qllh.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qllh.R;
import com.example.qllh.models.Lop;
import com.example.qllh.models.Nganh;
import com.example.qllh.network.ApiClient;
import com.example.qllh.network.ApiService;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LopAddEditActivity extends AppCompatActivity {

    private EditText edtMaLop, edtTenLop, edtNienKhoa;
    private Spinner spNganh;
    private Button btnHuy, btnLuu;

    private ApiService api;

    private final List<Nganh> nganhList = new ArrayList<>();
    private ArrayAdapter<Nganh> nganhAdapter;

    private Lop editing;
    private boolean isEdit = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lop_add_edit);

        // ===== ÁNH XẠ =====
        edtMaLop = findViewById(R.id.edtMaLop);
        edtTenLop = findViewById(R.id.edtTenLop);
        edtNienKhoa = findViewById(R.id.edtNienKhoa);
        spNganh = findViewById(R.id.spNganh);
        btnHuy = findViewById(R.id.btnHuy);
        btnLuu = findViewById(R.id.btnLuu);

        api = ApiClient.getClient().create(ApiService.class);

        // ===== NHẬN DỮ LIỆU KHI SỬA =====
        editing = (Lop) getIntent().getSerializableExtra("lop");
        isEdit = (editing != null);

        if (isEdit) {
            setTitle("CẬP NHẬT LỚP");
            edtMaLop.setText(editing.getMaLop());
            edtTenLop.setText(editing.getTenLop());
            edtNienKhoa.setText(editing.getNienKhoa());
            edtMaLop.setEnabled(false);
        } else {
            setTitle("THÊM LỚP MỚI");
        }

        setupSpinner();
        loadNganh();

        btnHuy.setOnClickListener(v -> finish());
        btnLuu.setOnClickListener(v -> submit());
    }

    // =======================
    // SPINNER NGÀNH
    // =======================
    private void setupSpinner() {
        nganhAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                nganhList
        );
        nganhAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spNganh.setAdapter(nganhAdapter);
    }

    private void loadNganh() {
        api.getAllNganh().enqueue(new Callback<List<Nganh>>() {
            @Override
            public void onResponse(Call<List<Nganh>> call, Response<List<Nganh>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    nganhList.clear();
                    nganhList.addAll(response.body());
                    nganhAdapter.notifyDataSetChanged();

                    if (isEdit) {
                        setSpinnerSelectionByMaNganh(editing.getMaNganh());
                    }
                } else {
                    Toast.makeText(LopAddEditActivity.this,
                            "Không tải được danh sách ngành",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Nganh>> call, Throwable t) {
                Toast.makeText(LopAddEditActivity.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setSpinnerSelectionByMaNganh(String maNganh) {
        if (maNganh == null) return;
        for (int i = 0; i < nganhList.size(); i++) {
            if (maNganh.equals(nganhList.get(i).getMaNganh())) {
                spNganh.setSelection(i);
                break;
            }
        }
    }

    // =======================
    // LƯU (ADD / UPDATE)
    // =======================
    private void submit() {
        String maLop = edtMaLop.getText().toString().trim();
        String tenLop = edtTenLop.getText().toString().trim();
        String nienKhoa = edtNienKhoa.getText().toString().trim();

        if (TextUtils.isEmpty(maLop)) {
            edtMaLop.setError("Bắt buộc nhập mã lớp");
            return;
        }
        if (TextUtils.isEmpty(tenLop)) {
            edtTenLop.setError("Bắt buộc nhập tên lớp");
            return;
        }
        if (TextUtils.isEmpty(nienKhoa)) {
            edtNienKhoa.setError("Bắt buộc nhập niên khóa");
            return;
        }

        Nganh selected = (Nganh) spNganh.getSelectedItem();
        if (selected == null) {
            Toast.makeText(this, "Vui lòng chọn ngành", Toast.LENGTH_SHORT).show();
            return;
        }

        // ===== ĐÓNG GÓI JSON GỬI LÊN BACKEND =====
        Lop lop = new Lop();
        lop.setMaLop(maLop);
        lop.setTenLop(tenLop);
        lop.setNienKhoa(nienKhoa);

        lop.setMaNganh(selected.getMaNganh());
        lop.setTenNganh(selected.getTenNganh());

        // 🔥 CHỐT CỨNG tenKhoa (KHÔNG ĐƯỢC NULL)
        String tenKhoa = selected.getTenKhoa();
        if (tenKhoa == null || tenKhoa.trim().isEmpty()) {
            tenKhoa = "CNTT";
        }
        lop.setTenKhoa(tenKhoa);

        // DEBUG JSON (nên giữ khi test)
        Log.d("JSON_POST", new Gson().toJson(lop));

        if (isEdit) {
            doUpdate(lop);
        } else {
            doAdd(lop);
        }
    }

    // =======================
    // API
    // =======================
    private void doAdd(Lop lop) {
        api.addLop(lop).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(LopAddEditActivity.this,
                            "Thêm thành công",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(LopAddEditActivity.this,
                            "Thêm thất bại (backend reject)",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(LopAddEditActivity.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void doUpdate(Lop lop) {
        api.updateLop(lop.getMaLop(), lop).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(LopAddEditActivity.this,
                            "Cập nhật thành công",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(LopAddEditActivity.this,
                            "Cập nhật thất bại (backend reject)",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(LopAddEditActivity.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}

package com.example.qlndt.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.qlndt.R;
import com.example.qlndt.models.Khoa;
import com.example.qlndt.models.Nganh;
import com.example.qlndt.network.ApiClient;
import com.example.qlndt.network.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NganhAddEditActivity extends AppCompatActivity {

    private EditText edtMa, edtTen;
    private Spinner spKhoa;
    private Button btnXoa, btnHuy, btnLuu;
    private TextView tvTitle;

    private ApiService api;

    private final List<Khoa> khoaList = new ArrayList<>();
    private ArrayAdapter<Khoa> khoaAdapter;

    private Nganh editing;
    private boolean isEdit = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nganh_add_edit);

        edtMa = findViewById(R.id.edtMaNganh);
        edtTen = findViewById(R.id.edtTenNganh);
        spKhoa = findViewById(R.id.spKhoa);
        btnXoa = findViewById(R.id.btnXoa);
        btnHuy = findViewById(R.id.btnHuy);
        btnLuu = findViewById(R.id.btnLuu);
        tvTitle = findViewById(R.id.tvTitle);

        api = ApiClient.getClient().create(ApiService.class);

        editing = (Nganh) getIntent().getSerializableExtra("nganh");
        isEdit = editing != null;

        setupSpinner();
        loadKhoa();

        if (isEdit) {
            tvTitle.setText("CẬP NHẬT NGÀNH");
            edtMa.setText(editing.getMaNganh());
            edtTen.setText(editing.getTenNganh());
            edtMa.setEnabled(false);
            btnXoa.setVisibility(View.VISIBLE);

            btnXoa.setOnClickListener(v -> confirmDelete());
        } else {
            tvTitle.setText("THÊM NGÀNH MỚI");
        }

        btnHuy.setOnClickListener(v -> finish());
        btnLuu.setOnClickListener(v -> submit());
    }

    private void setupSpinner() {
        khoaAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                khoaList
        );
        khoaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spKhoa.setAdapter(khoaAdapter);
    }

    private void loadKhoa() {
        api.getAllKhoa().enqueue(new Callback<List<Khoa>>() {
            @Override
            public void onResponse(Call<List<Khoa>> call, Response<List<Khoa>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    khoaList.clear();
                    khoaList.addAll(response.body());
                    khoaAdapter.notifyDataSetChanged();

                    if (isEdit) {
                        setSpinnerByMaKhoa(editing.getMaKhoa());
                    }
                }
            }

            @Override
            public void onFailure(Call<List<Khoa>> call, Throwable t) {
                Toast.makeText(NganhAddEditActivity.this,
                        "Không tải được khoa",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setSpinnerByMaKhoa(String maKhoa) {
        for (int i = 0; i < khoaList.size(); i++) {
            if (maKhoa.equals(khoaList.get(i).getMaKhoa())) {
                spKhoa.setSelection(i);
                break;
            }
        }
    }

    private void submit() {
        String ma = edtMa.getText().toString().trim();
        String ten = edtTen.getText().toString().trim();

        if (TextUtils.isEmpty(ma)) {
            edtMa.setError("Bắt buộc nhập mã ngành");
            return;
        }
        if (TextUtils.isEmpty(ten)) {
            edtTen.setError("Bắt buộc nhập tên ngành");
            return;
        }

        Khoa k = (Khoa) spKhoa.getSelectedItem();
        if (k == null) {
            Toast.makeText(this, "Chọn khoa", Toast.LENGTH_SHORT).show();
            return;
        }

        Nganh n = new Nganh();
        n.setMaNganh(ma);
        n.setTenNganh(ten);
        n.setMaKhoa(k.getMaKhoa());

        if (isEdit) {
            doUpdate(n);
        } else {
            doAdd(n);
        }
    }

    private void doAdd(Nganh n) {
        api.addNganh(n).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Thêm thành công",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Thêm thất bại",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(NganhAddEditActivity.this,
                        "Lỗi mạng",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void doUpdate(Nganh n) {
        api.updateNganh(n.getMaNganh(), n).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Cập nhật thành công",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Cập nhật thất bại",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(NganhAddEditActivity.this,
                        "Lỗi mạng",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận")
                .setMessage("Bạn có chắc muốn xóa ngành này?")
                .setPositiveButton("Xóa", (d, w) -> doDelete())
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void doDelete() {
        api.deleteNganh(editing.getMaNganh()).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Đã xóa",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(NganhAddEditActivity.this,
                            "Xóa thất bại",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(NganhAddEditActivity.this,
                        "Lỗi mạng",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}

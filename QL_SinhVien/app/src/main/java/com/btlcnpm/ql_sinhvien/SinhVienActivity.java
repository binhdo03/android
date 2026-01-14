package com.btlcnpm.ql_sinhvien;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.btlcnpm.ql_sinhvien.api.RetrofitClient;
import com.btlcnpm.ql_sinhvien.model.SinhVien;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SinhVienActivity extends AppCompatActivity {

    EditText edtMa, edtTen, edtNam, edtLop, edtTimKiem;
    Button btnThem, btnLuu, btnHuy, btnXoa, btnThoat, btnChonAnh;
    ImageView imgAnh;
    ListView lvSinhVien;

    List<SinhVien> listGoc = new ArrayList<>();
    List<SinhVien> listHienTai = new ArrayList<>();
    List<String> listStringHienThi = new ArrayList<>();

    ArrayAdapter<String> adapter;
    String selectedImageUri = "";

    SinhVien sinhVienDangChon = null;

    ActivityResultLauncher<String> imagePickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sinh_vien);

        AnhXa();
        CauHinhBoChonAnh();
        CaiDatListView();
        GetDanhSach();
        XuLySuKien();
    }

    private void AnhXa() {
        edtMa = findViewById(R.id.edtMaSV);
        edtTen = findViewById(R.id.edtHoTen);
        edtNam = findViewById(R.id.edtNamSinh);
        edtLop = findViewById(R.id.edtLop);
        edtTimKiem = findViewById(R.id.edtTimKiem);

        btnThem = findViewById(R.id.btnThem);
        btnLuu = findViewById(R.id.btnLuu);
        btnHuy = findViewById(R.id.btnHuy);
        btnXoa = findViewById(R.id.btnXoa);
        btnThoat = findViewById(R.id.btnThoat);
        btnChonAnh = findViewById(R.id.btnChonAnh);

        imgAnh = findViewById(R.id.imgAnh);
        lvSinhVien = findViewById(R.id.lvSinhVien);

        btnLuu.setEnabled(false);
        btnXoa.setEnabled(false);
    }

    private void CauHinhBoChonAnh() {
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        selectedImageUri = uri.toString();
                        Glide.with(this).load(uri).into(imgAnh);
                    }
                }
        );
    }

    private void CaiDatListView() {
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listStringHienThi
        );
        lvSinhVien.setAdapter(adapter);
    }

    private void GetDanhSach() {
        RetrofitClient.getApiService().getDanhSachSinhVien()
                .enqueue(new Callback<List<SinhVien>>() {
                    @Override
                    public void onResponse(Call<List<SinhVien>> call,
                                           Response<List<SinhVien>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            listGoc.clear();
                            listGoc.addAll(response.body());
                            CapNhatListHienThi(listGoc);
                        }
                    }

                    @Override
                    public void onFailure(Call<List<SinhVien>> call, Throwable t) {
                        Toast.makeText(SinhVienActivity.this,
                                "Lỗi mạng",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void CapNhatListHienThi(List<SinhVien> data) {
        listHienTai.clear();
        listHienTai.addAll(data);

        listStringHienThi.clear();
        for (SinhVien sv : data) {
            listStringHienThi.add(
                    sv.getHoTen() + " (" + sv.getMaSV() + ") - " + sv.getTenLop()
            );
        }
        adapter.notifyDataSetChanged();
    }

    private void XuLySuKien() {

        btnChonAnh.setOnClickListener(v ->
                imagePickerLauncher.launch("image/*"));

        lvSinhVien.setOnItemClickListener((parent, view, position, id) -> {
            sinhVienDangChon = listHienTai.get(position);

            edtMa.setText(sinhVienDangChon.getMaSV());
            edtTen.setText(sinhVienDangChon.getHoTen());
            edtNam.setText(sinhVienDangChon.getNgaySinh().substring(0, 4));
            edtLop.setText(sinhVienDangChon.getTenLop());

            selectedImageUri = sinhVienDangChon.getAnh();
            if (selectedImageUri != null && !selectedImageUri.isEmpty()) {
                Glide.with(this).load(selectedImageUri).into(imgAnh);
            } else {
                imgAnh.setImageResource(android.R.drawable.sym_def_app_icon);
            }

            edtMa.setEnabled(false);
            btnThem.setEnabled(false);
            btnLuu.setEnabled(true);
            btnXoa.setEnabled(true);
        });

        edtTimKiem.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
            @Override
            public void afterTextChanged(Editable s) {
                String key = s.toString().toLowerCase();
                List<SinhVien> loc = new ArrayList<>();

                for (SinhVien sv : listGoc) {
                    if (sv.getHoTen().toLowerCase().contains(key)
                            || sv.getMaSV().toLowerCase().contains(key)
                            || sv.getTenLop().toLowerCase().contains(key)) {
                        loc.add(sv);
                    }
                }
                CapNhatListHienThi(loc);
            }
        });

        // THÊM
        btnThem.setOnClickListener(v -> {
            SinhVien sv = LayDuLieuTuForm();
            if (sv == null) return;
            SinhVien svMoi = LayDuLieuTuForm();
            if (svMoi == null) return;
            RetrofitClient.getApiService()
                    .capNhatSinhVien(sinhVienDangChon.getMaSV(), svMoi)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(SinhVienActivity.this,
                                        "Cập nhật thành công",
                                        Toast.LENGTH_SHORT).show();
                                GetDanhSach();
                                btnHuy.performClick();
                            } else {
                                Toast.makeText(SinhVienActivity.this,
                                        "Cập nhật thất bại",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            Toast.makeText(SinhVienActivity.this,
                                    "Lỗi mạng",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });

        });

        // CẬP NHẬT – DÙNG maSV
        btnLuu.setOnClickListener(v -> {
            if (sinhVienDangChon == null) return;

            SinhVien svMoi = LayDuLieuTuForm();
            if (svMoi == null) return;

            RetrofitClient.getApiService()
                    .capNhatSinhVien(sinhVienDangChon.getMaSV(), svMoi)
                    .enqueue(new Callback<Void>() {

                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful()) {
                                Toast.makeText(
                                        SinhVienActivity.this,
                                        "Cập nhật thành công",
                                        Toast.LENGTH_SHORT
                                ).show();
                                GetDanhSach();
                                btnHuy.performClick();
                            } else {
                                Toast.makeText(
                                        SinhVienActivity.this,
                                        "Cập nhật thất bại",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            Toast.makeText(
                                    SinhVienActivity.this,
                                    "Lỗi mạng",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });

        });

        // XÓA – DÙNG maSV
        btnXoa.setOnClickListener(v -> {
            if (sinhVienDangChon == null) return;

            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Xóa sinh viên " + sinhVienDangChon.getMaSV() + "?")
                    .setPositiveButton("Xóa", (d, w) -> {
                        RetrofitClient.getApiService()
                                .xoaSinhVien(sinhVienDangChon.getMaSV())
                                .enqueue(new Callback<Void>() {
                                    @Override
                                    public void onResponse(Call<Void> call,
                                                           Response<Void> response) {
                                        if (response.isSuccessful()) {
                                            Toast.makeText(SinhVienActivity.this,
                                                    "Đã xóa",
                                                    Toast.LENGTH_SHORT).show();
                                            GetDanhSach();
                                            btnHuy.performClick();
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<Void> call, Throwable t) {
                                        Toast.makeText(SinhVienActivity.this,
                                                "Lỗi mạng",
                                                Toast.LENGTH_SHORT).show();
                                    }
                                });
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });

        btnHuy.setOnClickListener(v -> {
            edtMa.setText("");
            edtTen.setText("");
            edtNam.setText("");
            edtLop.setText("");
            edtMa.setEnabled(true);

            selectedImageUri = "";
            imgAnh.setImageResource(android.R.drawable.sym_def_app_icon);

            btnThem.setEnabled(true);
            btnLuu.setEnabled(false);
            btnXoa.setEnabled(false);

            sinhVienDangChon = null;
            edtTimKiem.setText("");
            CapNhatListHienThi(listGoc);
        });

        btnThoat.setOnClickListener(v -> finish());
    }

    private SinhVien LayDuLieuTuForm() {
        String ma = edtMa.getText().toString().trim();
        String ten = edtTen.getText().toString().trim();
        String namStr = edtNam.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();

        if (ma.isEmpty() || ten.isEmpty() || namStr.isEmpty()) {
            Toast.makeText(this,
                    "Nhập đủ thông tin",
                    Toast.LENGTH_SHORT).show();
            return null;
        }

        // chỉ gửi các field backend cần
        SinhVien sv = new SinhVien();
        sv.setMaSV(ma);
        sv.setTen(ten);
        sv.setNgaySinh(namStr + "-01-01T00:00:00");
        sv.setTenLop(lop);
        sv.setAnh(selectedImageUri);

        return sv;
    }
}

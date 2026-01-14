package com.btlcnpm.ql_sinhvien;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.btlcnpm.ql_sinhvien.api.RetrofitClient;
import com.btlcnpm.ql_sinhvien.model.DiemThi;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DiemThiActivity extends AppCompatActivity {

    EditText edtLocLop, edtLocMon;
    Button btnLoc;
    ListView lvDiem;

    // List gốc để lấy dữ liệu MaSV, MaMH khi click
    ArrayList<DiemThi> listDiemGoc = new ArrayList<>();
    // List String để hiển thị lên màn hình
    ArrayList<String> listHienThi = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diem_thi); // Đảm bảo đã tạo layout này

        edtLocLop = findViewById(R.id.edtLocLop);
        edtLocMon = findViewById(R.id.edtLocMon);
        btnLoc = findViewById(R.id.btnLoc);
        lvDiem = findViewById(R.id.lvDiemThi);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listHienThi);
        lvDiem.setAdapter(adapter);

        // 1. Sự kiện nút Lọc
        btnLoc.setOnClickListener(v -> {
            String lop = edtLocLop.getText().toString().trim();
            String mon = edtLocMon.getText().toString().trim();
            LayBangDiem(lop, mon);
        });

        // 2. Sự kiện Click vào sinh viên để nhập điểm
        lvDiem.setOnItemClickListener((parent, view, position, id) -> {
            if (position < listDiemGoc.size()) {
                DiemThi svChon = listDiemGoc.get(position);
                HienHopThoaiNhapDiem(svChon);
            }
        });
    }

    private void LayBangDiem(String lop, String mon) {
        RetrofitClient.getApiService().getBangDiem(lop, mon).enqueue(new Callback<List<DiemThi>>() {
            @Override
            public void onResponse(Call<List<DiemThi>> call, Response<List<DiemThi>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listDiemGoc.clear();
                    listHienThi.clear();

                    listDiemGoc.addAll(response.body());

                    for (DiemThi dt : listDiemGoc) {
                        // Gọi hàm toString() của Model để hiện thông tin đẹp
                        listHienThi.add(dt.toString());
                    }
                    adapter.notifyDataSetChanged();

                    if (listDiemGoc.isEmpty()) {
                        Toast.makeText(DiemThiActivity.this, "Không tìm thấy dữ liệu", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(DiemThiActivity.this, "Đã tải " + listDiemGoc.size() + " dòng", Toast.LENGTH_SHORT).show();
                    }
                }
            }
            @Override
            public void onFailure(Call<List<DiemThi>> call, Throwable t) {
                Toast.makeText(DiemThiActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void HienHopThoaiNhapDiem(DiemThi dt) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Nhập điểm: " + dt.hoTen);

        // Nạp layout dialog_nhap_diem.xml
        // Bạn cần đảm bảo đã tạo layout này ở bước trước
        View viewDialog = LayoutInflater.from(this).inflate(R.layout.dialog_nhap_diem, null);

        EditText edtD1 = viewDialog.findViewById(R.id.edtDiem1);
        EditText edtD2 = viewDialog.findViewById(R.id.edtDiem2);

        // Điền sẵn điểm cũ (nếu có)
        if (dt.diemLan1 != null) edtD1.setText(String.valueOf(dt.diemLan1));
        if (dt.diemLan2 != null) edtD2.setText(String.valueOf(dt.diemLan2));

        builder.setView(viewDialog);

        builder.setPositiveButton("LƯU", (dialog, which) -> {
            String d1Str = edtD1.getText().toString();
            String d2Str = edtD2.getText().toString();

            // Mặc định là 0 nếu để trống
            double d1 = d1Str.isEmpty() ? 0 : Double.parseDouble(d1Str);
            double d2 = d2Str.isEmpty() ? 0 : Double.parseDouble(d2Str);

            // Gửi dữ liệu đi
            // Cần gửi cả MaSV và MaMH để server biết cập nhật cho ai, môn nào
            DiemThi dataGuiDi = new DiemThi(dt.maSV, dt.maMH, d1, d2);
            GuiDiemLenServer(dataGuiDi);
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    private void GuiDiemLenServer(DiemThi dt) {
        RetrofitClient.getApiService().nhapDiem(dt).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(DiemThiActivity.this, "Lưu điểm thành công!", Toast.LENGTH_SHORT).show();
                    // Tự động tải lại danh sách để cập nhật điểm mới lên màn hình
                    btnLoc.performClick();
                } else {
                    Toast.makeText(DiemThiActivity.this, "Lỗi lưu điểm", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(DiemThiActivity.this, "Lỗi mạng", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
package vn.edu.vhu.ltdd.a6controls;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "A6_231A010521";

    public static final String EXTRA_TOM_TAT = "extra_tom_tat";

    private EditText edtHoTen, edtMssv;
    private Spinner spMonHoc;
    private RadioGroup rgHeDaoTao;
    private CheckBox cbSang, cbChieu, cbToi;
    private TextView tvSoBuoiDaChon;
    private MaterialSwitch swThongBao, swCheDoToi;
    private ToggleButton tgUuTien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        edtHoTen = findViewById(R.id.edtHoTen);
        edtMssv = findViewById(R.id.edtMssv);
        spMonHoc = findViewById(R.id.spMonHoc);
        rgHeDaoTao = findViewById(R.id.rgHeDaoTao);
        cbSang = findViewById(R.id.cbSang);
        cbChieu = findViewById(R.id.cbChieu);
        cbToi = findViewById(R.id.cbToi);
        tvSoBuoiDaChon = findViewById(R.id.tvSoBuoiDaChon);
        swThongBao = findViewById(R.id.swThongBao);
        swCheDoToi = findViewById(R.id.swCheDoToi);
        tgUuTien = findViewById(R.id.tgUuTien);
        Button btnXacNhan = findViewById(R.id.btnXacNhan);
        Button btnLamLai = findViewById(R.id.btnLamLai);

        // ---- Spinner: đổ dữ liệu từ res/values/arrays.xml bằng ArrayAdapter ----
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.mon_hoc, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMonHoc.setAdapter(adapter);

        spMonHoc.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Log.d(TAG, "Đã chọn học phần: " + parent.getItemAtPosition(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Bắt buộc cài đặt vì OnItemSelectedListener có 2 phương thức trừu tượng
            }
        });

        // ---- NC2: Dùng chung một OnCheckedChangeListener cho cả 3 CheckBox để đếm buổi ----
        CompoundButton.OnCheckedChangeListener buoiHocListener = (buttonView, isChecked) -> {
            capNhatSoBuoiDaChon();
            Log.d(TAG, buttonView.getText() + ": " + (isChecked ? "chọn" : "bỏ chọn"));
        };
        cbSang.setOnCheckedChangeListener(buoiHocListener);
        cbChieu.setOnCheckedChangeListener(buoiHocListener);
        cbToi.setOnCheckedChangeListener(buoiHocListener);
        capNhatSoBuoiDaChon();

        // ---- RadioGroup: chọn 1 hệ đào tạo ----
        rgHeDaoTao.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == -1) {
                return;
            }
            String he = (checkedId == R.id.rbChinhQuy)
                    ? getString(R.string.he_chinh_quy)
                    : getString(R.string.he_vlvh);
            Log.d(TAG, "Hệ đào tạo: " + he);
        });

        // ---- MaterialSwitch: Nhận thông báo ----
        swThongBao.setOnCheckedChangeListener((buttonView, isChecked) ->
                Log.d(TAG, "Nhận thông báo: " + isChecked));

        // ---- NC3: Switch Chế độ tối đổi giao diện ngay lập tức ----
        int nightFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        swCheDoToi.setChecked(nightFlags == Configuration.UI_MODE_NIGHT_YES);
        swCheDoToi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            int targetMode = isChecked
                    ? AppCompatDelegate.MODE_NIGHT_YES
                    : AppCompatDelegate.MODE_NIGHT_NO;
            Log.d(TAG, "NC3 - Chế độ tối: " + isChecked);
            if (AppCompatDelegate.getDefaultNightMode() != targetMode) {
                AppCompatDelegate.setDefaultNightMode(targetMode);
            }
        });

        btnXacNhan.setOnClickListener(v -> xacNhan());
        btnLamLai.setOnClickListener(v -> lamLai());
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        // Cập nhật lại bộ đếm buổi học sau khi hệ thống khôi phục trạng thái các CheckBox khi xoay màn hình
        capNhatSoBuoiDaChon();
    }

    /** NC2: Cập nhật số lượng buổi học đang được tích chọn. */
    private void capNhatSoBuoiDaChon() {
        int soBuoi = FormValidationUtils.demSoBuoi(
                cbSang.isChecked(), cbChieu.isChecked(), cbToi.isChecked());
        tvSoBuoiDaChon.setText(getString(R.string.so_buoi_da_chon, soBuoi));
    }

    /** Kiểm tra dữ liệu lần lượt theo thứ tự màn hình rồi chuyển sang ConfirmActivity. */
    private void xacNhan() {
        edtHoTen.setError(null);
        edtMssv.setError(null);

        String hoTen = edtHoTen.getText().toString().trim();
        String mssv = edtMssv.getText().toString().trim();

        if (hoTen.isEmpty()) {
            edtHoTen.setError(getString(R.string.err_empty));
            edtHoTen.requestFocus();
            return;
        }
        if (!FormValidationUtils.isValidMssv(mssv)) {
            edtMssv.setError(getString(R.string.err_mssv));
            edtMssv.requestFocus();
            return;
        }
        if (rgHeDaoTao.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.err_he, Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> buoiHoc = new ArrayList<>();
        if (cbSang.isChecked()) buoiHoc.add(getString(R.string.buoi_sang));
        if (cbChieu.isChecked()) buoiHoc.add(getString(R.string.buoi_chieu));
        if (cbToi.isChecked()) buoiHoc.add(getString(R.string.buoi_toi));
        if (buoiHoc.isEmpty()) {
            Toast.makeText(this, R.string.err_buoi, Toast.LENGTH_SHORT).show();
            return;
        }

        String he = (rgHeDaoTao.getCheckedRadioButtonId() == R.id.rbChinhQuy)
                ? getString(R.string.he_chinh_quy)
                : getString(R.string.he_vlvh);

        String monHoc = spMonHoc.getSelectedItem() != null
                ? spMonHoc.getSelectedItem().toString()
                : "";

        String tomTat = getString(R.string.tom_tat_format,
                hoTen,
                mssv,
                monHoc,
                he,
                TextUtils.join(", ", buoiHoc),
                swThongBao.isChecked() ? getString(R.string.co) : getString(R.string.khong),
                tgUuTien.isChecked() ? getString(R.string.bat) : getString(R.string.tat));

        Intent intent = new Intent(this, ConfirmActivity.class);
        intent.putExtra(EXTRA_TOM_TAT, tomTat);
        startActivity(intent);
    }

    /** Đưa mọi control nhập liệu về trạng thái mặc định ban đầu. */
    private void lamLai() {
        edtHoTen.setText("");
        edtMssv.setText("");
        edtHoTen.setError(null);
        edtMssv.setError(null);
        spMonHoc.setSelection(0);
        rgHeDaoTao.clearCheck();
        cbSang.setChecked(false);
        cbChieu.setChecked(false);
        cbToi.setChecked(false);
        capNhatSoBuoiDaChon();
        swThongBao.setChecked(true);
        tgUuTien.setChecked(false);
        edtHoTen.requestFocus();
    }
}

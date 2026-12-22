# A6_231A010521 — Lab A6: Controls lựa chọn & Ứng dụng tích hợp giao diện

- **Học phần:** INT4211 – Lập trình trên các thiết bị di động
- **Sinh viên:** Lê Hoàng Thiện Nhân
- **MSSV:** 231A010521
- **Package:** `vn.edu.vhu.ltdd.a6controls`
- **Ngôn ngữ / SDK:** Java / Minimum SDK API 24

## Chức năng đã hoàn thành
1. **Đủ 5 loại control lựa chọn nằm trong `ScrollView`:**
   - `Spinner` (`spMonHoc`) đổ dữ liệu từ `res/values/arrays.xml` bằng `ArrayAdapter` + `OnItemSelectedListener`.
   - `RadioGroup` + `RadioButton` (`rgHeDaoTao`: Chính quy / Vừa làm vừa học).
   - `CheckBox` (`cbSang`, `cbChieu`, `cbToi` — chọn nhiều buổi học).
   - `MaterialSwitch` (`swThongBao` — Nhận thông báo qua email).
   - `ToggleButton` (`tgUuTien` — Chế độ ưu tiên).
2. **Kiểm tra hợp lệ đủ 4 trường hợp theo thứ tự form & báo lỗi đúng chỗ:**
   - Họ tên rỗng → `setError` + `requestFocus()`.
   - MSSV không đủ 10 chữ số → `setError` + `requestFocus()`.
   - Chưa chọn hệ đào tạo (`getCheckedRadioButtonId() == -1`) → `Toast`.
   - Chưa chọn buổi học nào → `Toast`.
3. **Truyền dữ liệu sang màn hình Xác nhận (`ConfirmActivity`):**
   - Ghép 7 dòng tóm tắt bằng `getString(R.string.tom_tat_format, ...)` và `TextUtils.join(", ", buoiHoc)` (tương thích API 24).
   - Nút **Quay lại chỉnh sửa** gọi `finish()`, giữ nguyên dữ liệu đã nhập trên `MainActivity`.
   - Nút **Làm lại** đưa mọi control về trạng thái mặc định và xóa lỗi.
4. **Hai bài nâng cao đã chọn (2/4 bài):**
   - **NC2:** Đếm số buổi đã chọn (`Đã chọn: X/3 buổi`) hiển thị ngay dưới nhóm `CheckBox` bằng một `CompoundButton.OnCheckedChangeListener` dùng chung.
   - **NC3:** `MaterialSwitch` **"Chế độ tối (Dark Mode)"** đổi giao diện Sáng/Tối ngay lập tức bằng `AppCompatDelegate.setDefaultNightMode(MODE_NIGHT_YES / MODE_NIGHT_NO)`.

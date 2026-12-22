package vn.edu.vhu.ltdd.a6controls;

/**
 * Lớp tiện ích thuần Java kiểm tra dữ liệu form và đếm buổi học (dễ viết unit test).
 */
public final class FormValidationUtils {

    private FormValidationUtils() {
    }

    /**
     * MSSV hợp lệ theo yêu cầu Lab A6: không rỗng và gồm đúng 10 chữ số.
     */
    public static boolean isValidMssv(String mssv) {
        if (mssv == null) {
            return false;
        }
        String trimmed = mssv.trim();
        if (trimmed.length() != 10) {
            return false;
        }
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Đếm số buổi học đang được tích chọn trong 3 CheckBox (NC2).
     */
    public static int demSoBuoi(boolean sang, boolean chieu, boolean toi) {
        int count = 0;
        if (sang) count++;
        if (chieu) count++;
        if (toi) count++;
        return count;
    }
}

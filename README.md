# Soft Light Glass Clock Widget v3 (Final — HyperOS 4)

Widget đồng hồ **Soft Light Glass** tối ưu riêng cho **Xiaomi HyperOS 4** (Android 15/16/17).

## Nâng cấp ở bản Final (v3)
1. **Cập nhật giờ hệ thống 100% tức thì (không bao giờ đơ, không cần bấm tay):**
   - Bỏ hoàn toàn cơ chế `Bitmap` + `AlarmManager` (dễ bị HyperOS chặn nền).
   - Dùng **đa lớp `<TextClock>` native** cho cả **Giờ** và **Ngày tháng** (`EEE, d MMM` tự động theo ngôn ngữ tiếng Việt: `Th 7, 26 thg 12`), chạy trực tiếp ở tầng launcher `com.miui.home`, cập nhật đúng giây `00`, không hao pin.
2. **Font tròn đẹp chuẩn kính mềm:**
   - GitHub Actions tự động tải **Nunito SemiBold / Medium** (nét bo tròn mềm mại, hỗ trợ đầy đủ tiếng Việt) trước khi build APK; kèm fallback sẵn `GoogleSans` trong `res/font/`.
   - Bật `fontFeatureSettings="tnum"` (số đều độ rộng) để giờ không bị giật ngang khi nhảy phút.
3. **Quang học Soft Light Glass đa lớp (không viền nhựa, không bóng xám đục):**
   - Lớp 1: Tán xạ ánh sáng trắng mềm (`shadowRadius="24"`).
   - Lớp 2: Tách nền siêu mảnh tông lạnh (`alpha 15%`) giữ độ đọc trên nền trời sáng.
   - Lớp 3: Thân kính bán trong suốt (`#D4FFFFFF`) cho màu nền xuyên nhẹ qua chữ số + viền bắt sáng góc trên-trái.
4. **2 kiểu widget ngay trong cùng 1 APK:**
   - **Soft Light Glass (Minimal):** Chỉ có dòng ngày + số kính mềm, không khung hộp.
   - **Soft Light Glass (Card):** Dạng thẻ kính mờ mỏng kiểu Control Center HyperOS 4.

## Đẩy lên GitHub & tải APK
```bash
git init
git add .
git commit -m "feat: Soft Light Glass Clock v3 final for HyperOS 4"
git branch -M main
git remote add origin https://github.com/<user>/<repo>.git
git push -u origin main
```
Vào tab **Actions** → chọn **Build Android APK** → tải artifact `app-debug-apk`.

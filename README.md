# Soft Light Glass Clock Widget (HyperOS 4)

Widget đồng hồ số **Soft Light Glass** (chỉ có số, không khung hộp) được tinh chỉnh riêng để giữ tương phản và hiệu ứng tán xạ kiểu **Soft Light Glass của Xiaomi**, hoạt động ổn định trên **HyperOS 4** (Android 15/16/17).

## Điểm tối ưu cho Soft Light Glass & HyperOS 4
1. **Render chữ số bằng `Canvas` + `LinearGradient` / `RadialGradient` (`Bitmap` độ phân giải cao)**:
   - Không phụ thuộc `backdrop-filter` hay shader nặng gây giật/nóng máy trên launcher HyperOS 4.
   - Tách lớp quang học gồm:
     - **Lớp tán xạ nền (Scattering Halo)**: ánh sáng khuếch tán mềm quanh viền số (`BlurMaskFilter.Blur.NORMAL`).
     - **Thân kính mờ (Frosted Core)**: gradient trắng ngọc trai chuyển sắc nhẹ theo góc sáng 135°.
     - **Viền khúc xạ / Specular Rim**: đường viền mảnh bắt sáng cạnh trên-trái và phản xạ nhẹ cạnh dưới-phải.
     - **Tương phản tự động (Adaptive Contrast)**: tùy chỉnh nhanh độ đậm tán xạ/độ tương phản qua chế độ Sáng/Tối để số luôn rõ trên mọi hình nền.
2. **Ổn định trên HyperOS 4**:
   - Cập nhật theo phút bằng `AlarmManager` (hoặc `ACTION_TIME_TICK` khi widget đang hoạt động) + `ACTION_TIME_CHANGED` / `ACTION_TIMEZONE_CHANGED` để không bị đóng băng số giờ khi Xiaomi kill tiến trình nền.
   - Tích hợp `PendingIntent` chạm vào đồng hồ để mở ứng dụng Báo thức/Đồng hồ.
   - `targetCellWidth="4"`, `targetCellHeight="1"` chuẩn lưới màn hình chính HyperOS 4.

## Cách đưa lên GitHub & tải APK
```bash
git init
git add .
git commit -m "feat: Soft Light Glass Clock widget for HyperOS 4"
git branch -M main
git remote add origin https://github.com/<user>/<repo>.git
git push -u origin main
```
Vào tab **Actions** → chọn **Build Android APK** → tải artifact `app-debug-apk`.

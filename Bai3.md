# BÁO CÁO BÀI 3 - Ghi nhớ Chế độ Ban đêm

## 1) Phân tích I/O và chọn công cụ
- **Input:** Người dùng gửi `POST /change-theme` với tham số `theme` (`light` hoặc `dark`).
- **Output:** Server trả về cookie `theme` sống **30 ngày** và chuyển hướng về `/`.
- **Input GET /**: Trình duyệt tự gửi cookie `theme` lên server.
- **Output GET /**: Server đưa trạng thái giao diện vào Model (`currentTheme`, `isDarkMode`) để render trang.

### Vì sao dùng Cookie, không dùng Session?
- **Cookie** lưu ở trình duyệt nên vẫn còn sau khi tắt máy/tắt trình duyệt (đến khi hết hạn).
- **Session** thường mất khi đóng trình duyệt hoặc timeout server, không đáp ứng yêu cầu nhớ 30 ngày.

## 2) Chặn bẫy dữ liệu XSS qua JavaScript
- Bật cờ `HttpOnly` cho cookie `theme` để JavaScript không đọc được qua `document.cookie`.
- Chỉ chấp nhận giá trị hợp lệ `light/dark` (whitelist), dữ liệu sai thì fallback về `light`.
- Không render trực tiếp dữ liệu thô từ cookie ra HTML.


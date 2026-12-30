# Lab 02: Hello World trên nhiều nền tảng di động

- Họ tên: Nguyễn Duy Bảo
- MSSV: 22090006

## Cấu trúc
| Thư mục | Framework |
|---|---|
| `ComposeCounter` | Jetpack Compose (Kotlin) |
| `flutter_counter` | Flutter (Dart) |
| `rn-counter` | React Native với Expo (TypeScript) |

Ba ứng dụng hiển thị "Hello World", họ tên, MSSV và bộ đếm với nút `+`, `−`, `Reset`. Bộ đếm không xuống số âm (thử thách tự chọn).

## Cài đặt môi trường và cách chạy
Hệ điều hành: Windows 11. Thiết bị chạy: máy ảo Medium Phone API 37.0.

### Jetpack Compose
Android Studio và Android SDK (dùng lại từ Lab 01). Mở `ComposeCounter` bằng Android Studio và bấm Run.

### Flutter
Flutter 3.50.4, Dart 3.14.4, giải nén tại `C:\dev\flutter` và thêm `C:\dev\flutter\bin` vào Path.

```
cd flutter_counter
flutter run
```

### React Native
Node.js LTS (điền phiên bản `node -v`), npm 11.20.0.

```
cd rn-counter
npm install
npx expo start
```
Sau đó nhấn `a` để mở trên máy ảo bằng Expo Go.

## Lỗi gặp phải và cách khắc phục
| Lỗi | Cách khắc phục |
|---|---|
| `flutter` is not recognized | Thêm `C:\dev\flutter\bin` vào Path và mở lại Command Prompt |
| `Android sdkmanager not found` | Cài Android SDK Command-line Tools trong SDK Manager |
| Đường dẫn Android SDK có khoảng trắng | Tạo junction `C:\dev\Android\Sdk` trỏ tới SDK cũ, rồi chạy `flutter config --android-sdk C:\dev\Android\Sdk` |
| Không cài được NDK 28.2.13676358 | Cài đúng phiên bản NDK trong SDK Manager |
| Máy ảo `offline` hoặc `authorizing` | Đợi máy ảo khởi động xong, `adb kill-server`, hoặc Cold Boot |
| Máy ảo báo `already running` | Kết thúc tiến trình cũ bằng `taskkill` |

## So sánh nền tảng
| Tiêu chí | Android Java | Compose | Flutter | React Native |
|---|---|---|---|---|
| Ngôn ngữ | Java | Kotlin | Dart | TypeScript |
| Công cụ | Android Studio | Android Studio | Flutter SDK, Command Prompt | Node.js, Expo |
| Độ khó cài đặt | (tự đánh giá) | Dễ, dùng lại từ Lab 01 | Khó nhất: Path, SDK, NDK | Dễ |
| Cấu trúc dự án | `.java` và XML | `MainActivity.kt` | `lib/main.dart` | `App.tsx` |
| Thành phần UI | View, XML | Composable | Widget | Component |
| Xử lý sự kiện | `setOnClickListener` | `onClick` | `onPressed` | `onPress` |
| Quản lý trạng thái | Biến và `setText` | `remember`, `mutableStateOf` | `setState` | `useState` |
| Tải lại nhanh | Apply Changes | Live Edit | Hot Reload | Fast Refresh |
| Nền tảng hỗ trợ | Android | Android (mở rộng bằng Compose Multiplatform) | Android, iOS, web, desktop | Android, iOS, web |
| Trải nghiệm | Quen thuộc nhưng phải viết cả XML và Java | Code gọn, giao diện và logic cùng một chỗ | Cài đặt vất vả, Hot Reload nhanh | Cài nhanh, code ngắn, Fast Refresh tiện |
## Trả lời câu hỏi
**Framework nào dễ cài đặt nhất và dễ lập trình nhất?**
Dễ cài nhất là Jetpack Compose vì dùng lại Android Studio và SDK từ Lab 01. Dễ lập trình nhất là React Native vì code ngắn, `useState` đơn giản và xem thay đổi gần như ngay lập tức.

**Bạn gặp lỗi gì và đã khắc phục như thế nào?**
Các lỗi được liệt kê ở bảng trên. Mất nhiều thời gian nhất là cài đặt Flutter: đường dẫn Android SDK có khoảng trắng, thiếu NDK và máy ảo bị offline. Em đã tạo junction cho SDK, cài đúng phiên bản NDK và khởi động lại máy ảo.

**Bạn chọn framework nào cho đồ án cuối kỳ? Vì sao?**
Em chọn Flutter vì một mã nguồn chạy được trên Android và iOS, giao diện đồng nhất, có Hot Reload và môi trường đã cài đặt xong.

# SS10_Ex02 — Dò Lỗi & Tối Ưu Code Tích Hợp SDK Tracing

## 1. Phân tích lỗi

### Hardcode API Key
Secret key nằm trực tiếp trong Java có thể bị commit Git, xuất hiện trong artifact/log và khó rotate. Cấu hình phải được đưa ra ngoài source; secret thật nên lấy từ environment variable hoặc secret manager.

### Rò rỉ PII
Trace cũ gửi nguyên văn user, tài khoản nhận và thông tin giao dịch. Đây là dữ liệu nhạy cảm. Cần data minimization và masking trước telemetry.

### Thiếu userId/sessionId
Trace không có định danh tập trung nên khó truy vết nhiều request thuộc cùng khách hàng/phiên giao dịch.

## 2. Refactor

`application.yml`:
```yaml
langfuse:
  public-key: ${LANGFUSE_PUBLIC_KEY}
  secret-key: ${LANGFUSE_SECRET_KEY}
  base-url: ${LANGFUSE_BASE_URL:https://cloud.langfuse.com}
```

Dùng `@ConfigurationProperties`, mask PII trước telemetry và gắn `userId`/`sessionId`.

## 3. Source
- `LangfuseProperties`
- `LangfuseConfig`
- `PiiMasker`
- `TransferService`

`LangfuseConfig` cô lập việc tạo client để dễ thay constructor/factory theo đúng Langfuse Java SDK version của khóa học.

## 4. Kết luận
Không hardcode credential, giảm PII telemetry và có identity phục vụ tracing.

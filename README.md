"# SS04_EX_4"
Phần 1 - Lỗi của Junior dev:

Dùng sai HTTP method: @PostMapping là để tạo mới, còn cập nhật toàn bộ sản phẩm phải dùng @PutMapping.

Mapping dễ bị sai route: yêu cầu là PUT /api/v1/products/{productId}. Nếu controller đã có @RequestMapping("/api/v1/products") thì method chỉ nên là @PutMapping("/{productId}"), không viết lại "/products/{productId}".

Trả về trực tiếp Product không đủ tốt cho bài này, vì khi ID không tồn tại cần trả lỗi phù hợp, ví dụ 404 NOT_FOUND kèm message. Nên dùng ResponseEntity.

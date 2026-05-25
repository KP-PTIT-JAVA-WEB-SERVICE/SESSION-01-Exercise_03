# Báo cáo bài tập 3

## Vai trò của HTTP Status Codes
- Nó giống như 1 ngôn ngữ chung giữa client và server, khi trả về các đoạn mã như ( 200, 400, 401, 403, 500 ) phía
frontend sẽ biết phải xử lý và điều hướng trang phù hợp với các đoạn mã mà không cần phải xử lý if else hay kiểm tra bên
trong body

## Tác hại khi trả về null hoặc {} thay vì ResponseEntity với HttpStatus.NOT_FOUND
- Vì khi trả về kiểu này nó sẽ gây mâu thuẫn giữa phía Backend và Frontend vì status lúc này sẽ là 200 ( thành công ),
mặc dù nếu đúng thì nó phải trả về status 4xx

## Tại sao Jackson Dataformat XML là cần thiết cho Content Negotiation với XML?
- Vì spring boot tích hợp mặc định bộ chuyển đổi sang JSON `@RestController` không có bộ chuyển đổi sang XML -> phải cài
đặt thêm thư viện Jackson Dataformat XML để đưa bộ chuyển đổi XML tự động vào khi client yêu cầu
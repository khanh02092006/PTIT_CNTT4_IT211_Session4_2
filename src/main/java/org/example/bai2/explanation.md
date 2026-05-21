POST dùng để tạo mới một tài nguyên. Vì mỗi lần gọi server sẽ tạo
ra một tài nguyên mới với ID khác nhau nên POST không phải idempotent,
tức là gọi đi gọi lại nhiều lần sẽ cho kết quả khác nhau.
PUT thì khác, nó dùng để thay thế hoàn toàn một tài nguyên đã tồn tại. 
Gọi PUT nhiều lần với cùng dữ liệu thì kết quả vẫn như nhau nên PUT là idempotent. 
Ngoài ra PUT thường đi kèm ID trên URL kiểu như /orders/{id} vì client phải biết 
trước tài nguyên nào cần ghi đè.
Trong bài này đồng nghiệp B đúng. Yêu cầu là tạo mới đơn hàng và orderId
do server tự sinh chứ client không biết trước, đây đúng là trường hợp của POST.
Nếu dùng PUT thì sai vì mỗi lần gọi lại sinh ra một orderId mới, hành vi không idempotent
, dùng PUT ở đây là sai ngữ nghĩa hoàn toàn.
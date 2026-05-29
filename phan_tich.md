# Phan tich bai 2

`@Before` Advice chay truoc phuong thuc goc, nhung no khong tu dong quyet dinh viec co cho phuong thuc goc tiep tuc hay khong. Neu trong Advice chi goi `System.out.println`, chuong trinh chi ghi thong bao ra man hinh roi van quay lai luong binh thuong, sau do `ProductService.addProduct(...)` van duoc thuc thi.

Muon chan hanh dong, Advice phai lam thay doi luong dieu khien. Cach truc tiep nhat la nem `RuntimeException` khi user khong co quyen. Khi exception duoc nem ra trong `@Before`, Spring AOP se khong tiep tuc goi phuong thuc dich, nen logic them san pham bi dung ngay lap tuc.

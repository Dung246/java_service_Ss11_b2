Có 3 ít nhất lỗi 
  + Lỗi 1: Sai loại Exception khi vi phạm nghiệp vụ
    "throw new IllegalStateException("Resulting stock would be negative");"
     -Vấn đề:
        Đây là lỗi nghiệp vụ (business rule)
        Không phải lỗi hệ thống
  + Lỗi 2: Không lưu dữ liệu xuống DB : 
    "product.setStockQuantity(newStock);
    // productRepository.save(product); ❌ bị thiếu"
      -Hậu quả:
        Tồn kho thay đổi nhưng DB không cập nhật
        Gây mismatch dữ liệu giữa memory và database
  + Lỗi 3: Không kiểm soát transaction / consistency
        -Nếu update stock thành công nhưng không save → dữ liệu sai
         -Nếu có nhiều request → dễ overselling 
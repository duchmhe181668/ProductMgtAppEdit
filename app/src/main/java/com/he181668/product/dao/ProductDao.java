package com.he181668.product.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.he181668.product.model.Product;

import java.util.List;

// @Dao để Room biết đây là một Data Access Object.
@Dao
public interface ProductDao {

    // Lấy tất cả sản phẩm, sắp xếp tăng dần theo giá (price).
    @Query("SELECT * FROM Product ORDER BY Price ASC")
    List<Product> getAllProducts();

    // Thêm một sản phẩm mới.
    // Dùng cho việc chèn dữ liệu ban đầu.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProduct(Product product);

    // CẬP NHẬT một sản phẩm đã có.
    // Đây là phương thức quan trọng cho chức năng "Edit".
    @Update
    void updateProduct(Product product);

    // Xóa một sản phẩm.
    @Delete
    void deleteProduct(Product product);

    // Đếm số lượng sản phẩm để kiểm tra có cần chèn dữ liệu mẫu không.
    @Query("SELECT COUNT(*) FROM Product")
    int getProductCount();

    // Chèn 10 bản ghi dữ liệu mẫu khi ứng dụng khởi chạy lần đầu.
    @Query("INSERT INTO Product (Product_Code, Product_Name, Quantity, Price) VALUES " +
            "('P001', 'Bàn phím cơ', 50, 75.5)," +
            "('P002', 'Chuột không dây', 120, 25.0)," +
            "('P003', 'Màn hình LCD 24 inch', 30, 150.0)," +
            "('P004', 'Tai nghe Bluetooth', 80, 45.99)," +
            "('P005', 'Loa vi tính', 60, 55.0)," +
            "('P006', 'Webcam Full HD', 40, 65.25)," +
            "('P007', 'Ổ cứng SSD 512GB', 70, 89.9)," +
            "('P008', 'RAM 16GB DDR4', 100, 99.5)," +
            "('P009', 'Card đồ họa RTX 4060', 15, 450.0)," +
            "('P010', 'Mainboard B760', 25, 210.0)")
    void insertInitialData();
}

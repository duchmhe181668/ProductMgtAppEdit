package com.he181668.product.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

// 1. @Entity để đánh dấu đây là một bảng trong DB. Tên bảng mặc định sẽ là tên lớp "Product".
@Entity
public class Product implements Serializable { // implement Serializable để có thể gửi qua Intent

    // 2. @PrimaryKey để xác định Product_Code là khóa chính.
    @PrimaryKey
    @NonNull
    private String Product_Code;

    // 3. Các trường còn lại của bảng.
    private String Product_Name;
    private int Quantity;
    private double Price;


    // 4. Constructor rỗng là bắt buộc cho Room.
    public Product() {
    }

    // 5. Constructor đầy đủ để dễ dàng tạo đối tượng mới.
    public Product(@NonNull String product_Code, String product_Name, int quantity, double price) {
        this.Product_Code = product_Code;
        this.Product_Name = product_Name;
        this.Quantity = quantity;
        this.Price = price;
    }

    // 6. Toàn bộ Getter và Setter cho tất cả các trường. Room cần chúng để đọc/ghi dữ liệu.
    @NonNull
    public String getProduct_Code() {
        return Product_Code;
    }

    public void setProduct_Code(@NonNull String product_Code) {
        Product_Code = product_Code;
    }

    public String getProduct_Name() {
        return Product_Name;
    }

    public void setProduct_Name(String product_Name) {
        Product_Name = product_Name;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }
}

package com.he181668.product.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.he181668.product.dao.ProductDao;
import com.he181668.product.model.Product;

// 1. @Database: Khai báo đây là lớp database của Room.
//    - entities: Liệt kê tất cả các lớp Model (@Entity) mà database này sẽ quản lý.
//    - version: Phiên bản của database. Khi bạn thay đổi cấu trúc bảng, bạn phải tăng số này.
@Database(entities = {Product.class}, version = 1)
public abstract class ProductDatabase extends RoomDatabase {

    // 2. Tên của file database sẽ được tạo trong thiết bị.
    private static final String DATABASE_NAME = "ProductDB";

    // 3. Sử dụng Singleton Pattern để đảm bảo chỉ có một instance duy nhất của database
    //    trong toàn bộ ứng dụng, giúp tránh xung đột và tiết kiệm tài nguyên.
    private static ProductDatabase instance;

    // 4. Một phương thức trừu tượng để Room tự động cung cấp cho chúng ta một instance của ProductDao.
    public abstract ProductDao productDao();

    // 5. Phương thức tĩnh để lấy instance của database.
    public static synchronized ProductDatabase getInstance(Context context) {
        if (instance == null) {
            // Nếu chưa có instance, tạo một cái mới.
            instance = Room.databaseBuilder(
                            context.getApplicationContext(), // Context của toàn bộ ứng dụng
                            ProductDatabase.class,           // Lớp database
                            DATABASE_NAME                    // Tên file database
                    )
                    // Dòng này CỰC KỲ QUAN TRỌNG cho bài thi PE.
                    // Nó cho phép Room thực hiện các truy vấn trên Main Thread.
                    .allowMainThreadQueries()
                    .build();
        }
        // Trả về instance đã có hoặc vừa được tạo.
        return instance;
    }
}


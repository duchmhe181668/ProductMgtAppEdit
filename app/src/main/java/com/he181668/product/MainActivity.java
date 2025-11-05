package com.he181668.product;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar; // THÊM IMPORT NÀY

import com.he181668.product.adapter.ProductAdapter; // Sẽ tạo ở bước sau
import com.he181668.product.db.ProductDatabase;     // Sẽ tạo ở bước sau
import com.he181668.product.model.Product;        // Sẽ tạo ở bước sau

import java.util.ArrayList;
import java.util.List;

// Implement interface của Adapter để lắng nghe sự kiện click Delete và Edit
public class MainActivity extends AppCompatActivity implements ProductAdapter.OnProductListener {

    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList = new ArrayList<>();
    private ProductDatabase productDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Xóa các dòng code về EdgeToEdge để đơn giản hóa
        setContentView(R.layout.activity_main); // Layout này sẽ được tạo ở bước sau
        // THÊM VÀO: Thiết lập Toolbar tùy chỉnh
        Toolbar toolbar = findViewById(R.id.toolbar_main);
        setSupportActionBar(toolbar);

        // Thiết lập tiêu đề cho màn hình theo yêu cầu
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Product List");
        }

        // Ánh xạ views
        recyclerView = findViewById(R.id.recycler_view_products);

        // Khởi tạo Database
        productDatabase = ProductDatabase.getInstance(this);

        // Thiết lập RecyclerView
        setupRecyclerView();

        // Kiểm tra và chèn dữ liệu ban đầu (10 bản ghi)
        checkAndInsertInitialData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Tải lại dữ liệu mỗi khi quay lại màn hình này để đảm bảo danh sách luôn mới nhất
        loadData();
    }

    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(productList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(productAdapter);
    }

    /**
     * Hàm kiểm tra xem DB có trống không.
     * Nếu trống, nó sẽ chèn 10 bản ghi dữ liệu mẫu.
     */
    private void checkAndInsertInitialData() {
        if (productDatabase.productDao().getProductCount() == 0) {
            productDatabase.productDao().insertInitialData();
            Toast.makeText(this, "Initial data inserted.", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadData() {
        // Lấy toàn bộ sản phẩm từ DB và cập nhật lên Adapter
        List<Product> freshData = productDatabase.productDao().getAllProducts();
        productList.clear();
        productList.addAll(freshData);
        productAdapter.notifyDataSetChanged();
    }

    // Xử lý sự kiện khi nhấn nút "Delete" từ Adapter
    @Override
    public void onDeleteClick(int position) {
        Product productToDelete = productList.get(position);

        // Hiển thị hộp thoại xác nhận
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Are you sure you want to delete?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    productDatabase.productDao().deleteProduct(productToDelete);
                    Toast.makeText(MainActivity.this, "Delete successful!", Toast.LENGTH_SHORT).show();
                    loadData(); // Tải lại danh sách sau khi xóa
                })
                .setNegativeButton("No", null) // Người dùng chọn "No", không làm gì cả
                .show();
    }

    // Xử lý sự kiện khi nhấn nút "Edit" từ Adapter
    @Override
    public void onEditClick(int position) {
        Product productToEdit = productList.get(position);
        Intent intent = new Intent(MainActivity.this, EditProductActivity.class); // Activity này sẽ tạo sau
        intent.putExtra("product_to_edit", productToEdit); // Gửi đối tượng Product qua Intent
        startActivity(intent);
    }
}

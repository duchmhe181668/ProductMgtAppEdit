package com.he181668.product;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.he181668.product.db.ProductDatabase;
import com.he181668.product.model.Product;

public class EditProductActivity extends AppCompatActivity {

    private EditText etProductCode, etProductName, etPrice, etQuantity;
    private Button btnSave;
    private ProductDatabase productDatabase;
    private Product currentProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_product);
        // THÊM VÀO: Thiết lập Toolbar tùy chỉnh và nút Back
        Toolbar toolbar = findViewById(R.id.toolbar_edit);
        setSupportActionBar(toolbar);
        // Kích hoạt nút Back ("<--") trên Action Bar và đặt tiêu đề
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("Edit Product");
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        // Khởi tạo database
        productDatabase = ProductDatabase.getInstance(this);

        // Ánh xạ views từ layout
        etProductCode = findViewById(R.id.et_product_code);
        etProductName = findViewById(R.id.et_product_name);
        etPrice = findViewById(R.id.et_price);
        etQuantity = findViewById(R.id.et_quantity);
        btnSave = findViewById(R.id.btn_save);

        // Nhận đối tượng Product từ Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("product_to_edit")) {
            currentProduct = (Product) intent.getSerializableExtra("product_to_edit");
            // Hiển thị thông tin sản phẩm lên các trường EditText
            populateData(currentProduct);
        } else {
            // Nếu không có dữ liệu, báo lỗi và đóng màn hình
            Toast.makeText(this, "Error: Product data not found.", Toast.LENGTH_SHORT).show();
            finish();
        }

        // Xử lý sự kiện click cho nút Save
        btnSave.setOnClickListener(v -> saveChanges());
    }

    // Gán dữ liệu của sản phẩm vào các EditText
    private void populateData(Product product) {
        if (product != null) {
            etProductCode.setText(product.getProduct_Code());
            etProductName.setText(product.getProduct_Name());
            // Chuyển đổi số thành chuỗi để hiển thị
            etPrice.setText(String.valueOf(product.getPrice()));
            etQuantity.setText(String.valueOf(product.getQuantity()));
        }
    }

    // Xử lý khi người dùng nhấn nút Back trên Action Bar
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Đóng activity hiện tại và quay về MainActivity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void saveChanges() {
        // Lấy dữ liệu mới từ các trường nhập liệu
        String productName = etProductName.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();

        // 1. Thực hiện Validate dữ liệu mới
        if (!validateInput(productName, priceStr, quantityStr)) {
            // Nếu validate thất bại, hiển thị thông báo cho người dùng
            Toast.makeText(this, "Data is invalid. Please check and try again.", Toast.LENGTH_LONG).show();
            return; // Dừng lại
        }

        // 2. Chuyển đổi Price và Quantity sang kiểu số
        double price = Double.parseDouble(priceStr);
        int quantity = Integer.parseInt(quantityStr);

        // 3. Cập nhật các trường của đối tượng Product hiện tại
        currentProduct.setProduct_Name(productName);
        currentProduct.setPrice(price);
        currentProduct.setQuantity(quantity);

        // 4. Cập nhật vào cơ sở dữ liệu
        productDatabase.productDao().updateProduct(currentProduct);
        Toast.makeText(this, "Update successful!", Toast.LENGTH_SHORT).show();
        finish(); // Đóng màn hình Edit và quay về MainActivity
    }

    private boolean validateInput(String name, String priceStr, String quantityStr) {
        // Reset các lỗi cũ
        etProductName.setError(null);
        etPrice.setError(null);
        etQuantity.setError(null);

        boolean isValid = true;

        // Rule: Các trường không được để trống
        if (TextUtils.isEmpty(name)) {
            etProductName.setError("Product Name is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(priceStr)) {
            etPrice.setError("Price is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(quantityStr)) {
            etQuantity.setError("Quantity is required");
            isValid = false;
        }

        // Nếu có trường nào đó rỗng, trả về false ngay
        if (!isValid) return false;

        // Rule: Validate Price
        try {
            double price = Double.parseDouble(priceStr);
            if (price <= 0 || price >= 1000) {
                etPrice.setError("Price must be > 0 and < 1000");
                isValid = false;
            }
        } catch (NumberFormatException e) {
            etPrice.setError("Price must be a valid number");
            isValid = false;
        }

        // Rule: Validate Quantity
        try {
            int quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0 || quantity >= 100) {
                etQuantity.setError("Quantity must be > 0 and < 100");
                isValid = false;
            }
        } catch (NumberFormatException e) {
            etQuantity.setError("Quantity must be a valid integer");
            isValid = false;
        }

        return isValid;
    }
}

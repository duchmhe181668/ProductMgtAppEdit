package com.he181668.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.he181668.product.R;
import com.he181668.product.model.Product;

import java.util.List;

// 1. Kế thừa từ RecyclerView.Adapter và chỉ định ViewHolder bên trong nó
public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    // 2. Danh sách dữ liệu và một listener để gửi sự kiện ra ngoài (MainActivity)
    private List<Product> productList;
    private OnProductListener onProductListener;

    // 3. Constructor để nhận dữ liệu và listener từ MainActivity
    public ProductAdapter(List<Product> productList, OnProductListener onProductListener) {
        this.productList = productList;
        this.onProductListener = onProductListener;
    }

    // 4. onCreateViewHolder: "Thổi phồng" (inflate) layout `product_item.xml` để tạo view.
    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.product_item, parent, false);
        return new ProductViewHolder(view, onProductListener);
    }

    // 5. onBindViewHolder: Gán dữ liệu từ danh sách vào các view trong ViewHolder.
    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product currentProduct = productList.get(position);
        holder.tvProductCode.setText(currentProduct.getProduct_Code());
        holder.tvProductName.setText(currentProduct.getProduct_Name());
        holder.tvQuantity.setText(String.valueOf(currentProduct.getQuantity()));
        holder.tvPrice.setText(String.valueOf(currentProduct.getPrice()));
    }

    // 6. getItemCount: Trả về tổng số lượng item trong danh sách.
    @Override
    public int getItemCount() {
        return productList != null ? productList.size() : 0;
    }

    // 7. Lớp ViewHolder: Đại diện cho giao diện của một item.
    //    Nó chứa các tham chiếu đến các View (TextView, Button...) trong `product_item.xml`.
    public static class ProductViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView tvProductCode, tvProductName, tvQuantity, tvPrice;
        Button btnEdit, btnDelete;
        OnProductListener onProductListener;

        public ProductViewHolder(@NonNull View itemView, OnProductListener onProductListener) {
            super(itemView);
            // Ánh xạ các view từ layout `product_item.xml`
            tvProductCode = itemView.findViewById(R.id.tv_product_code);
            tvProductName = itemView.findViewById(R.id.tv_product_name);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            tvPrice = itemView.findViewById(R.id.tv_price);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);

            this.onProductListener = onProductListener;

            // Đăng ký sự kiện click cho cả hai nút Edit và Delete
            btnEdit.setOnClickListener(this);
            btnDelete.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            // Kiểm tra ID của view được nhấn để gọi đúng phương thức trong interface
            int position = getAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;

            int viewId = v.getId();
            if (viewId == R.id.btn_edit) {
                onProductListener.onEditClick(position);
            } else if (viewId == R.id.btn_delete) {
                onProductListener.onDeleteClick(position);
            }
        }
    }

    // 8. Interface: Một "hợp đồng" để giao tiếp từ Adapter ra Activity.
    //    Nâng cấp với phương thức onEditClick.
    public interface OnProductListener {
        void onDeleteClick(int position);
        void onEditClick(int position);
    }
}

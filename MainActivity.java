package com.example.app1.ui;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app1.R;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView lv1;
    EditText edtMonHoc;
    Button btnThem, btnSua, btnXoa;
    ArrayList<String> dsMonHoc;
    ArrayAdapter<String> adapter;
    int viTri = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listview);

        // Ánh xạ
        lv1 = findViewById(R.id.listView1);
        edtMonHoc = findViewById(R.id.edtMonHoc);
        btnThem = findViewById(R.id.btnThem);
        btnSua = findViewById(R.id.btnSua);
        btnXoa = findViewById(R.id.btnXoa);

        dsMonHoc = new ArrayList<>(Arrays.asList("Lập trình Android", "Cấu trúc dữ liệu", "Cơ sở dữ liệu"));
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dsMonHoc);
        lv1.setAdapter(adapter);

        lv1.setOnItemClickListener((parent, view, position, id) -> {
            edtMonHoc.setText(dsMonHoc.get(position));
            viTri = position;
        });

        // --- KIỂU 1: TOAST MẶC ĐỊNH (Khi nhấn Thêm) ---
        btnThem.setOnClickListener(v -> {
            String ten = edtMonHoc.getText().toString().trim();
            if (!ten.isEmpty()) {
                dsMonHoc.add(ten);
                adapter.notifyDataSetChanged();
                edtMonHoc.setText("");
                
                // Toast mặc định hiển thị ở dưới cùng màn hình
                Toast.makeText(MainActivity.this, "Đã thêm thành công!", Toast.LENGTH_SHORT).show();
            }
        });

        // --- KIỂU 2: TOAST TÙY CHỈNH VỊ TRÍ (Khi nhấn Sửa) ---
        btnSua.setOnClickListener(v -> {
            if (viTri != -1) {
                String ten = edtMonHoc.getText().toString().trim();
                dsMonHoc.set(viTri, ten);
                adapter.notifyDataSetChanged();
                viTri = -1;
                edtMonHoc.setText("");

                // Tạo Toast và thay đổi vị trí hiển thị lên GIỮA màn hình
                Toast t = Toast.makeText(MainActivity.this, "Đã cập nhật dữ liệu!", Toast.LENGTH_SHORT);
                t.setGravity(Gravity.CENTER, 0, 0); // Vị trí: Chính giữa (Center)
                t.show();
            } else {
                // Toast hiển thị ở phía TRÊN màn hình
                Toast t = Toast.makeText(MainActivity.this, "Vui lòng chọn mục để sửa!", Toast.LENGTH_SHORT);
                t.setGravity(Gravity.TOP, 0, 250); // Ở phía trên, cách mép 250px
                t.show();
            }
        });

        // --- KIỂU 3: TOAST VỚI LAYOUT RIÊNG (Khi nhấn Xóa) ---
        btnXoa.setOnClickListener(v -> {
            if (viTri != -1) {
                dsMonHoc.remove(viTri);
                adapter.notifyDataSetChanged();
                viTri = -1;
                edtMonHoc.setText("");

                // Gọi hàm hiển thị Toast tùy chỉnh giao diện
                hienThiToastTuyChinh("Đã xóa môn học thành công!");
            } else {
                hienThiToastTuyChinh("Bạn chưa chọn mục để xóa!");
            }
        });
    }

    /**
     * Hàm hiển thị Toast với giao diện tự định nghĩa (XML)
     */
    private void hienThiToastTuyChinh(String thongBao) {
        // 1. Dùng LayoutInflater để nạp file XML layout vào code Java
        LayoutInflater inflater = getLayoutInflater();
        // Nạp layout_custom_toast.xml
        View layout = inflater.inflate(R.layout.layout_custom_toast, (ViewGroup) findViewById(R.id.layout_custom_toast));

        // 2. Tìm TextView bên trong layout tùy chỉnh và set nội dung
        TextView text = layout.findViewById(R.id.txtMessage);
        text.setText(thongBao);

        // 3. Khởi tạo đối tượng Toast và gán giao diện (view) vào
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT); // Thời gian hiển thị
        toast.setView(layout); // Quan trọng: Gán view tùy chỉnh vào đây
        toast.show();
    }
}

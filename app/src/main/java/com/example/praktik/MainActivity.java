package com.example.praktik;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.praktik.modul1.Tugas1Activity;
import com.example.praktik.modul2.Tugas2Activity;
import com.example.praktik.modul3.LatihanStyleActivity;
import com.example.praktik.modul3.LatihanThemeActivity;
import com.example.praktik.modul3.Tugas3Activity;
import com.example.praktik.modul4.LatihanMainActivity;
import com.example.praktik.modul4.LatihanSecondActivity;
import com.example.praktik.modul4.Tugas4Activity;
import com.example.praktik.modul5.CircleAreaActivity;
import com.example.praktik.modul5.Tugas5Activity;
import com.example.praktik.modul6.LatihanFirstFragment;
import com.example.praktik.modul6.LatihanSecondFragment;
import com.example.praktik.modul6.LatihanThirdFragment;
import com.example.praktik.modul6.LatihanFourthFragment;
import com.example.praktik.modul6.TugasFirstFragment;
import com.example.praktik.modul6.TugasSecondFragment;
import com.example.praktik.modul6.TugasThirdFragment;
import com.example.praktik.modul7.db.StudentDAO;
import com.example.praktik.modul7.model.Student;
import com.example.praktik.modul7.adapter.StudentAdapter;
import com.example.praktik.modul8.ApiService;
import com.example.praktik.modul8.ApiResponse;
import com.example.praktik.modul8.PostRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private StudentDAO studentDAO;
    private StudentAdapter adapter;
    private ApiService apiService;
    private EditText etApiName, etApiAge;
    private Button btnSendData, btnFetchData;
    private TextView tvApiResponse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnModul1).setOnClickListener(v ->
                startActivity(new Intent(this, Tugas1Activity.class)));
        findViewById(R.id.btnModul2).setOnClickListener(v ->
                startActivity(new Intent(this, Tugas2Activity.class)));
        findViewById(R.id.btnLatihanStyle).setOnClickListener(v ->
                startActivity(new Intent(this, LatihanStyleActivity.class)));
        findViewById(R.id.btnLatihanTheme).setOnClickListener(v ->
                startActivity(new Intent(this, LatihanThemeActivity.class)));
        findViewById(R.id.btnTugasModul3).setOnClickListener(v ->
                startActivity(new Intent(this, Tugas3Activity.class)));
        findViewById(R.id.btnLatihanMainActivity).setOnClickListener(v ->
                startActivity(new Intent(this, LatihanMainActivity.class)));
        findViewById(R.id.btnLatihanSecondActivity).setOnClickListener(v ->
                startActivity(new Intent(this, LatihanSecondActivity.class)));
        findViewById(R.id.btnTugasModul4).setOnClickListener(v ->
                startActivity(new Intent(this, Tugas4Activity.class)));
        findViewById(R.id.btnLatihanModul5).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.praktik.modul5.LatihanMainActivity.class)));
        findViewById(R.id.btnLatihanSecondModul5).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.praktik.modul5.LatihanSecondActivity.class)));
        findViewById(R.id.btnTugasModul5).setOnClickListener(v ->
                startActivity(new Intent(this, Tugas5Activity.class)));
        findViewById(R.id.btnCircleArea).setOnClickListener(v ->
                startActivity(new Intent(this, CircleAreaActivity.class)));

        findViewById(R.id.btnLatihanFirstFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new LatihanFirstFragment())
                        .commit());
        findViewById(R.id.btnLatihanSecondFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new LatihanSecondFragment())
                        .commit());
        findViewById(R.id.btnLatihanThirdFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new LatihanThirdFragment())
                        .commit());
        findViewById(R.id.btnLatihanFourthFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new LatihanFourthFragment())
                        .commit());

        findViewById(R.id.btnTugasFirstFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new TugasFirstFragment())
                        .commit());
        findViewById(R.id.btnTugasSecondFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new TugasSecondFragment())
                        .commit());
        findViewById(R.id.btnTugasThirdFragment).setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new TugasThirdFragment())
                        .commit());

        // =================================
        // Modul7 - Student CRUD
        // =================================
        studentDAO = new StudentDAO(this);

        EditText etNama = findViewById(R.id.etNama);
        EditText etUsia = findViewById(R.id.etUsia);
        Button btnSimpan = findViewById(R.id.btnSimpan);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new StudentAdapter(studentDAO.getAllStudents(),
                student -> showEditDialog(student),
                student -> confirmDelete(student));

        recyclerView.setAdapter(adapter);

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String usiaStr = etUsia.getText().toString().trim();
            if (!nama.isEmpty() && !usiaStr.isEmpty()) {
                int usia = Integer.parseInt(usiaStr);
                studentDAO.insertStudent(nama, usia);
                etNama.setText("");
                etUsia.setText("");
                adapter.updateData(studentDAO.getAllStudents());
                Toast.makeText(MainActivity.this, "Data tersimpan", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Nama dan usia tidak boleh kosong", Toast.LENGTH_SHORT).show();
            }
        });

        // Modul8 - Web Service
        etApiName = findViewById(R.id.etApiName);
        etApiAge  = findViewById(R.id.etApiAge);
        btnSendData = findViewById(R.id.btnSendData);
        btnFetchData = findViewById(R.id.btnFetchData);
        tvApiResponse = findViewById(R.id.tvApiResponse);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:3000/") // emulator
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        // POST Data
        btnSendData.setOnClickListener(v -> {
            String name = etApiName.getText().toString().trim();
            String ageStr = etApiAge.getText().toString().trim();

            if (name.isEmpty() || ageStr.isEmpty()) {
                tvApiResponse.setText("Nama dan usia tidak boleh kosong");
                return;
            }

            int age = Integer.parseInt(ageStr);
            PostRequest request = new PostRequest(name, age);

            apiService.sendData(request).enqueue(new Callback<ApiResponse>() {
                @Override
                public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<ApiResponse.UserData> dataList = response.body().getData();
                        StringBuilder builder = new StringBuilder(response.body().getMessage() + "\nData:\n");
                        for (ApiResponse.UserData user : dataList) {
                            builder.append(user.getName()).append(" - ").append(user.getAge()).append("\n");
                        }
                        tvApiResponse.setText(builder.toString());
                        etApiName.setText("");
                        etApiAge.setText("");
                    } else {
                        tvApiResponse.setText("Error: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<ApiResponse> call, Throwable t) {
                    tvApiResponse.setText("Failure: " + t.getMessage());
                }
            });
        });

        // GET Data
        btnFetchData.setOnClickListener(v -> {
            apiService.getData().enqueue(new Callback<ApiResponse>() {
                @Override
                public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<ApiResponse.UserData> dataList = response.body().getData();
                        StringBuilder builder = new StringBuilder(response.body().getMessage() + "\nData:\n");
                        for (ApiResponse.UserData user : dataList) {
                            builder.append(user.getName()).append(" - ").append(user.getAge()).append("\n");
                        }
                        tvApiResponse.setText(builder.toString());
                    } else {
                        tvApiResponse.setText("Error: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<ApiResponse> call, Throwable t) {
                    tvApiResponse.setText("Failure: " + t.getMessage());
                }
            });
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Modul7 Dialog Edit/Delete
    private void showEditDialog(final Student student) {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText etNama = new EditText(this);
        etNama.setText(student.getName());
        etNama.setHint("Nama");

        final EditText etUsia = new EditText(this);
        etUsia.setText(String.valueOf(student.getAge()));
        etUsia.setHint("Usia");
        etUsia.setInputType(InputType.TYPE_CLASS_NUMBER);

        layout.addView(etNama);
        layout.addView(etUsia);

        new AlertDialog.Builder(this)
                .setTitle("Edit Mahasiswa")
                .setView(layout)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String namaBaru = etNama.getText().toString().trim();
                    String usiaStr = etUsia.getText().toString().trim();
                    if (!namaBaru.isEmpty() && !usiaStr.isEmpty()) {
                        int usiaBaru = Integer.parseInt(usiaStr);
                        studentDAO.updateStudent(student.getId(), namaBaru, usiaBaru);
                        adapter.updateData(studentDAO.getAllStudents());
                        Toast.makeText(MainActivity.this, "Data diperbarui", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void confirmDelete(final Student student) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Mahasiswa")
                .setMessage("Yakin ingin menghapus " + student.getName() + "?")
                .setPositiveButton("Ya", (dialog, which) -> {
                    studentDAO.deleteStudent(student.getId());
                    adapter.updateData(studentDAO.getAllStudents());
                    Toast.makeText(MainActivity.this, "Data dihapus", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}

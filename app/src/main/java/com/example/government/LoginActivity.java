package com.example.government;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.government.model.User;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private CheckBox cbRemember;
    private Button btnLogin, btnRegister;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 初始化视图
        initViews();

        // 初始化 SharedPreferences
        sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);

        // 检查是否记住密码
        checkRememberedCredentials();

        // 设置按钮点击事件
        setupClickListeners();
    }

    private void initViews() {
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        cbRemember = findViewById(R.id.cb_remember);
        btnLogin = findViewById(R.id.btn_login);
        btnRegister = findViewById(R.id.btn_register);
    }

    private void checkRememberedCredentials() {
        boolean remember = sharedPreferences.getBoolean("remember_password", false);
        if (remember) {
            String savedUsername = sharedPreferences.getString("username", "");
            String savedPassword = sharedPreferences.getString("password", "");

            etUsername.setText(savedUsername);
            etPassword.setText(savedPassword);
            cbRemember.setChecked(true);
        }
    }

    private void setupClickListeners() {
        // 登录按钮
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
                return;
            }

            // 这里应该调用实际的登录验证逻辑
            // 暂时模拟登录成功
            if (login(username, password)) {
                // 保存记住密码设置
                SharedPreferences.Editor editor = sharedPreferences.edit();
                if (cbRemember.isChecked()) {
                    editor.putString("username", username);
                    editor.putString("password", password);
                    editor.putBoolean("remember_password", true);
                } else {
                    editor.remove("username");
                    editor.remove("password");
                    editor.putBoolean("remember_password", false);
                }
                editor.apply();

                // 跳转到主页面
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "用户名或密码错误", Toast.LENGTH_SHORT).show();
            }
        });

        // 注册按钮
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // 忘记密码
        findViewById(R.id.tv_forgot_password).setOnClickListener(v -> {
            Toast.makeText(LoginActivity.this, "请联系系统管理员重置密码", Toast.LENGTH_SHORT).show();
        });
    }

    private boolean login(String username, String password) {
        // 这里应该实现实际的登录验证逻辑
        // 暂时模拟：用户名和密码都是 admin 时登录成功
        return username.equals("admin") && password.equals("admin");
    }
}
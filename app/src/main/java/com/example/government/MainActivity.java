package com.example.government;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 使用带底部导航的布局
        setContentView(R.layout.activity_main_with_nav);

        // 初始化底部导航
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (bottomNav == null) {
            Toast.makeText(this, "错误：未找到底部导航视图", Toast.LENGTH_LONG).show();
            return;
        }

        // 设置导航项点击监听器
        bottomNav.setOnNavigationItemSelectedListener(
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        int id = item.getItemId();

                        if (id == R.id.nav_home) {
                            showMessage("首页");
                            return true;
                        } else if (id == R.id.nav_warning) {
                            showMessage("市场预警");
                            return true;
                        } else if (id == R.id.nav_talent) {
                            showMessage("人才目录");
                            return true;
                        } else if (id == R.id.nav_analysis) {
                            showMessage("模型分析");
                            return true;
                        } else if (id == R.id.nav_profile) {
                            showMessage("个人中心");
                            return true;
                        }

                        return false;
                    }
                }
        );

        Toast.makeText(this, "底部导航栏已加载", Toast.LENGTH_SHORT).show();
    }

    private void showMessage(String text) {
        Toast.makeText(this, "点击了：" + text, Toast.LENGTH_SHORT).show();
    }
}
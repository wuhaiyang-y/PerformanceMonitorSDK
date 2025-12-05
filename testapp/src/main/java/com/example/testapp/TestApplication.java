package com.example.testapp;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import com.example.performancemonitor.PerformanceMonitor;

/**
 * 测试APP的Application类，在 onCreate() 中初始化SDK
 */
public class TestApplication extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 一行代码初始化性能监控SDK
        PerformanceMonitor.init(this);
    }
}

package com.example.testapp;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;



/**
 * 测试页面，包含触发卡顿和ANR的按钮
 */

public class MainActivity extends AppCompatActivity {

    private Button btnTriggerBlock;
    private Button btnTriggerAnr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnTriggerBlock = findViewById(R.id.btn_trigger_block);
        btnTriggerAnr = findViewById(R.id.btn_trigger_anr);

        // 触发卡顿：主线程执行耗时操作（1秒）
        btnTriggerBlock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    LogUtil.d("开始触发卡顿...");
                    // 主线程睡眠1秒，导致卡顿
                    Thread.sleep(1000);
                    LogUtil.d("卡顿触发结束");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // 触发ANR：主线程执行超长耗时操作（10秒）
        btnTriggerAnr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    LogUtil.d("开始触发ANR...");
                    // 主线程睡眠10秒，超过系统ANR阈值（5秒）
                    Thread.sleep(10000);
                    LogUtil.d("ANR触发结束");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
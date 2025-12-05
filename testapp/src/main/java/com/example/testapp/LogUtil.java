package com.example.testapp;

import android.util.Log;

/**
 * 测试APP的日志工具类（和SDK的LogUtil类似，用于测试APP自身的日志输出）
 */
public class LogUtil {

    private static final String TAG = "TestApp";

    public static void d(String message) {
        Log.d(TAG, message);
    }

    public static void e(String message) {
        Log.e(TAG, message);
    }
}
package com.example.performancemonitor;

import android.util.Log;

/**
 * 日志工具类，统一管理SDK的日志输出
 * 可以通过开关控制日志是否输出，方便线上环境关闭日志
 */
public class LogUtil {

    // 日志开关（线上环境可以设为false）
    private static final boolean DEBUG = true;
    // 日志标签
    private static final String TAG = "PerformanceMonitor";

    /**
     * 打印调试日志
     */
    public static void d(String message) {
        if (DEBUG) {
            Log.d(TAG, message);
        }
    }

    /**
     * 打印错误日志
     */
    public static void e(String message) {
        if (DEBUG) {
            Log.e(TAG, message);
        }
    }
}
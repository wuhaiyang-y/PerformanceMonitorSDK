package com.example.performancemonitor;

import android.content.Context;

/**
 * SDK对外暴露的入口类，提供简洁的初始化方法
 * 设计原则：不耦合APP，只依赖Android基础SDK，APP只需一行代码即可集成
 */
public class PerformanceMonitor {

    // 私有化构造方法，防止外部实例化
    private PerformanceMonitor() {}

    /**
     * SDK初始化方法，APP在Application.onCreate()中调用
     * @param context 上下文，用于获取系统服务等
     */
    public static void init(Context context) {
        // 启动流畅性监控
        FpsMonitor.getInstance().start();
        // 启动ANR监控
        AnrMonitor.getInstance().start();
    }

    /**
     * 停止所有监控（可选，用于需要主动停止的场景）
     */
    public static void stop() {
        FpsMonitor.getInstance().stop();
        AnrMonitor.getInstance().stop();
    }
}
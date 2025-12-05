package com.example.performancemonitor;

import android.os.Handler;
import android.os.Looper;

/**
 * ANR监控实现类（基础版）
 * 原理：子线程定期向主线程发送"ping"任务，如果主线程在指定时间内未响应，则认为发生ANR
 * ANR触发条件：主线程阻塞超过5秒（用户交互）或10秒（后台服务）
 */
public class AnrMonitor {

    // 单例模式
    private static final AnrMonitor INSTANCE = new AnrMonitor();
    // ANR检测间隔（5秒，与系统ANR触发时间一致）
    private static final long ANR_CHECK_INTERVAL_MS = 5000;
    // 主线程Handler，用于向主线程发送任务
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    // 监控线程
    private Thread monitorThread;
    // 监控是否正在运行
    private volatile boolean isRunning = false;
    // 主线程是否响应的标记（volatile保证多线程可见性）
    private volatile boolean isMainThreadResponsive = true;

    // 私有化构造方法
    private AnrMonitor() {}

    // 获取单例实例
    public static AnrMonitor getInstance() {
        return INSTANCE;
    }

    /**
     * 启动ANR监控
     */
    public void start() {
        if (isRunning) {
            LogUtil.d("AnrMonitor已经在运行中");
            return;
        }

        isRunning = true;
        LogUtil.d("AnrMonitor启动");

        // 创建监控线程
        monitorThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (isRunning) {
                    // 1. 重置响应标记（假设主线程阻塞）
                    isMainThreadResponsive = false;

                    // 2. 向主线程发送"ping"任务
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            // 主线程执行到这里，说明没有阻塞，更新响应标记
                            isMainThreadResponsive = true;
                        }
                    });

                    // 3. 等待指定时间（ANR检测间隔）
                    try {
                        Thread.sleep(ANR_CHECK_INTERVAL_MS);
                    } catch (InterruptedException e) {
                        LogUtil.e("AnrMonitor线程被中断：" + e.getMessage());
                        break;
                    }

                    // 4. 检查主线程是否响应
                    if (!isMainThreadResponsive) {
                        // 主线程未响应，发生ANR
                        LogUtil.e("===== 发生ANR！=====");
                        // TODO：这里可以扩展，比如收集主线程堆栈、保存到文件等
                    }
                }
            }
        }, "AnrMonitor-Thread");

        // 启动监控线程
        monitorThread.start();
    }

    /**
     * 停止ANR监控
     */
    public void stop() {
        if (!isRunning) {
            LogUtil.d("AnrMonitor未在运行中");
            return;
        }

        isRunning = false;
        // 中断监控线程（如果线程在sleep，会抛出InterruptedException）
        if (monitorThread != null && monitorThread.isAlive()) {
            monitorThread.interrupt();
        }
        LogUtil.d("AnrMonitor停止");
    }
}
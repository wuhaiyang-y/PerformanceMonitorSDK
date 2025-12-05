package com.example.performancemonitor;

import android.os.Build;
import android.view.Choreographer;

/**
 * 流畅性监控实现类
 * 原理：利用Choreographer监听屏幕刷新回调，计算每帧间隔时间
 * 正常帧率：60fps，每帧间隔约16.6ms；超过阈值（如30ms）则认为卡顿
 */
public class FpsMonitor {

    // 单例模式，确保全局只有一个监控实例
    private static final FpsMonitor INSTANCE = new FpsMonitor();
    // 正常帧间隔（60fps）：16.6ms（转换为纳秒）
    private static final long NORMAL_FRAME_INTERVAL_NS = 16_666_666;
    // 卡顿阈值：超过3倍正常间隔（50ms）则认为卡顿
    private static final long BLOCK_THRESHOLD_NS = NORMAL_FRAME_INTERVAL_NS * 3;
    // 上一帧的时间戳（纳秒）
    private long lastFrameTimeNanos = 0;
    // 监控是否正在运行
    private boolean isRunning = false;
    // 帧回调对象
    private Choreographer.FrameCallback frameCallback;

    // 私有化构造方法
    private FpsMonitor() {}

    // 获取单例实例
    public static FpsMonitor getInstance() {
        return INSTANCE;
    }

    /**
     * 启动流畅性监控
     */
    public void start() {
        if (isRunning) {
            LogUtil.d("FpsMonitor已经在运行中");
            return;
        }

        // 检查Android版本，Choreographer从API 16开始支持
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN) {
            LogUtil.e("FpsMonitor不支持当前Android版本（需要API 16+）");
            return;
        }

        isRunning = true;
        LogUtil.d("FpsMonitor启动");

        // 创建帧回调对象
        frameCallback = new Choreographer.FrameCallback() {
            @Override
            public void doFrame(long frameTimeNanos) {
                if (lastFrameTimeNanos != 0) {
                    // 计算当前帧与上一帧的间隔时间（纳秒转毫秒）
                    long frameIntervalMs = (frameTimeNanos - lastFrameTimeNanos) / 1_000_000;
                    // 计算当前帧率（fps = 1000ms / 帧间隔）
                    int fps = (int) (1000.0 / frameIntervalMs);

                    // 打印帧率信息
                    LogUtil.d("当前帧率：" + fps + "fps，帧间隔：" + frameIntervalMs + "ms");

                    // 检测卡顿：如果帧间隔超过阈值，记录卡顿信息
                    if (frameTimeNanos - lastFrameTimeNanos > BLOCK_THRESHOLD_NS) {
                        LogUtil.e("卡顿！帧间隔：" + frameIntervalMs + "ms，帧率：" + fps + "fps");
                        // TODO：这里可以扩展，比如收集卡顿堆栈、保存到文件等
                    }
                }

                // 更新上一帧时间戳
                lastFrameTimeNanos = frameTimeNanos;

                // 继续注册下一帧回调（必须，否则只会回调一次）
                if (isRunning) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };

        // 注册帧回调，开始监听
        Choreographer.getInstance().postFrameCallback(frameCallback);
    }

    /**
     * 停止流畅性监控
     */
    public void stop() {
        if (!isRunning) {
            LogUtil.d("FpsMonitor未在运行中");
            return;
        }

        isRunning = false;
        // 移除帧回调，停止监听
        if (frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
        LogUtil.d("FpsMonitor停止");
    }
}
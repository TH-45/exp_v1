package com.ai.toptea.itsm.exp_v1.common.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 监控日志是否进入休眠状态
 */
public class SleepWatcher implements Runnable {

    private static final Logger logger = LogManager.getLogger(SleepWatcher.class);

    /** 超过多久没有日志就打印休眠日志（毫秒） */
    private static final long SLEEP_INTERVAL_MS = 30_000;

    /** 检查间隔（毫秒） */
    private static final long CHECK_INTERVAL_MS = 10_000;

    /** 最近一次日志时间戳 */
    private static final AtomicLong lastLogTime = new AtomicLong(System.currentTimeMillis());

    /** 更新最近活跃时间 */
    public static void refreshActivity() {
        lastLogTime.set(System.currentTimeMillis());
    }

    /** 启动检测线程 */
    public static void startWatcher() {
        Thread watcher = new Thread(new SleepWatcher(), "SleepWatcher-Thread");
        watcher.setDaemon(true); // 守护线程，不阻塞关闭
        watcher.start();
        logger.info("SleepWatcher 启动成功，检查间隔 {} 秒，休眠阈值 {} 秒",
                CHECK_INTERVAL_MS / 1000, SLEEP_INTERVAL_MS / 1000);
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(CHECK_INTERVAL_MS);
                long now = System.currentTimeMillis();
                if (now - lastLogTime.get() >= SLEEP_INTERVAL_MS) {
                    String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    logger.info("{} [=====服务已休眠=====]", time);
                    lastLogTime.set(now); // 重置时间，避免连续打印
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } catch (Exception ex) {
                logger.error("SleepWatcher 运行异常", ex);
            }
        }
    }
}

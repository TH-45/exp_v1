package com.ai.toptea.itsm.exp_v1.common.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class SleepLogger {

    private static final Logger logger = LoggerFactory.getLogger(SleepLogger.class);

    /** 超过多久没有日志则打印休眠日志（毫秒） */
    private static final long SLEEP_INTERVAL_MS = 10_000; // 1分钟，可配置

    /** 定时器检查间隔 */
    private static final long CHECK_INTERVAL_MS = 5_000; // 10秒

    /** 最近一次日志时间 */
    private final AtomicLong lastLogTime = new AtomicLong(System.currentTimeMillis());

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    /** 启动时自动初始化定时器 */
    @javax.annotation.PostConstruct
    public void init() {
        logger.info("SleepLogger 已启动，检查间隔 {} 秒，休眠阈值 {} 秒", CHECK_INTERVAL_MS / 1000, SLEEP_INTERVAL_MS / 1000);

        scheduler.scheduleAtFixedRate(this::checkSleep, CHECK_INTERVAL_MS, CHECK_INTERVAL_MS, TimeUnit.MILLISECONDS);
    }

    /** 停止 Spring 容器时关闭定时器 */
    @PreDestroy
    public void destroy() {
        scheduler.shutdownNow();
    }

    /** 外部业务日志调用时，请使用此方法更新最近日志时间 */
    public void log(String message) {
        logger.info(message);
        lastLogTime.set(System.currentTimeMillis());
    }

    /** 检查是否需要打印休眠日志 */
    private void checkSleep() {
        long now = System.currentTimeMillis();
        if (now - lastLogTime.get() >= SLEEP_INTERVAL_MS) {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            logger.info("{} [=====服务已休眠=====]", time);
            // 重置计时，避免重复打印
            lastLogTime.set(now);
        }
    }
}

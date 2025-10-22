package com.ai.toptea.itsm.exp_v1.common.service;

import com.ai.toptea.itsm.exp_v1.common.service.SleepWatcher;
import org.apache.logging.log4j.core.*;
import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.Core;
import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Property;
import org.apache.logging.log4j.core.layout.PatternLayout;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.config.plugins.*;

import java.io.Serializable;

/**
 * 自定义日志 Appender，用于监控日志活动时间
 */
@Plugin(name = "SleepMonitorAppender", category = Core.CATEGORY_NAME, elementType = Appender.ELEMENT_TYPE, printObject = true)
public class SleepMonitorAppender extends AbstractAppender {

    protected SleepMonitorAppender(String name, Filter filter, Layout<? extends Serializable> layout, boolean ignoreExceptions) {
        super(name, filter, layout, ignoreExceptions, Property.EMPTY_ARRAY);
        SleepWatcher.startWatcher(); // 启动监控线程
    }

    @PluginFactory
    public static SleepMonitorAppender createAppender(
            @PluginAttribute("name") String name,
            @PluginElement("Filter") Filter filter) {
        return new SleepMonitorAppender(name, filter, PatternLayout.createDefaultLayout(), false);
    }

    @Override
    public void append(LogEvent event) {
        // 每次有日志输出时更新活跃时间
        SleepWatcher.refreshActivity();
    }
}

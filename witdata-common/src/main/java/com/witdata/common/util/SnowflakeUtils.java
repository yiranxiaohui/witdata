package com.witdata.common.util;

import cn.hutool.core.date.SystemClock;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.Serial;
import java.io.Serializable;

@Component
public class SnowflakeUtils implements Serializable {
    // 序列化版本号
    @Serial
    private static final long serialVersionUID = 1L;
    // 默认的开始时间戳
    public static long DEFAULT_TWEPOCH = 1701490209054L;
    // 默认的time offset
    public static long DEFAULT_TIME_OFFSET = 2000L;
    // worker id的位数
    private static final long WORKER_ID_BITS = 5L;
    // worker id的最大值
    private static final long MAX_WORKER_ID = 31L;
    // data center id的位数
    private static final long DATA_CENTER_ID_BITS = 5L;
    // data center id的最大值
    private static final long MAX_DATA_CENTER_ID = 31L;
    // sequence的位数
    private static final long SEQUENCE_BITS = 12L;
    // worker id的偏移量
    private static final long WORKER_ID_SHIFT = 12L;
    // data center id的偏移量
    private static final long DATA_CENTER_ID_SHIFT = 17L;
    // 时间戳的左移量
    private static final long TIMESTAMP_LEFT_SHIFT = 22L;
    // sequence的掩码
    private static final long SEQUENCE_MASK = 4095L;
    // 初始化epoch时间
    @Value("${safety.snowflake.epoch}")
    private long twepoch;
    // 初始化worker id
    @Value("${safety.snowflake.workerId}")
    private long workerId;
    // 初始化data center id
    @Value("${safety.snowflake.dataCenterId}")
    private long dataCenterId;
    // 是否使用系统时间
    private final boolean useSystemClock;
    // 时间偏移量
    private final long timeOffset;
    // 随机序列限制
    private final long randomSequenceLimit;
    // 序列
    private long sequence;
    // 上一次时间戳
    private long lastTimestamp;

    public SnowflakeUtils() {
        this(false, DEFAULT_TIME_OFFSET, 0L);
    }

    public SnowflakeUtils(boolean isUseSystemClock, long timeOffset, long randomSequenceLimit) {
        this.sequence = 0L;
        this.lastTimestamp = -1L;
        this.useSystemClock = isUseSystemClock;
        this.timeOffset = timeOffset;
        this.randomSequenceLimit = Assert.checkBetween(randomSequenceLimit, 0L, 4095L);
    }

    public long getWorkerId(long id) {
        return id >> 12 & 31L;
    }

    public long getDataCenterId(long id) {
        return id >> 17 & 31L;
    }

    public long getGenerateDateTime(long id) {
        return (id >> 22 & 2199023255551L) + this.twepoch;
    }

    public synchronized long nextId() {
        long timestamp = this.genTime();
        if (timestamp < this.lastTimestamp) {
            if (this.lastTimestamp - timestamp >= this.timeOffset) {
                throw new IllegalStateException(StrUtil.format("Clock moved backwards. Refusing to generate id for {}ms", this.lastTimestamp - timestamp));
            }

            timestamp = this.lastTimestamp;
        }

        if (timestamp == this.lastTimestamp) {
            long sequence = this.sequence + 1L & 4095L;
            if (sequence == 0L) {
                timestamp = this.tilNextMillis(this.lastTimestamp);
            }

            this.sequence = sequence;
        } else if (this.randomSequenceLimit > 1L) {
            this.sequence = RandomUtil.randomLong(this.randomSequenceLimit);
        } else {
            this.sequence = 0L;
        }

        this.lastTimestamp = timestamp;
        return timestamp - this.twepoch << 22 | this.dataCenterId << 17 | this.workerId << 12 | this.sequence;
    }

    public static long createId(){
        SnowflakeUtils snowflakeUtils = new SnowflakeUtils();
        return snowflakeUtils.nextId();
    }

    public String nextIdStr() {
        return Long.toString(this.nextId());
    }

    private long tilNextMillis(long lastTimestamp) {
        long timestamp;
        for(timestamp = this.genTime(); timestamp == lastTimestamp; timestamp = this.genTime()) {
        }

        if (timestamp < lastTimestamp) {
            throw new IllegalStateException(StrUtil.format("Clock moved backwards. Refusing to generate id for {}ms", new Object[]{lastTimestamp - timestamp}));
        } else {
            return timestamp;
        }
    }

    private long genTime() {
        return this.useSystemClock ? SystemClock.now() : System.currentTimeMillis();
    }
}

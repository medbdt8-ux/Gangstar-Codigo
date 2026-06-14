package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes3.dex */
abstract class NamedLoggerBase implements vd.c, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    NamedLoggerBase() {
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atDebug() {
        return super.atDebug();
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atError() {
        return super.atError();
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atInfo() {
        return super.atInfo();
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atLevel(Level level) {
        return super.atLevel(level);
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atTrace() {
        return super.atTrace();
    }

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c atWarn() {
        return super.atWarn();
    }

    @Override // vd.c
    public abstract /* synthetic */ void debug(String str);

    @Override // vd.c
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void debug(String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void debug(Marker marker, String str);

    @Override // vd.c
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void debug(Marker marker, String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void debug(Marker marker, String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void error(String str);

    @Override // vd.c
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void error(String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void error(String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void error(Marker marker, String str);

    @Override // vd.c
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void error(Marker marker, String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void error(Marker marker, String str, Object... objArr);

    @Override // vd.c
    public String getName() {
        return this.name;
    }

    @Override // vd.c
    public abstract /* synthetic */ void info(String str);

    @Override // vd.c
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void info(String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void info(String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void info(Marker marker, String str);

    @Override // vd.c
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void info(Marker marker, String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void info(Marker marker, String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // vd.c
    public abstract /* synthetic */ boolean isDebugEnabled(Marker marker);

    @Override // vd.c
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return super.isEnabledForLevel(level);
    }

    @Override // vd.c
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // vd.c
    public abstract /* synthetic */ boolean isErrorEnabled(Marker marker);

    @Override // vd.c
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // vd.c
    public abstract /* synthetic */ boolean isInfoEnabled(Marker marker);

    @Override // vd.c
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // vd.c
    public abstract /* synthetic */ boolean isTraceEnabled(Marker marker);

    @Override // vd.c
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // vd.c
    public abstract /* synthetic */ boolean isWarnEnabled(Marker marker);

    @Override // vd.c
    public /* bridge */ /* synthetic */ wd.c makeLoggingEventBuilder(Level level) {
        return super.makeLoggingEventBuilder(level);
    }

    protected Object readResolve() throws ObjectStreamException {
        return LoggerFactory.getLogger(getName());
    }

    @Override // vd.c
    public abstract /* synthetic */ void trace(String str);

    @Override // vd.c
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void trace(String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void trace(Marker marker, String str);

    @Override // vd.c
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void trace(Marker marker, String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void trace(Marker marker, String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void warn(String str);

    @Override // vd.c
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void warn(String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // vd.c
    public abstract /* synthetic */ void warn(Marker marker, String str);

    @Override // vd.c
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj);

    @Override // vd.c
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj, Object obj2);

    @Override // vd.c
    public abstract /* synthetic */ void warn(Marker marker, String str, Throwable th);

    @Override // vd.c
    public abstract /* synthetic */ void warn(Marker marker, String str, Object... objArr);
}

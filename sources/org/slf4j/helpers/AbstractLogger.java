package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractLogger implements vd.c, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;
    protected String name;

    private void a(Level level, Marker marker, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            c(level, marker, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            c(level, marker, str, new Object[]{obj, obj2}, null);
        }
    }

    private void b(Level level, Marker marker, String str, Object[] objArr) {
        Throwable throwableCandidate = MessageFormatter.getThrowableCandidate(objArr);
        if (throwableCandidate != null) {
            c(level, marker, str, MessageFormatter.trimmedCopy(objArr), throwableCandidate);
        } else {
            c(level, marker, str, objArr, null);
        }
    }

    private void d(Level level, Marker marker, String str, Throwable th) {
        c(level, marker, str, null, th);
    }

    private void e(Level level, Marker marker, String str, Object obj) {
        c(level, marker, str, new Object[]{obj}, null);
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

    protected abstract void c(Level level, Marker marker, String str, Object[] objArr, Throwable th);

    @Override // vd.c
    public void debug(String str) {
        if (isDebugEnabled()) {
            d(Level.DEBUG, null, str, null);
        }
    }

    @Override // vd.c
    public void error(String str) {
        if (isErrorEnabled()) {
            d(Level.ERROR, null, str, null);
        }
    }

    @Override // vd.c
    public String getName() {
        return this.name;
    }

    @Override // vd.c
    public void info(String str) {
        if (isInfoEnabled()) {
            d(Level.INFO, null, str, null);
        }
    }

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
    public void trace(String str) {
        if (isTraceEnabled()) {
            d(Level.TRACE, null, str, null);
        }
    }

    @Override // vd.c
    public void warn(String str) {
        if (isWarnEnabled()) {
            d(Level.WARN, null, str, null);
        }
    }

    @Override // vd.c
    public void debug(String str, Object obj) {
        if (isDebugEnabled()) {
            e(Level.DEBUG, null, str, obj);
        }
    }

    @Override // vd.c
    public void error(String str, Object obj) {
        if (isErrorEnabled()) {
            e(Level.ERROR, null, str, obj);
        }
    }

    @Override // vd.c
    public void info(String str, Object obj) {
        if (isInfoEnabled()) {
            e(Level.INFO, null, str, obj);
        }
    }

    @Override // vd.c
    public void trace(String str, Object obj) {
        if (isTraceEnabled()) {
            e(Level.TRACE, null, str, obj);
        }
    }

    @Override // vd.c
    public void warn(String str, Object obj) {
        if (isWarnEnabled()) {
            e(Level.WARN, null, str, obj);
        }
    }

    @Override // vd.c
    public void debug(String str, Object obj, Object obj2) {
        if (isDebugEnabled()) {
            a(Level.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void error(String str, Object obj, Object obj2) {
        if (isErrorEnabled()) {
            a(Level.ERROR, null, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void info(String str, Object obj, Object obj2) {
        if (isInfoEnabled()) {
            a(Level.INFO, null, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void trace(String str, Object obj, Object obj2) {
        if (isTraceEnabled()) {
            a(Level.TRACE, null, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void warn(String str, Object obj, Object obj2) {
        if (isWarnEnabled()) {
            a(Level.WARN, null, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void debug(String str, Object... objArr) {
        if (isDebugEnabled()) {
            b(Level.DEBUG, null, str, objArr);
        }
    }

    @Override // vd.c
    public void error(String str, Object... objArr) {
        if (isErrorEnabled()) {
            b(Level.ERROR, null, str, objArr);
        }
    }

    @Override // vd.c
    public void info(String str, Object... objArr) {
        if (isInfoEnabled()) {
            b(Level.INFO, null, str, objArr);
        }
    }

    @Override // vd.c
    public void trace(String str, Object... objArr) {
        if (isTraceEnabled()) {
            b(Level.TRACE, null, str, objArr);
        }
    }

    @Override // vd.c
    public void warn(String str, Object... objArr) {
        if (isWarnEnabled()) {
            b(Level.WARN, null, str, objArr);
        }
    }

    @Override // vd.c
    public void debug(String str, Throwable th) {
        if (isDebugEnabled()) {
            d(Level.DEBUG, null, str, th);
        }
    }

    @Override // vd.c
    public void error(String str, Throwable th) {
        if (isErrorEnabled()) {
            d(Level.ERROR, null, str, th);
        }
    }

    @Override // vd.c
    public void info(String str, Throwable th) {
        if (isInfoEnabled()) {
            d(Level.INFO, null, str, th);
        }
    }

    @Override // vd.c
    public void trace(String str, Throwable th) {
        if (isTraceEnabled()) {
            d(Level.TRACE, null, str, th);
        }
    }

    @Override // vd.c
    public void warn(String str, Throwable th) {
        if (isWarnEnabled()) {
            d(Level.WARN, null, str, th);
        }
    }

    @Override // vd.c
    public void debug(Marker marker, String str) {
        if (isDebugEnabled(marker)) {
            d(Level.DEBUG, marker, str, null);
        }
    }

    @Override // vd.c
    public void error(Marker marker, String str) {
        if (isErrorEnabled(marker)) {
            d(Level.ERROR, marker, str, null);
        }
    }

    @Override // vd.c
    public void info(Marker marker, String str) {
        if (isInfoEnabled(marker)) {
            d(Level.INFO, marker, str, null);
        }
    }

    @Override // vd.c
    public void trace(Marker marker, String str) {
        if (isTraceEnabled(marker)) {
            d(Level.TRACE, marker, str, null);
        }
    }

    @Override // vd.c
    public void warn(Marker marker, String str) {
        if (isWarnEnabled(marker)) {
            d(Level.WARN, marker, str, null);
        }
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object obj) {
        if (isDebugEnabled(marker)) {
            e(Level.DEBUG, marker, str, obj);
        }
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object obj) {
        if (isErrorEnabled(marker)) {
            e(Level.ERROR, marker, str, obj);
        }
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object obj) {
        if (isInfoEnabled(marker)) {
            e(Level.INFO, marker, str, obj);
        }
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object obj) {
        if (isTraceEnabled(marker)) {
            e(Level.TRACE, marker, str, obj);
        }
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object obj) {
        if (isWarnEnabled(marker)) {
            e(Level.WARN, marker, str, obj);
        }
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        if (isDebugEnabled(marker)) {
            a(Level.DEBUG, marker, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object obj, Object obj2) {
        if (isErrorEnabled(marker)) {
            a(Level.ERROR, marker, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object obj, Object obj2) {
        if (isInfoEnabled(marker)) {
            a(Level.INFO, marker, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        if (isTraceEnabled(marker)) {
            a(Level.TRACE, marker, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        if (isWarnEnabled(marker)) {
            a(Level.WARN, marker, str, obj, obj2);
        }
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object... objArr) {
        if (isDebugEnabled(marker)) {
            b(Level.DEBUG, marker, str, objArr);
        }
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object... objArr) {
        if (isErrorEnabled(marker)) {
            b(Level.ERROR, marker, str, objArr);
        }
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object... objArr) {
        if (isInfoEnabled(marker)) {
            b(Level.INFO, marker, str, objArr);
        }
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object... objArr) {
        if (isTraceEnabled(marker)) {
            b(Level.TRACE, marker, str, objArr);
        }
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object... objArr) {
        if (isWarnEnabled(marker)) {
            b(Level.WARN, marker, str, objArr);
        }
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Throwable th) {
        if (isDebugEnabled(marker)) {
            d(Level.DEBUG, marker, str, th);
        }
    }

    @Override // vd.c
    public void error(Marker marker, String str, Throwable th) {
        if (isErrorEnabled(marker)) {
            d(Level.ERROR, marker, str, th);
        }
    }

    @Override // vd.c
    public void info(Marker marker, String str, Throwable th) {
        if (isInfoEnabled(marker)) {
            d(Level.INFO, marker, str, th);
        }
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Throwable th) {
        if (isTraceEnabled(marker)) {
            d(Level.TRACE, marker, str, th);
        }
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Throwable th) {
        if (isWarnEnabled(marker)) {
            d(Level.WARN, marker, str, th);
        }
    }
}

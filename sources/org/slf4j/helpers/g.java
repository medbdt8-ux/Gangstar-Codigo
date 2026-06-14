package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Marker;
import org.slf4j.event.EventRecordingLogger;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes3.dex */
public class g implements vd.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile vd.c f81499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f81500c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Method f81501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EventRecordingLogger f81502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Queue f81503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81504h;

    public g(String str, Queue<org.slf4j.event.d> queue, boolean z10) {
        this.f81498a = str;
        this.f81503g = queue;
        this.f81504h = z10;
    }

    private vd.c a() {
        if (this.f81502f == null) {
            this.f81502f = new EventRecordingLogger(this, this.f81503g);
        }
        return this.f81502f;
    }

    @Override // vd.c
    public wd.c atDebug() {
        return delegate().atDebug();
    }

    @Override // vd.c
    public wd.c atError() {
        return delegate().atError();
    }

    @Override // vd.c
    public wd.c atInfo() {
        return delegate().atInfo();
    }

    @Override // vd.c
    public wd.c atLevel(Level level) {
        return delegate().atLevel(level);
    }

    @Override // vd.c
    public wd.c atTrace() {
        return delegate().atTrace();
    }

    @Override // vd.c
    public wd.c atWarn() {
        return delegate().atWarn();
    }

    @Override // vd.c
    public void debug(String str) {
        delegate().debug(str);
    }

    public vd.c delegate() {
        return this.f81499b != null ? this.f81499b : this.f81504h ? NOPLogger.f81469a : a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f81498a.equals(((g) obj).f81498a);
    }

    @Override // vd.c
    public void error(String str) {
        delegate().error(str);
    }

    @Override // vd.c
    public String getName() {
        return this.f81498a;
    }

    public int hashCode() {
        return this.f81498a.hashCode();
    }

    @Override // vd.c
    public void info(String str) {
        delegate().info(str);
    }

    @Override // vd.c
    public boolean isDebugEnabled() {
        return delegate().isDebugEnabled();
    }

    public boolean isDelegateEventAware() {
        Boolean bool = this.f81500c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f81501e = this.f81499b.getClass().getMethod("log", org.slf4j.event.c.class);
            this.f81500c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f81500c = Boolean.FALSE;
        }
        return this.f81500c.booleanValue();
    }

    public boolean isDelegateNOP() {
        return this.f81499b instanceof NOPLogger;
    }

    public boolean isDelegateNull() {
        return this.f81499b == null;
    }

    @Override // vd.c
    public boolean isEnabledForLevel(Level level) {
        return delegate().isEnabledForLevel(level);
    }

    @Override // vd.c
    public boolean isErrorEnabled() {
        return delegate().isErrorEnabled();
    }

    @Override // vd.c
    public boolean isInfoEnabled() {
        return delegate().isInfoEnabled();
    }

    @Override // vd.c
    public boolean isTraceEnabled() {
        return delegate().isTraceEnabled();
    }

    @Override // vd.c
    public boolean isWarnEnabled() {
        return delegate().isWarnEnabled();
    }

    public void log(org.slf4j.event.c cVar) {
        if (isDelegateEventAware()) {
            try {
                this.f81501e.invoke(this.f81499b, cVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // vd.c
    public wd.c makeLoggingEventBuilder(Level level) {
        return delegate().makeLoggingEventBuilder(level);
    }

    public void setDelegate(vd.c cVar) {
        this.f81499b = cVar;
    }

    @Override // vd.c
    public void trace(String str) {
        delegate().trace(str);
    }

    @Override // vd.c
    public void warn(String str) {
        delegate().warn(str);
    }

    @Override // vd.c
    public void debug(String str, Object obj) {
        delegate().debug(str, obj);
    }

    @Override // vd.c
    public void error(String str, Object obj) {
        delegate().error(str, obj);
    }

    @Override // vd.c
    public void info(String str, Object obj) {
        delegate().info(str, obj);
    }

    @Override // vd.c
    public boolean isDebugEnabled(Marker marker) {
        return delegate().isDebugEnabled(marker);
    }

    @Override // vd.c
    public boolean isErrorEnabled(Marker marker) {
        return delegate().isErrorEnabled(marker);
    }

    @Override // vd.c
    public boolean isInfoEnabled(Marker marker) {
        return delegate().isInfoEnabled(marker);
    }

    @Override // vd.c
    public boolean isTraceEnabled(Marker marker) {
        return delegate().isTraceEnabled(marker);
    }

    @Override // vd.c
    public boolean isWarnEnabled(Marker marker) {
        return delegate().isWarnEnabled(marker);
    }

    @Override // vd.c
    public void trace(String str, Object obj) {
        delegate().trace(str, obj);
    }

    @Override // vd.c
    public void warn(String str, Object obj) {
        delegate().warn(str, obj);
    }

    @Override // vd.c
    public void debug(String str, Object obj, Object obj2) {
        delegate().debug(str, obj, obj2);
    }

    @Override // vd.c
    public void error(String str, Object obj, Object obj2) {
        delegate().error(str, obj, obj2);
    }

    @Override // vd.c
    public void info(String str, Object obj, Object obj2) {
        delegate().info(str, obj, obj2);
    }

    @Override // vd.c
    public void trace(String str, Object obj, Object obj2) {
        delegate().trace(str, obj, obj2);
    }

    @Override // vd.c
    public void warn(String str, Object obj, Object obj2) {
        delegate().warn(str, obj, obj2);
    }

    @Override // vd.c
    public void debug(String str, Object... objArr) {
        delegate().debug(str, objArr);
    }

    @Override // vd.c
    public void error(String str, Object... objArr) {
        delegate().error(str, objArr);
    }

    @Override // vd.c
    public void info(String str, Object... objArr) {
        delegate().info(str, objArr);
    }

    @Override // vd.c
    public void trace(String str, Object... objArr) {
        delegate().trace(str, objArr);
    }

    @Override // vd.c
    public void warn(String str, Object... objArr) {
        delegate().warn(str, objArr);
    }

    @Override // vd.c
    public void debug(String str, Throwable th) {
        delegate().debug(str, th);
    }

    @Override // vd.c
    public void error(String str, Throwable th) {
        delegate().error(str, th);
    }

    @Override // vd.c
    public void info(String str, Throwable th) {
        delegate().info(str, th);
    }

    @Override // vd.c
    public void trace(String str, Throwable th) {
        delegate().trace(str, th);
    }

    @Override // vd.c
    public void warn(String str, Throwable th) {
        delegate().warn(str, th);
    }

    @Override // vd.c
    public void debug(Marker marker, String str) {
        delegate().debug(marker, str);
    }

    @Override // vd.c
    public void error(Marker marker, String str) {
        delegate().error(marker, str);
    }

    @Override // vd.c
    public void info(Marker marker, String str) {
        delegate().info(marker, str);
    }

    @Override // vd.c
    public void trace(Marker marker, String str) {
        delegate().trace(marker, str);
    }

    @Override // vd.c
    public void warn(Marker marker, String str) {
        delegate().warn(marker, str);
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object obj) {
        delegate().debug(marker, str, obj);
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object obj) {
        delegate().error(marker, str, obj);
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object obj) {
        delegate().info(marker, str, obj);
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object obj) {
        delegate().trace(marker, str, obj);
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object obj) {
        delegate().warn(marker, str, obj);
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        delegate().debug(marker, str, obj, obj2);
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object obj, Object obj2) {
        delegate().error(marker, str, obj, obj2);
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object obj, Object obj2) {
        delegate().info(marker, str, obj, obj2);
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        delegate().trace(marker, str, obj, obj2);
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        delegate().warn(marker, str, obj, obj2);
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Object... objArr) {
        delegate().debug(marker, str, objArr);
    }

    @Override // vd.c
    public void error(Marker marker, String str, Object... objArr) {
        delegate().error(marker, str, objArr);
    }

    @Override // vd.c
    public void info(Marker marker, String str, Object... objArr) {
        delegate().info(marker, str, objArr);
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Object... objArr) {
        delegate().trace(marker, str, objArr);
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Object... objArr) {
        delegate().warn(marker, str, objArr);
    }

    @Override // vd.c
    public void debug(Marker marker, String str, Throwable th) {
        delegate().debug(marker, str, th);
    }

    @Override // vd.c
    public void error(Marker marker, String str, Throwable th) {
        delegate().error(marker, str, th);
    }

    @Override // vd.c
    public void info(Marker marker, String str, Throwable th) {
        delegate().info(marker, str, th);
    }

    @Override // vd.c
    public void trace(Marker marker, String str, Throwable th) {
        delegate().trace(marker, str, th);
    }

    @Override // vd.c
    public void warn(Marker marker, String str, Throwable th) {
        delegate().warn(marker, str, th);
    }
}

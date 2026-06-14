package org.slf4j.helpers;

import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LegacyAbstractLogger extends AbstractLogger {
    private static final long serialVersionUID = -7041884104854048950L;

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atDebug() {
        return super.atDebug();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atError() {
        return super.atError();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atInfo() {
        return super.atInfo();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atLevel(Level level) {
        return super.atLevel(level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atTrace() {
        return super.atTrace();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c atWarn() {
        return super.atWarn();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return super.isEnabledForLevel(level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, vd.c
    public /* bridge */ /* synthetic */ wd.c makeLoggingEventBuilder(Level level) {
        return super.makeLoggingEventBuilder(level);
    }
}

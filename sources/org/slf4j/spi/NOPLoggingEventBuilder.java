package org.slf4j.spi;

import java.util.function.Supplier;
import org.slf4j.Marker;
import wd.c;

/* JADX INFO: loaded from: classes4.dex */
public class NOPLoggingEventBuilder implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final NOPLoggingEventBuilder f81512a = new NOPLoggingEventBuilder();

    private NOPLoggingEventBuilder() {
    }

    public static c singleton() {
        return f81512a;
    }

    @Override // wd.c
    public c addArgument(Object obj) {
        return singleton();
    }

    @Override // wd.c
    public c addKeyValue(String str, Object obj) {
        return singleton();
    }

    @Override // wd.c
    public c addMarker(Marker marker) {
        return singleton();
    }

    @Override // wd.c
    public void log() {
    }

    @Override // wd.c
    public c setCause(Throwable th) {
        return singleton();
    }

    @Override // wd.c
    public c setMessage(String str) {
        return this;
    }

    @Override // wd.c
    public c addArgument(Supplier<?> supplier) {
        return singleton();
    }

    @Override // wd.c
    public c addKeyValue(String str, Supplier<Object> supplier) {
        return singleton();
    }

    @Override // wd.c
    public void log(String str) {
    }

    @Override // wd.c
    public c setMessage(Supplier<String> supplier) {
        return this;
    }

    @Override // wd.c
    public void log(String str, Object obj) {
    }

    @Override // wd.c
    public void log(String str, Object obj, Object obj2) {
    }

    @Override // wd.c
    public void log(String str, Object... objArr) {
    }

    @Override // wd.c
    public void log(Supplier<String> supplier) {
    }
}

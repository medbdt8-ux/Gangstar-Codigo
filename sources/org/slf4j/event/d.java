package org.slf4j.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes10.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Level f81459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f81460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f81461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g f81462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f81463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f81464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Object[] f81465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List f81466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f81467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Throwable f81468j;

    public void addMarker(Marker marker) {
        if (marker == null) {
            return;
        }
        if (this.f81460b == null) {
            this.f81460b = new ArrayList(2);
        }
        this.f81460b.add(marker);
    }

    @Override // org.slf4j.event.c
    public Object[] getArgumentArray() {
        return this.f81465g;
    }

    @Override // org.slf4j.event.c
    public List<Object> getArguments() {
        Object[] objArr = this.f81465g;
        if (objArr == null) {
            return null;
        }
        return Arrays.asList(objArr);
    }

    @Override // org.slf4j.event.c
    public /* bridge */ /* synthetic */ String getCallerBoundary() {
        return super.getCallerBoundary();
    }

    @Override // org.slf4j.event.c
    public List<b> getKeyValuePairs() {
        return this.f81466h;
    }

    @Override // org.slf4j.event.c
    public Level getLevel() {
        return this.f81459a;
    }

    public g getLogger() {
        return this.f81462d;
    }

    @Override // org.slf4j.event.c
    public String getLoggerName() {
        return this.f81461c;
    }

    @Override // org.slf4j.event.c
    public List<Marker> getMarkers() {
        return this.f81460b;
    }

    @Override // org.slf4j.event.c
    public String getMessage() {
        return this.f81464f;
    }

    @Override // org.slf4j.event.c
    public String getThreadName() {
        return this.f81463e;
    }

    @Override // org.slf4j.event.c
    public Throwable getThrowable() {
        return this.f81468j;
    }

    @Override // org.slf4j.event.c
    public long getTimeStamp() {
        return this.f81467i;
    }

    public void setArgumentArray(Object[] objArr) {
        this.f81465g = objArr;
    }

    public void setLevel(Level level) {
        this.f81459a = level;
    }

    public void setLogger(g gVar) {
        this.f81462d = gVar;
    }

    public void setLoggerName(String str) {
        this.f81461c = str;
    }

    public void setMessage(String str) {
        this.f81464f = str;
    }

    public void setThreadName(String str) {
        this.f81463e = str;
    }

    public void setThrowable(Throwable th) {
        this.f81468j = th;
    }

    public void setTimeStamp(long j10) {
        this.f81467i = j10;
    }
}

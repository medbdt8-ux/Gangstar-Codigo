package org.slf4j.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    vd.c f81447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Level f81448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f81449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List f81450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f81451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List f81452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Throwable f81453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f81454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f81455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f81456j;

    public a(Level level, vd.c cVar) {
        this.f81447a = cVar;
        this.f81448b = level;
    }

    private List a() {
        if (this.f81451e == null) {
            this.f81451e = new ArrayList(3);
        }
        return this.f81451e;
    }

    private List b() {
        if (this.f81452f == null) {
            this.f81452f = new ArrayList(4);
        }
        return this.f81452f;
    }

    public void addArgument(Object obj) {
        a().add(obj);
    }

    public void addArguments(Object... objArr) {
        a().addAll(Arrays.asList(objArr));
    }

    public void addKeyValue(String str, Object obj) {
        b().add(new b(str, obj));
    }

    public void addMarker(Marker marker) {
        if (this.f81450d == null) {
            this.f81450d = new ArrayList(2);
        }
        this.f81450d.add(marker);
    }

    @Override // org.slf4j.event.c
    public Object[] getArgumentArray() {
        List list = this.f81451e;
        if (list == null) {
            return null;
        }
        return list.toArray();
    }

    @Override // org.slf4j.event.c
    public List<Object> getArguments() {
        return this.f81451e;
    }

    @Override // org.slf4j.event.c
    public String getCallerBoundary() {
        return this.f81456j;
    }

    @Override // org.slf4j.event.c
    public List<b> getKeyValuePairs() {
        return this.f81452f;
    }

    @Override // org.slf4j.event.c
    public Level getLevel() {
        return this.f81448b;
    }

    @Override // org.slf4j.event.c
    public String getLoggerName() {
        return this.f81447a.getName();
    }

    @Override // org.slf4j.event.c
    public List<Marker> getMarkers() {
        return this.f81450d;
    }

    @Override // org.slf4j.event.c
    public String getMessage() {
        return this.f81449c;
    }

    @Override // org.slf4j.event.c
    public String getThreadName() {
        return this.f81454h;
    }

    @Override // org.slf4j.event.c
    public Throwable getThrowable() {
        return this.f81453g;
    }

    @Override // org.slf4j.event.c
    public long getTimeStamp() {
        return this.f81455i;
    }

    public void setCallerBoundary(String str) {
        this.f81456j = str;
    }

    public void setMessage(String str) {
        this.f81449c = str;
    }

    public void setThrowable(Throwable th) {
        this.f81453g = th;
    }

    public void setTimeStamp(long j10) {
        this.f81455i = j10;
    }
}

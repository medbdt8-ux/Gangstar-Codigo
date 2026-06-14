package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3603ma {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C3603ma f37762c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet<ImpressionDataListener> f37763a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, List<String>> f37764b = new ConcurrentHashMap<>();

    C3603ma() {
    }

    public static synchronized C3603ma b() {
        try {
            if (f37762c == null) {
                f37762c = new C3603ma();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37762c;
    }

    public HashSet<ImpressionDataListener> a() {
        return this.f37763a;
    }

    public ConcurrentHashMap<String, List<String>> c() {
        return this.f37764b;
    }

    public void d() {
        synchronized (this) {
            this.f37763a.clear();
        }
    }

    public void a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f37763a.add(impressionDataListener);
        }
    }

    public void b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f37763a.remove(impressionDataListener);
        }
    }

    public void a(String str, List<String> list) {
        this.f37764b.put(str, list);
    }
}

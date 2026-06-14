package com.apm.insight.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.m;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ICrashCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f6143d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f6144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile i.a f6145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile i.a f6146c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f6147e = false;

    private a() {
    }

    public static a a() {
        if (f6143d == null) {
            synchronized (a.class) {
                try {
                    if (f6143d == null) {
                        f6143d = new a();
                    }
                } finally {
                }
            }
        }
        return f6143d;
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }

    public final void a(String str, i.a aVar, i.a aVar2) {
        this.f6144a = str;
        this.f6145b = aVar;
        this.f6146c = aVar2;
        if (this.f6147e) {
            return;
        }
        this.f6147e = true;
        m.a().a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }
}

package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.d6;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f7608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f7609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f7610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f7611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7613f;

    public i5(String str, com.applovin.impl.sdk.k kVar) {
        this(str, kVar, false, null);
    }

    public com.applovin.impl.sdk.k b() {
        return this.f7608a;
    }

    public String c() {
        return this.f7609b;
    }

    public boolean d() {
        return this.f7613f;
    }

    public i5(String str, com.applovin.impl.sdk.k kVar, boolean z10) {
        this(str, kVar, z10, null);
    }

    public Context a() {
        return this.f7611d;
    }

    public ScheduledFuture b(final Thread thread, final long j10) {
        if (j10 <= 0) {
            return null;
        }
        return this.f7608a.q0().b(new r6(this.f7608a, "timeout:" + this.f7609b, new Runnable() { // from class: com.applovin.impl.eb
            @Override // java.lang.Runnable
            public final void run() {
                this.f7340a.a(thread, j10);
            }
        }), d6.b.TIMEOUT, j10);
    }

    public i5(String str, com.applovin.impl.sdk.k kVar, String str2) {
        this(str, kVar, false, str2);
    }

    public void a(String str) {
        this.f7612e = str;
    }

    public i5(String str, com.applovin.impl.sdk.k kVar, boolean z10, String str2) {
        this.f7609b = str;
        this.f7608a = kVar;
        this.f7610c = kVar.O();
        this.f7611d = com.applovin.impl.sdk.k.o();
        this.f7613f = z10;
        this.f7612e = str2;
    }

    public void a(boolean z10) {
        this.f7613f = z10;
    }

    public void a(Throwable th) {
        Map map = CollectionUtils.map("source", this.f7609b);
        map.put("top_main_method", th.toString());
        map.put("details", StringUtils.emptyIfNull(this.f7612e));
        this.f7608a.D().d(d2.X0, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Thread thread, long j10) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.f7612e)) {
            mapHashMap.put("details", this.f7612e);
        }
        this.f7608a.D().a(d2.Y0, this.f7609b, mapHashMap);
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.k(this.f7609b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j10) + " seconds");
        }
    }
}

package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ironsource.wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3774wa {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39741i = "WaterfallLifeCycleHolder";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.ironsource.mediationsdk.t f39745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f39746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f39747f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ConcurrentHashMap<String, CopyOnWriteArrayList<com.ironsource.mediationsdk.t>> f39742a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39743b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39744c = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Timer f39748g = new Timer();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ConcurrentHashMap<String, AdInfo> f39749h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.ironsource.wa$a */
    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39750a;

        a(String str) {
            this.f39750a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f39750a + " from memory");
                C3774wa.this.f39742a.remove(this.f39750a);
                ironLog.verbose("waterfall size is currently " + C3774wa.this.f39742a.size());
                ironLog.verbose("removing adInfo with id " + this.f39750a + " from memory");
                C3774wa.this.f39749h.remove(this.f39750a);
                ironLog.verbose("adInfo size is currently " + C3774wa.this.f39749h.size());
            } finally {
                cancel();
            }
        }
    }

    public C3774wa(List<String> list, int i10) {
        this.f39746e = list;
        this.f39747f = i10;
    }

    public synchronized void a(com.ironsource.mediationsdk.t tVar) {
        try {
            IronLog.INTERNAL.verbose();
            com.ironsource.mediationsdk.t tVar2 = this.f39745d;
            if (tVar2 != null && !tVar2.equals(tVar)) {
                this.f39745d.q();
            }
            this.f39745d = tVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean b(com.ironsource.mediationsdk.t r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L2f
            r0.verbose()     // Catch: java.lang.Throwable -> L2f
            r1 = 1
            if (r6 == 0) goto L55
            boolean r2 = r6.o()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L10
            goto L55
        L10:
            com.ironsource.mediationsdk.t r2 = r5.f39745d     // Catch: java.lang.Throwable -> L2f
            r3 = 0
            if (r2 != 0) goto L16
            goto L56
        L16:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.w()     // Catch: java.lang.Throwable -> L2f
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L2f
            if (r2 != r4) goto L31
            com.ironsource.mediationsdk.t r2 = r5.f39745d     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.c()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = r6.c()     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            goto L55
        L2f:
            r6 = move-exception
            goto L76
        L31:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.w()     // Catch: java.lang.Throwable -> L2f
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L2f
            if (r2 == r4) goto L45
            java.util.List<java.lang.String> r2 = r5.f39746e     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = r6.j()     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L56
        L45:
            com.ironsource.mediationsdk.t r2 = r5.f39745d     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.j()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = r6.j()     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L56
        L55:
            r3 = r1
        L56:
            if (r3 == 0) goto L72
            if (r6 == 0) goto L72
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r2.<init>()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = r6.c()     // Catch: java.lang.Throwable -> L2f
            r2.append(r6)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = " will not be added to the auction request"
            r2.append(r6)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L2f
            r0.verbose(r6)     // Catch: java.lang.Throwable -> L2f
        L72:
            r6 = r3 ^ 1
            monitor-exit(r5)
            return r6
        L76:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3774wa.b(com.ironsource.mediationsdk.t):boolean");
    }

    public CopyOnWriteArrayList<com.ironsource.mediationsdk.t> c() {
        CopyOnWriteArrayList<com.ironsource.mediationsdk.t> copyOnWriteArrayList = this.f39742a.get(this.f39743b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList<>() : copyOnWriteArrayList;
    }

    public String d() {
        return this.f39743b;
    }

    public int e() {
        return this.f39742a.size();
    }

    public com.ironsource.mediationsdk.t f() {
        return this.f39745d;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean g() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.ironsource.mediationsdk.t r0 = r2.f39745d     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.u()     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = r2.f39744c     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L13:
            r0 = move-exception
            goto L18
        L15:
            r0 = 0
        L16:
            monitor-exit(r2)
            return r0
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3774wa.g():boolean");
    }

    public void a(CopyOnWriteArrayList<com.ironsource.mediationsdk.t> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        b();
        this.f39742a.put(str, copyOnWriteArrayList);
        if (!TextUtils.isEmpty(this.f39744c)) {
            if (g()) {
                ironLog.verbose("ad from previous waterfall " + this.f39744c + " is still showing - the current waterfall " + this.f39743b + " will be deleted instead");
                String str2 = this.f39743b;
                this.f39743b = this.f39744c;
                this.f39744c = str2;
            }
            this.f39748g.schedule(new a(this.f39744c), this.f39747f);
        }
        this.f39744c = this.f39743b;
        this.f39743b = str;
    }

    private void b() {
        for (com.ironsource.mediationsdk.t tVar : c()) {
            if (!tVar.equals(this.f39745d)) {
                tVar.q();
            }
        }
    }

    public boolean a() {
        return this.f39742a.size() > 5;
    }

    public void a(String str, W8 w82, C3809yb c3809yb) {
        if (TextUtils.isEmpty(str) || w82 == null) {
            return;
        }
        this.f39749h.put(str, new AdInfo(w82, c3809yb));
    }

    public AdInfo a(String str) {
        if (this.f39749h.containsKey(str)) {
            return this.f39749h.get(str);
        }
        return null;
    }
}

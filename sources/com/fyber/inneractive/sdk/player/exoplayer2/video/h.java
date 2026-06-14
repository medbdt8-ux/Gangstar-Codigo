package com.fyber.inneractive.sdk.player.exoplayer2.video;

import android.view.WindowManager;
import com.fyber.inneractive.sdk.config.IAConfigManager;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f18145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f18154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f18155k;

    public h() {
        double refreshRate = ((WindowManager) IAConfigManager.O.f15251v.a().getSystemService("window")).getDefaultDisplay().getRefreshRate();
        this.f18146b = true;
        this.f18145a = g.f18140e;
        long j10 = (long) (1.0E9d / refreshRate);
        this.f18147c = j10;
        this.f18148d = (j10 * 80) / 100;
    }
}

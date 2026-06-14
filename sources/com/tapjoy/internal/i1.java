package com.tapjoy.internal;

import com.tapjoy.TJSession;
import com.tapjoy.TapjoyConnectCore;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f53346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f53347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f53348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f53349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f53350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f53351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f53352h;

    public i1() {
        Intrinsics.checkNotNullParameter("", "id");
        this.f53345a = "";
        this.f53346b = null;
        this.f53347c = null;
        this.f53348d = null;
        this.f53349e = null;
        this.f53350f = null;
        this.f53351g = null;
        this.f53352h = null;
        if (TapjoyConnectCore.getInstance().getContext() != null) {
            TJSession tJSession = c.f53268e.f53271c;
            this.f53345a = tJSession.getSessionId();
            this.f53346b = tJSession.getSessionLastLength();
            this.f53347c = tJSession.getSessionLastTime();
            this.f53348d = Integer.valueOf(tJSession.getSessionTotalCount());
            this.f53349e = tJSession.getSessionTotalLength();
            this.f53350f = tJSession.getDuration();
            this.f53351g = Integer.valueOf(tJSession.getSessionWeeklyFrequency());
            this.f53352h = Integer.valueOf(tJSession.getSessionMonthlyFrequency());
        }
    }
}

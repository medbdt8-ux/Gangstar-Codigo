package com.tapjoy.internal;

import com.ironsource.C3411b4;
import com.tapjoy.TJUser;
import com.tapjoy.TapjoyUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f53366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f53367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f53368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m0 f53369e;

    public l1() {
        List tags = kotlin.collections.b0.emptyList();
        m0 analytics = new m0();
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f53365a = null;
        this.f53366b = null;
        this.f53367c = null;
        this.f53368d = tags;
        this.f53369e = analytics;
        TJUser tJUser = TJUser.INSTANCE;
        this.f53365a = tJUser.getUserIdIfNotEmpty();
        this.f53366b = tJUser.getUserLevelIfNeeded();
        this.f53367c = tJUser.getUserSegmentInt();
        this.f53368d = kotlin.collections.b0.toList(tJUser.getUserTags());
    }

    public final void a(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "publisher_user_id", this.f53365a, true);
        TapjoyUtil.safePut(params, "user_segment", TJUser.INSTANCE.getUserSegmentString(), true);
        TapjoyUtil.safePut(params, "user_level", this.f53366b);
        int i10 = 0;
        for (Object obj : this.f53368d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            TapjoyUtil.safePut(params, "user_tags[" + i10 + C3411b4.j.f36702e, (String) obj, true);
            i10 = i11;
        }
        m0 m0Var = this.f53369e;
        m0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "uptime", m0Var.f53370a);
        f1 f1Var = m0Var.f53371b;
        f1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "purchase_currency", f1Var.f53297a, true);
        TapjoyUtil.safePut(params, "purchase_total_price", f1Var.f53298b);
        TapjoyUtil.safePut(params, "purchase_last_price", f1Var.f53300d);
        TapjoyUtil.safePut(params, "purchase_last_at", f1Var.f53299c);
        TapjoyUtil.safePut(params, "purchase_total_count", f1Var.f53301e);
    }
}

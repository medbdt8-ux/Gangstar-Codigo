package com.iab.omid.library.kidoznet;

import android.content.Context;
import com.iab.omid.library.kidoznet.internal.i;
import com.iab.omid.library.kidoznet.utils.e;
import com.iab.omid.library.kidoznet.utils.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33459a;

    private void b(Context context) {
        g.a(context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.12-Kidoznet";
    }

    void c() {
        g.a();
        com.iab.omid.library.kidoznet.internal.a.a().d();
    }

    void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        i.c().a(context);
        com.iab.omid.library.kidoznet.internal.b.g().a(context);
        com.iab.omid.library.kidoznet.utils.a.a(context);
        com.iab.omid.library.kidoznet.utils.c.a(context);
        e.a(context);
        com.iab.omid.library.kidoznet.internal.g.b().a(context);
        com.iab.omid.library.kidoznet.internal.a.a().a(context);
    }

    boolean b() {
        return this.f33459a;
    }

    void a(boolean z10) {
        this.f33459a = z10;
    }
}

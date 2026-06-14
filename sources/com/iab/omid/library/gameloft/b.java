package com.iab.omid.library.gameloft;

import android.content.Context;
import com.iab.omid.library.gameloft.internal.i;
import com.iab.omid.library.gameloft.utils.e;
import com.iab.omid.library.gameloft.utils.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33058a;

    private void b(Context context) {
        g.a(context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.11-Gameloft";
    }

    void c() {
        g.a();
        com.iab.omid.library.gameloft.internal.a.a().d();
    }

    void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        i.c().a(context);
        com.iab.omid.library.gameloft.internal.b.g().a(context);
        com.iab.omid.library.gameloft.utils.a.a(context);
        com.iab.omid.library.gameloft.utils.c.a(context);
        e.a(context);
        com.iab.omid.library.gameloft.internal.g.b().a(context);
        com.iab.omid.library.gameloft.internal.a.a().a(context);
    }

    boolean b() {
        return this.f33058a;
    }

    void a(boolean z10) {
        this.f33058a = z10;
    }
}

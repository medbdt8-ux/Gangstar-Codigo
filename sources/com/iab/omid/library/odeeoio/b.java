package com.iab.omid.library.odeeoio;

import android.content.Context;
import com.iab.omid.library.odeeoio.internal.i;
import com.iab.omid.library.odeeoio.internal.j;
import com.iab.omid.library.odeeoio.utils.e;
import com.iab.omid.library.odeeoio.utils.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33723a;

    private void b(Context context) {
        g.a(context, "Application Context cannot be null");
    }

    public String a() {
        return "1.5.2-Odeeoio";
    }

    public void c() {
        g.a();
        com.iab.omid.library.odeeoio.internal.a.a().d();
    }

    public void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        i.c().a(context);
        com.iab.omid.library.odeeoio.internal.b.g().a(context);
        com.iab.omid.library.odeeoio.utils.a.a(context);
        com.iab.omid.library.odeeoio.utils.c.a(context);
        e.a(context);
        com.iab.omid.library.odeeoio.internal.g.b().a(context);
        com.iab.omid.library.odeeoio.internal.a.a().a(context);
        j.b().a(context);
    }

    public boolean b() {
        return this.f33723a;
    }

    public void a(boolean z10) {
        this.f33723a = z10;
    }
}

package com.iab.omid.library.audiomob;

import android.content.Context;
import com.iab.omid.library.audiomob.internal.i;
import com.iab.omid.library.audiomob.internal.j;
import com.iab.omid.library.audiomob.utils.e;
import com.iab.omid.library.audiomob.utils.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32658a;

    private void b(Context context) {
        g.a(context, "Application Context cannot be null");
    }

    String a() {
        return "1.5.4-Audiomob";
    }

    void c() {
        g.a();
        com.iab.omid.library.audiomob.internal.a.a().d();
    }

    void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        i.c().a(context);
        com.iab.omid.library.audiomob.internal.b.g().a(context);
        com.iab.omid.library.audiomob.utils.a.a(context);
        com.iab.omid.library.audiomob.utils.c.a(context);
        e.a(context);
        com.iab.omid.library.audiomob.internal.g.b().a(context);
        com.iab.omid.library.audiomob.internal.a.a().a(context);
        j.b().a(context);
    }

    boolean b() {
        return this.f32658a;
    }

    void a(boolean z10) {
        this.f32658a = z10;
    }
}

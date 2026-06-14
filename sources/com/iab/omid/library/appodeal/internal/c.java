package com.iab.omid.library.appodeal.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f32543c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.appodeal.adsession.a> f32544a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.appodeal.adsession.a> f32545b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f32543c;
    }

    public Collection<com.iab.omid.library.appodeal.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f32545b);
    }

    public Collection<com.iab.omid.library.appodeal.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f32544a);
    }

    public boolean d() {
        return this.f32545b.size() > 0;
    }

    public void a(com.iab.omid.library.appodeal.adsession.a aVar) {
        this.f32544a.add(aVar);
    }

    public void b(com.iab.omid.library.appodeal.adsession.a aVar) {
        boolean zD = d();
        this.f32544a.remove(aVar);
        this.f32545b.remove(aVar);
        if (!zD || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.appodeal.adsession.a aVar) {
        boolean zD = d();
        this.f32545b.add(aVar);
        if (zD) {
            return;
        }
        i.c().d();
    }
}

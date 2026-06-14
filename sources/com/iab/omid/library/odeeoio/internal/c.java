package com.iab.omid.library.odeeoio.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f33743c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.odeeoio.adsession.a> f33744a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.odeeoio.adsession.a> f33745b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f33743c;
    }

    public Collection<com.iab.omid.library.odeeoio.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f33745b);
    }

    public Collection<com.iab.omid.library.odeeoio.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f33744a);
    }

    public boolean d() {
        return this.f33745b.size() > 0;
    }

    public void a(com.iab.omid.library.odeeoio.adsession.a aVar) {
        this.f33744a.add(aVar);
    }

    public void b(com.iab.omid.library.odeeoio.adsession.a aVar) {
        boolean zD = d();
        this.f33744a.remove(aVar);
        this.f33745b.remove(aVar);
        if (!zD || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.odeeoio.adsession.a aVar) {
        boolean zD = d();
        this.f33745b.add(aVar);
        if (zD) {
            return;
        }
        i.c().d();
    }
}

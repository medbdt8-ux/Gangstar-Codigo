package com.iab.omid.library.gameloft.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f33078c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.gameloft.adsession.a> f33079a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.gameloft.adsession.a> f33080b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f33078c;
    }

    public Collection<com.iab.omid.library.gameloft.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f33080b);
    }

    public Collection<com.iab.omid.library.gameloft.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f33079a);
    }

    public boolean d() {
        return this.f33080b.size() > 0;
    }

    public void a(com.iab.omid.library.gameloft.adsession.a aVar) {
        this.f33079a.add(aVar);
    }

    public void b(com.iab.omid.library.gameloft.adsession.a aVar) {
        boolean zD = d();
        this.f33079a.remove(aVar);
        this.f33080b.remove(aVar);
        if (!zD || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.gameloft.adsession.a aVar) {
        boolean zD = d();
        this.f33080b.add(aVar);
        if (zD) {
            return;
        }
        i.c().d();
    }
}

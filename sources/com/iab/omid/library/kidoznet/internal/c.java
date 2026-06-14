package com.iab.omid.library.kidoznet.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f33479c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.kidoznet.adsession.a> f33480a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.kidoznet.adsession.a> f33481b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f33479c;
    }

    public Collection<com.iab.omid.library.kidoznet.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f33481b);
    }

    public Collection<com.iab.omid.library.kidoznet.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f33480a);
    }

    public boolean d() {
        return this.f33481b.size() > 0;
    }

    public void a(com.iab.omid.library.kidoznet.adsession.a aVar) {
        this.f33480a.add(aVar);
    }

    public void b(com.iab.omid.library.kidoznet.adsession.a aVar) {
        boolean zD = d();
        this.f33480a.remove(aVar);
        this.f33481b.remove(aVar);
        if (!zD || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.kidoznet.adsession.a aVar) {
        boolean zD = d();
        this.f33481b.add(aVar);
        if (zD) {
            return;
        }
        i.c().d();
    }
}

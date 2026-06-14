package com.iab.omid.library.audiomob.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f32678c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.audiomob.adsession.a> f32679a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.audiomob.adsession.a> f32680b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f32678c;
    }

    public Collection<com.iab.omid.library.audiomob.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f32680b);
    }

    public Collection<com.iab.omid.library.audiomob.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f32679a);
    }

    public boolean d() {
        return this.f32680b.size() > 0;
    }

    public void a(com.iab.omid.library.audiomob.adsession.a aVar) {
        this.f32679a.add(aVar);
    }

    public void b(com.iab.omid.library.audiomob.adsession.a aVar) {
        boolean zD = d();
        this.f32679a.remove(aVar);
        this.f32680b.remove(aVar);
        if (!zD || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.audiomob.adsession.a aVar) {
        boolean zD = d();
        this.f32680b.add(aVar);
        if (zD) {
            return;
        }
        i.c().d();
    }
}

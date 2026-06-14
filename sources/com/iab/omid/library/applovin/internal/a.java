package com.iab.omid.library.applovin.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f32400f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.applovin.utils.f f32401a = new com.iab.omid.library.applovin.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f32402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f32404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32405e;

    private a(d dVar) {
        this.f32404d = dVar;
    }

    public static a a() {
        return f32400f;
    }

    private void c() {
        if (!this.f32403c || this.f32402b == null) {
            return;
        }
        Iterator<com.iab.omid.library.applovin.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public Date b() {
        Date date = this.f32402b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f32401a.a();
        Date date = this.f32402b;
        if (date == null || dateA.after(date)) {
            this.f32402b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f32403c) {
            return;
        }
        this.f32404d.a(context);
        this.f32404d.a(this);
        this.f32404d.e();
        this.f32405e = this.f32404d.c();
        this.f32403c = true;
    }

    @Override // com.iab.omid.library.applovin.internal.d.a
    public void a(boolean z10) {
        if (!this.f32405e && z10) {
            d();
        }
        this.f32405e = z10;
    }
}

package com.iab.omid.library.odeeoio.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.odeeoio.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33736f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.odeeoio.utils.f f33737a = new com.iab.omid.library.odeeoio.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33741e;

    private a(d dVar) {
        this.f33740d = dVar;
    }

    public static a a() {
        return f33736f;
    }

    private void c() {
        if (!this.f33739c || this.f33738b == null) {
            return;
        }
        Iterator<com.iab.omid.library.odeeoio.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33738b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33737a.a();
        Date date = this.f33738b;
        if (date == null || dateA.after(date)) {
            this.f33738b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33739c) {
            return;
        }
        this.f33740d.a(context);
        this.f33740d.a(this);
        this.f33740d.e();
        this.f33741e = this.f33740d.c();
        this.f33739c = true;
    }

    @Override // com.iab.omid.library.odeeoio.internal.d.a
    public void a(boolean z10) {
        if (!this.f33741e && z10) {
            d();
        }
        this.f33741e = z10;
    }
}

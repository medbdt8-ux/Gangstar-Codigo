package com.iab.omid.library.gameloft.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.gameloft.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33071f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.gameloft.utils.f f33072a = new com.iab.omid.library.gameloft.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33076e;

    private a(d dVar) {
        this.f33075d = dVar;
    }

    public static a a() {
        return f33071f;
    }

    private void c() {
        if (!this.f33074c || this.f33073b == null) {
            return;
        }
        Iterator<com.iab.omid.library.gameloft.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33073b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33072a.a();
        Date date = this.f33073b;
        if (date == null || dateA.after(date)) {
            this.f33073b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33074c) {
            return;
        }
        this.f33075d.a(context);
        this.f33075d.a(this);
        this.f33075d.e();
        this.f33076e = this.f33075d.c();
        this.f33074c = true;
    }

    @Override // com.iab.omid.library.gameloft.internal.d.a
    public void a(boolean z10) {
        if (!this.f33076e && z10) {
            d();
        }
        this.f33076e = z10;
    }
}

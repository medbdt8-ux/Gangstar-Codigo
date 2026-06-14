package com.iab.omid.library.fyber.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.fyber.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f32936f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.fyber.utils.f f32937a = new com.iab.omid.library.fyber.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f32938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f32940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32941e;

    private a(d dVar) {
        this.f32940d = dVar;
    }

    public static a a() {
        return f32936f;
    }

    private void c() {
        if (!this.f32939c || this.f32938b == null) {
            return;
        }
        Iterator<com.iab.omid.library.fyber.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public Date b() {
        Date date = this.f32938b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f32937a.a();
        Date date = this.f32938b;
        if (date == null || dateA.after(date)) {
            this.f32938b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f32939c) {
            return;
        }
        this.f32940d.a(context);
        this.f32940d.a(this);
        this.f32940d.e();
        this.f32941e = this.f32940d.c();
        this.f32939c = true;
    }

    @Override // com.iab.omid.library.fyber.internal.d.a
    public void a(boolean z10) {
        if (!this.f32941e && z10) {
            d();
        }
        this.f32941e = z10;
    }
}

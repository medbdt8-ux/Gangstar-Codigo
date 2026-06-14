package com.iab.omid.library.appodeal.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.appodeal.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f32536f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.appodeal.utils.f f32537a = new com.iab.omid.library.appodeal.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f32538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f32540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32541e;

    private a(d dVar) {
        this.f32540d = dVar;
    }

    public static a a() {
        return f32536f;
    }

    private void c() {
        if (!this.f32539c || this.f32538b == null) {
            return;
        }
        Iterator<com.iab.omid.library.appodeal.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public Date b() {
        Date date = this.f32538b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f32537a.a();
        Date date = this.f32538b;
        if (date == null || dateA.after(date)) {
            this.f32538b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f32539c) {
            return;
        }
        this.f32540d.a(context);
        this.f32540d.a(this);
        this.f32540d.e();
        this.f32541e = this.f32540d.c();
        this.f32539c = true;
    }

    @Override // com.iab.omid.library.appodeal.internal.d.a
    public void a(boolean z10) {
        if (!this.f32541e && z10) {
            d();
        }
        this.f32541e = z10;
    }
}

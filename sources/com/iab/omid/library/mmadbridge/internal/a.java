package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.mmadbridge.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33601f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.mmadbridge.utils.f f33602a = new com.iab.omid.library.mmadbridge.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33606e;

    private a(d dVar) {
        this.f33605d = dVar;
    }

    public static a a() {
        return f33601f;
    }

    private void c() {
        if (!this.f33604c || this.f33603b == null) {
            return;
        }
        Iterator<com.iab.omid.library.mmadbridge.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33603b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33602a.a();
        Date date = this.f33603b;
        if (date == null || dateA.after(date)) {
            this.f33603b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33604c) {
            return;
        }
        this.f33605d.a(context);
        this.f33605d.a(this);
        this.f33605d.e();
        this.f33606e = this.f33605d.c();
        this.f33604c = true;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.d.a
    public void a(boolean z10) {
        if (!this.f33606e && z10) {
            d();
        }
        this.f33606e = z10;
    }
}

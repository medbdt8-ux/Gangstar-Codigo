package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.ironsrc.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33200f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.ironsrc.utils.f f33201a = new com.iab.omid.library.ironsrc.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33205e;

    private a(d dVar) {
        this.f33204d = dVar;
    }

    public static a a() {
        return f33200f;
    }

    private void c() {
        if (!this.f33203c || this.f33202b == null) {
            return;
        }
        Iterator<com.iab.omid.library.ironsrc.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33202b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33201a.a();
        Date date = this.f33202b;
        if (date == null || dateA.after(date)) {
            this.f33202b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33203c) {
            return;
        }
        this.f33204d.a(context);
        this.f33204d.a(this);
        this.f33204d.e();
        this.f33205e = this.f33204d.c();
        this.f33203c = true;
    }

    @Override // com.iab.omid.library.ironsrc.internal.d.a
    public void a(boolean z10) {
        if (!this.f33205e && z10) {
            d();
        }
        this.f33205e = z10;
    }
}

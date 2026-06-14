package com.iab.omid.library.kidoznet.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.kidoznet.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33472f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.kidoznet.utils.f f33473a = new com.iab.omid.library.kidoznet.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33477e;

    private a(d dVar) {
        this.f33476d = dVar;
    }

    public static a a() {
        return f33472f;
    }

    private void c() {
        if (!this.f33475c || this.f33474b == null) {
            return;
        }
        Iterator<com.iab.omid.library.kidoznet.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33474b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33473a.a();
        Date date = this.f33474b;
        if (date == null || dateA.after(date)) {
            this.f33474b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33475c) {
            return;
        }
        this.f33476d.a(context);
        this.f33476d.a(this);
        this.f33476d.e();
        this.f33477e = this.f33476d.c();
        this.f33475c = true;
    }

    @Override // com.iab.omid.library.kidoznet.internal.d.a
    public void a(boolean z10) {
        if (!this.f33477e && z10) {
            d();
        }
        this.f33477e = z10;
    }
}

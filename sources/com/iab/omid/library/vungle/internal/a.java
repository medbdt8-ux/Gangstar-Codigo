package com.iab.omid.library.vungle.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.vungle.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f34005f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.vungle.utils.f f34006a = new com.iab.omid.library.vungle.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f34007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f34009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34010e;

    private a(d dVar) {
        this.f34009d = dVar;
    }

    public static a a() {
        return f34005f;
    }

    private void c() {
        if (!this.f34008c || this.f34007b == null) {
            return;
        }
        Iterator<com.iab.omid.library.vungle.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public Date b() {
        Date date = this.f34007b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f34006a.a();
        Date date = this.f34007b;
        if (date == null || dateA.after(date)) {
            this.f34007b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f34008c) {
            return;
        }
        this.f34009d.a(context);
        this.f34009d.a(this);
        this.f34009d.e();
        this.f34010e = this.f34009d.c();
        this.f34008c = true;
    }

    @Override // com.iab.omid.library.vungle.internal.d.a
    public void a(boolean z10) {
        if (!this.f34010e && z10) {
            d();
        }
        this.f34010e = z10;
    }
}

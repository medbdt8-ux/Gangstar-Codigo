package com.iab.omid.library.unity3d.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.unity3d.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f33872f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.unity3d.utils.f f33873a = new com.iab.omid.library.unity3d.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f33874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f33876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33877e;

    private a(d dVar) {
        this.f33876d = dVar;
    }

    public static a a() {
        return f33872f;
    }

    private void c() {
        if (!this.f33875c || this.f33874b == null) {
            return;
        }
        Iterator<com.iab.omid.library.unity3d.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f33874b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f33873a.a();
        Date date = this.f33874b;
        if (date == null || dateA.after(date)) {
            this.f33874b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f33875c) {
            return;
        }
        this.f33876d.a(context);
        this.f33876d.a(this);
        this.f33876d.e();
        this.f33877e = this.f33876d.c();
        this.f33875c = true;
    }

    @Override // com.iab.omid.library.unity3d.internal.d.a
    public void a(boolean z10) {
        if (!this.f33877e && z10) {
            d();
        }
        this.f33877e = z10;
    }
}

package com.iab.omid.library.audiomob.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.audiomob.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f32671f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.audiomob.utils.f f32672a = new com.iab.omid.library.audiomob.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f32673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f32675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32676e;

    private a(d dVar) {
        this.f32675d = dVar;
    }

    public static a a() {
        return f32671f;
    }

    private void c() {
        if (!this.f32674c || this.f32673b == null) {
            return;
        }
        Iterator<com.iab.omid.library.audiomob.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public Date b() {
        Date date = this.f32673b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f32672a.a();
        Date date = this.f32673b;
        if (date == null || dateA.after(date)) {
            this.f32673b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f32674c) {
            return;
        }
        this.f32675d.a(context);
        this.f32675d.a(this);
        this.f32675d.e();
        this.f32676e = this.f32675d.c();
        this.f32674c = true;
    }

    @Override // com.iab.omid.library.audiomob.internal.d.a
    public void a(boolean z10) {
        if (!this.f32676e && z10) {
            d();
        }
        this.f32676e = z10;
    }
}

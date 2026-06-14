package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.internal.d;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f32806f = new a(new d());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.iab.omid.library.bytedance2.utils.f f32807a = new com.iab.omid.library.bytedance2.utils.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f32808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f32810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32811e;

    private a(d dVar) {
        this.f32810d = dVar;
    }

    public static a a() {
        return f32806f;
    }

    private void c() {
        if (!this.f32809c || this.f32808b == null) {
            return;
        }
        Iterator<com.iab.omid.library.bytedance2.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(b());
        }
    }

    public Date b() {
        Date date = this.f32808b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date dateA = this.f32807a.a();
        Date date = this.f32808b;
        if (date == null || dateA.after(date)) {
            this.f32808b = dateA;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (this.f32809c) {
            return;
        }
        this.f32810d.a(context);
        this.f32810d.a(this);
        this.f32810d.e();
        this.f32811e = this.f32810d.c();
        this.f32809c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z10) {
        if (!this.f32811e && z10) {
            d();
        }
        this.f32811e = z10;
    }
}

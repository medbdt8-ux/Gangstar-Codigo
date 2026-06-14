package com.fyber.inneractive.sdk.cache.session;

import com.fyber.inneractive.sdk.util.o;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.cache.session.enums.a f15169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.cache.session.enums.c f15170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f15171c;

    public d(e eVar, com.fyber.inneractive.sdk.cache.session.enums.a aVar, com.fyber.inneractive.sdk.cache.session.enums.c cVar) {
        this.f15171c = eVar;
        this.f15169a = aVar;
        this.f15170b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f15171c.f15174c) {
            try {
                com.fyber.inneractive.sdk.cache.session.enums.a aVar = this.f15169a;
                if (aVar != com.fyber.inneractive.sdk.cache.session.enums.a.NEW_SESSION) {
                    g gVar = (g) this.f15171c.f15172a.f15182a.get(this.f15170b);
                    if (gVar != null) {
                        int i10 = f.f15177a[aVar.ordinal()];
                        if (i10 == 1) {
                            gVar.f15179b++;
                        } else if (i10 == 2) {
                            gVar.f15180c++;
                        } else if (i10 == 3) {
                            gVar.f15178a++;
                        }
                    }
                } else {
                    this.f15171c.f15172a = new i();
                }
                try {
                    o.a(o.f18820a, e.a(this.f15171c).toString().getBytes("UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
                this.f15171c.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

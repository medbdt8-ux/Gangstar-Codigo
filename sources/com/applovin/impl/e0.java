package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e0 extends c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f7233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f7234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f7235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f7236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a f7238l;

    public interface a {
        void a(Uri uri);
    }

    public e0(String str, com.applovin.impl.sdk.ad.b bVar, String str2, com.applovin.impl.sdk.k kVar, a aVar) {
        this(str, bVar, bVar.S(), true, str2, kVar, aVar);
    }

    private void a(Uri uri) {
        a aVar;
        if (this.f7016e.get() || (aVar = this.f7238l) == null) {
            return;
        }
        aVar.a(uri);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        String strA = this.f7237k.G().a(a(), this.f7232f, this.f7233g.getCachePrefix(), this.f7234h, this.f7235i, this.f7237k.G().a(this.f7232f, this.f7233g), this.f7236j, f2.a((AppLovinAdImpl) this.f7233g));
        if (TextUtils.isEmpty(strA)) {
            a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        File fileA = this.f7237k.G().a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7014c.b(this.f7013b, "Unable to retrieve File for cached filename = " + strA);
            }
            a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7014c.b(this.f7013b, "Unable to extract Uri from file");
            }
            a((Uri) null);
            return Boolean.FALSE;
        }
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        a(uriFromFile);
        return Boolean.TRUE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f7232f.equals(((e0) obj).f7232f);
    }

    public int hashCode() {
        String str = this.f7232f;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public e0(String str, com.applovin.impl.sdk.ad.b bVar, List list, boolean z10, String str2, com.applovin.impl.sdk.k kVar, a aVar) {
        super("AsyncTaskCacheResource", kVar);
        this.f7232f = str;
        this.f7233g = bVar;
        this.f7234h = list;
        this.f7235i = z10;
        this.f7236j = str2;
        this.f7237k = kVar;
        this.f7238l = aVar;
    }
}

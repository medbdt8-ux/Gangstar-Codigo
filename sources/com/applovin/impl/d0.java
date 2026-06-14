package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.e0;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class d0 extends c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f7073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f7074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f7075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private StringBuffer f7076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f7077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ExecutorService f7078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f7079m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f7080n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f7081o;

    class a implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7082a;

        a(String str) {
            this.f7082a = str;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                if (((Boolean) d0.this.f7012a.a(x4.T0)).booleanValue()) {
                    synchronized (d0.this.f7077k) {
                        StringUtils.replaceAll(d0.this.f7076j, this.f7082a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(d0.this.f7076j, this.f7082a, uri.toString());
                }
                d0.this.f7073g.a(uri.toString(), this.f7082a);
                return;
            }
            com.applovin.impl.sdk.o oVar = d0.this.f7014c;
            if (com.applovin.impl.sdk.o.a()) {
                d0 d0Var = d0.this;
                d0Var.f7014c.a(d0Var.f7013b, "Failed to cache JavaScript resource " + this.f7082a);
            }
            if (d0.this.f7075i != null) {
                d0.this.f7075i.a(d0.this.f7072f, true);
            }
        }
    }

    class b implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7086c;

        b(String str, String str2, String str3) {
            this.f7084a = str;
            this.f7085b = str2;
            this.f7086c = str3;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                if (((Boolean) d0.this.f7012a.a(x4.T0)).booleanValue()) {
                    synchronized (d0.this.f7077k) {
                        StringUtils.replaceAll(d0.this.f7076j, this.f7084a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(d0.this.f7076j, this.f7084a, uri.toString());
                }
                d0.this.f7073g.a(uri.toString(), this.f7084a);
                return;
            }
            if (!d0.this.f7073g.Q().contains(this.f7085b + this.f7086c) || d0.this.f7075i == null) {
                return;
            }
            d0.this.f7075i.a(d0.this.f7072f, true);
        }
    }

    public interface c {
        void a(String str, boolean z10);
    }

    public d0(String str, com.applovin.impl.sdk.ad.b bVar, List list, ExecutorService executorService, String str2, com.applovin.impl.sdk.k kVar, c cVar) {
        super("AsyncTaskCacheHTMLResources", kVar);
        this.f7072f = str;
        this.f7073g = bVar;
        this.f7074h = list;
        this.f7078l = executorService;
        this.f7079m = str2;
        this.f7075i = cVar;
        this.f7076j = new StringBuffer(str);
        this.f7077k = new Object();
    }

    private Collection f() {
        HashSet hashSet = new HashSet();
        for (char c10 : ((String) this.f7012a.a(x4.D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c10));
        }
        hashSet.add('\"');
        return hashSet;
    }

    private void a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f7078l.submit((e0) it.next()));
        }
        this.f7081o = arrayList;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                ((Future) it2.next()).get();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashSet d() {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.d0.d():java.util.HashSet");
    }

    private HashSet e() {
        HashSet hashSet = new HashSet();
        for (String str : StringUtils.getRegexMatches(StringUtils.match(this.f7072f, (String) this.f7012a.a(x4.f9863h5)), 1)) {
            if (this.f7016e.get()) {
                return null;
            }
            if (StringUtils.isValidString(str)) {
                hashSet.add(new e0(str, this.f7073g, Collections.emptyList(), false, this.f7079m, this.f7012a, new a(str)));
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f7014c.a(this.f7013b, "Skip caching of non-resource " + str);
            }
        }
        return hashSet;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws InterruptedException {
        HashSet hashSetE;
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        if (TextUtils.isEmpty(this.f7072f)) {
            a(this.f7072f);
            return Boolean.FALSE;
        }
        if (!((Boolean) this.f7012a.a(x4.E0)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7014c.a(this.f7013b, "Resource caching is disabled, skipping cache...");
            }
            a(this.f7072f);
            return Boolean.FALSE;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSetD = d();
        if (hashSetD != null) {
            hashSet.addAll(hashSetD);
        }
        if (((Boolean) this.f7012a.a(x4.f9854g5)).booleanValue() && (hashSetE = e()) != null) {
            hashSet.addAll(hashSetE);
        }
        this.f7080n = new ArrayList(hashSet);
        if (this.f7016e.get()) {
            return Boolean.FALSE;
        }
        List list = this.f7080n;
        if (list == null || list.isEmpty()) {
            a(this.f7072f);
            return Boolean.FALSE;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7014c.a(this.f7013b, "Executing " + this.f7080n.size() + " caching operations...");
        }
        if (this.f7012a.q0().e()) {
            a(this.f7080n);
        } else {
            this.f7078l.invokeAll(this.f7080n);
        }
        if (((Boolean) this.f7012a.a(x4.T0)).booleanValue()) {
            synchronized (this.f7077k) {
                a(this.f7076j.toString());
            }
        } else {
            a(this.f7076j.toString());
        }
        return Boolean.TRUE;
    }

    public void c() {
        List list = this.f7080n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((e0) it.next()).a(true);
            }
        }
        List<Future> list2 = this.f7081o;
        if (list2 != null) {
            for (Future future : list2) {
                if (!future.isDone()) {
                    future.cancel(true);
                }
            }
        }
    }

    private void a(String str) {
        c cVar;
        if (this.f7016e.get() || (cVar = this.f7075i) == null) {
            return;
        }
        cVar.a(str, false);
    }
}

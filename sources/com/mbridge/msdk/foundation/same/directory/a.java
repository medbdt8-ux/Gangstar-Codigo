package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f42499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f42501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f42502d;

    public void a(c cVar, String str) {
        a aVar = new a();
        aVar.a(cVar);
        aVar.a(str);
        a(aVar);
    }

    public String b() {
        return this.f42500b;
    }

    public a c() {
        return this.f42501c;
    }

    public c d() {
        return this.f42502d;
    }

    public void b(a aVar) {
        this.f42501c = aVar;
    }

    public void a(a aVar) {
        if (this.f42499a == null) {
            this.f42499a = new ArrayList();
        }
        aVar.b(this);
        this.f42499a.add(aVar);
    }

    public void a(List<a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public List<a> a() {
        return this.f42499a;
    }

    public void a(String str) {
        this.f42500b = str;
    }

    public void a(c cVar) {
        this.f42502d = cVar;
    }
}

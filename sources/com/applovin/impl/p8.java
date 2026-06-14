package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class p8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p8 f8648f = new p8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p8 f8649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f8652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final List f8653e;

    public p8(String str, Map map, p8 p8Var) {
        this.f8649a = p8Var;
        this.f8650b = str;
        this.f8651c = Collections.unmodifiableMap(map);
        this.f8653e = new ArrayList();
    }

    public Map a() {
        return this.f8651c;
    }

    public List b() {
        return Collections.unmodifiableList(this.f8653e);
    }

    public String c() {
        return this.f8650b;
    }

    public String d() {
        return this.f8652d;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.f8650b + "', text='" + this.f8652d + "', attributes=" + this.f8651c + '}';
    }

    public List a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.f8653e.size());
        for (p8 p8Var : this.f8653e) {
            if (str.equalsIgnoreCase(p8Var.c())) {
                arrayList.add(p8Var);
            }
        }
        return arrayList;
    }

    public p8 b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.f8653e.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        while (!arrayList.isEmpty()) {
            p8 p8Var = (p8) arrayList.get(0);
            arrayList.remove(0);
            if (str.equalsIgnoreCase(p8Var.c())) {
                return p8Var;
            }
            arrayList.addAll(p8Var.b());
        }
        return null;
    }

    public p8 c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (p8 p8Var : this.f8653e) {
            if (str.equalsIgnoreCase(p8Var.c())) {
                return p8Var;
            }
        }
        return null;
    }

    private p8() {
        this.f8649a = null;
        this.f8650b = "";
        this.f8651c = Collections.emptyMap();
        this.f8652d = "";
        this.f8653e = Collections.emptyList();
    }
}

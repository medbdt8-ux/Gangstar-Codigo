package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3726td {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f39535a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f39536b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<String> f39537c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<String> f39538d = new ArrayList<>();

    public ArrayList<String> a() {
        return this.f39537c;
    }

    public ArrayList<String> b() {
        return this.f39536b;
    }

    public ArrayList<String> c() {
        return this.f39538d;
    }

    public ArrayList<String> d() {
        return this.f39535a;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f39537c.add(str);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f39536b.add(str);
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f39538d.add(str);
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f39535a.add(str);
    }
}

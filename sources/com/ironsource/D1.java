package com.ironsource;

import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: loaded from: classes7.dex */
public class D1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f34543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f34544d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f34546f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashSet<String> f34542b = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f34541a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34545e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34547g = true;

    public void a(boolean z10) {
        this.f34541a = z10;
    }

    public HashSet<String> b() {
        return this.f34542b;
    }

    public void c(String str) {
        this.f34543c = str;
    }

    public String d() {
        return this.f34543c;
    }

    public boolean e() {
        return this.f34545e;
    }

    public boolean f() {
        return this.f34541a;
    }

    public boolean g() {
        return this.f34547g;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f34542b.add(str);
    }

    public void b(String str) {
        this.f34544d = str;
    }

    public String c() {
        return this.f34544d;
    }

    public void b(boolean z10) {
        this.f34547g = z10;
    }

    public void c(boolean z10) {
        this.f34545e = z10;
    }

    public int a() {
        return this.f34546f;
    }

    public void a(int i10) {
        this.f34546f = i10;
    }
}

package com.ironsource;

import com.ironsource.L8;

/* JADX INFO: loaded from: classes7.dex */
public class Je implements L8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35193b;

    public Je(String str, int i10) {
        this.f35192a = str;
        this.f35193b = i10;
    }

    @Override // com.ironsource.L8.b
    public int b() {
        return this.f35193b;
    }

    @Override // com.ironsource.L8.b
    public String c() {
        return this.f35192a;
    }
}

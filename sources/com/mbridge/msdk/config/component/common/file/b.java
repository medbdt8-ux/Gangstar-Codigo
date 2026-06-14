package com.mbridge.msdk.config.component.common.file;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40625f;

    public String a() {
        return this.f40622c + this.f40620a;
    }

    public void b(String str) {
        this.f40620a = str;
    }

    public void c(String str) {
        this.f40621b = str;
    }

    public String d() {
        return this.f40624e;
    }

    public void e(String str) {
        this.f40624e = str;
    }

    @NonNull
    public String toString() {
        return "FileDescription{fileName='" + this.f40620a + "', fileType='" + this.f40621b + "', dirPath='" + this.f40622c + "', unZipDirPath='" + this.f40623d + "', unZipFilePath='" + this.f40624e + "', fileExists=" + this.f40625f + '}';
    }

    public void a(String str) {
        this.f40622c = str;
    }

    public String b() {
        return this.f40621b;
    }

    public String c() {
        return this.f40623d;
    }

    public void d(String str) {
        this.f40623d = str;
    }

    public boolean e() {
        return this.f40625f;
    }

    public void a(boolean z10) {
        this.f40625f = z10;
    }
}

package com.bykv.vk.openvk.preload.geckox.a.a;

import android.annotation.SuppressLint;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"CI_StaticFieldLeak"})
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11333a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f11334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f11335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected File f11336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<String> f11337e;

    static {
        new f();
        f11334b = new e();
    }

    public abstract void a();

    public void a(a aVar, File file, List<String> list) {
        this.f11335c = aVar;
        this.f11336d = file;
        this.f11337e = list;
    }
}

package com.mbridge.msdk.config.component.load.downloader;

import com.mbridge.msdk.foundation.tools.q0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f40796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Object> f40799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40800e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40801f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f40802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f40803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f40804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f40805j;

    public b(T t10, String str, String str2, int i10) {
        this.f40796a = t10;
        this.f40802g = str2;
        this.f40797b = i10;
        try {
            URL url = new URL(str);
            this.f40798c = url.getProtocol() + "://" + url.getHost() + url.getPath();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("resourceUrl: ");
            sb2.append(this.f40798c);
            q0.a("DownloadMessage", sb2.toString());
        } catch (MalformedURLException e10) {
            q0.b("DownloadMessage", e10.getMessage(), e10);
        }
    }

    public void a(String str, Object obj) {
        if (this.f40799d == null) {
            this.f40799d = new HashMap(4);
        }
        this.f40799d.put(str, obj);
    }

    public float b() {
        return this.f40805j;
    }

    public int c() {
        return this.f40797b;
    }

    public String d() {
        return this.f40798c;
    }

    public String e() {
        return this.f40802g;
    }

    public String f() {
        return this.f40801f;
    }

    public boolean g() {
        return this.f40803h;
    }

    public void a(String str) {
        this.f40801f = str;
    }

    public void a(boolean z10) {
        this.f40803h = z10;
    }

    public long a() {
        return this.f40804i;
    }

    public void a(long j10) {
        this.f40804i = j10;
    }

    public void a(float f10) {
        this.f40805j = f10;
    }
}

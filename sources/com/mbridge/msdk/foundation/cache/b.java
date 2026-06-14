package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f42097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f42098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f42102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f42104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f42106j;

    public void a(long j10) {
        this.f42106j = j10;
    }

    public double b() {
        return this.f42098b;
    }

    public long c() {
        return this.f42106j;
    }

    public String d() {
        return this.f42099c;
    }

    public String e() {
        return this.f42100d;
    }

    public int f() {
        return this.f42101e;
    }

    public int g() {
        return this.f42103g;
    }

    public long h() {
        return this.f42104h;
    }

    public CopyOnWriteArrayList<CampaignEx> a() {
        return this.f42097a;
    }

    public void b(String str) {
        this.f42099c = str;
    }

    public void c(String str) {
        this.f42100d = str;
    }

    public void d(String str) {
        this.f42105i = str;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f42097a = copyOnWriteArrayList;
    }

    public void b(int i10) {
        this.f42103g = i10;
    }

    public void c(long j10) {
        this.f42104h = j10;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strA = k0.a(str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            double d10 = Double.parseDouble(strA);
            if (d10 <= 0.0d) {
                return;
            }
            this.f42098b = d10;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void b(long j10) {
        this.f42102f = j10;
    }

    public void a(int i10) {
        this.f42101e = i10;
    }
}

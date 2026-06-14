package com.mbridge.msdk.click.retry;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f40479k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f40480l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet<String> f40483c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f40484d = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f40485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f40488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40490j;

    public b(String str, String str2) {
        this.f40481a = str;
        a(str2);
    }

    public void a(boolean z10) {
        this.f40488h = z10;
    }

    public void b(boolean z10) {
        this.f40489i = z10;
    }

    public long c() {
        return this.f40484d;
    }

    public int d() {
        return this.f40490j;
    }

    public int e() {
        return this.f40482b;
    }

    public String f() {
        return this.f40486f;
    }

    public String g() {
        return this.f40481a;
    }

    public int h() {
        return this.f40487g;
    }

    public boolean i() {
        return this.f40488h;
    }

    public boolean j() {
        return this.f40489i;
    }

    public void a(int i10) {
        this.f40490j = i10;
    }

    public void b(int i10) {
        this.f40487g = i10;
    }

    public CampaignEx a() {
        return this.f40485e;
    }

    public void b(String str) {
        this.f40486f = str;
    }

    public void a(CampaignEx campaignEx) {
        this.f40485e = campaignEx;
    }

    public HashSet<String> b() {
        return this.f40483c;
    }

    public void a(String str) {
        this.f40482b++;
        this.f40483c.add(str);
    }
}

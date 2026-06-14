package com.mbridge.msdk.foundation.cache;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f42107i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f42108j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f42109k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f42110l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f42111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42113c = 21;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42114d = f42108j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<String> f42115e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f42116f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f42117g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> f42118h = new ArrayList();

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f42111a = copyOnWriteArrayList;
    }

    public String b() {
        List<String> list = this.f42118h;
        return list == null ? "" : list.toString();
    }

    public CopyOnWriteArrayList<CampaignEx> c() {
        return this.f42111a;
    }

    public String d() {
        List<String> list = this.f42117g;
        return list == null ? "" : list.toString();
    }

    public String e() {
        return this.f42112b;
    }

    public String f() {
        List<String> list = this.f42116f;
        return list == null ? "" : list.toString();
    }

    public int g() {
        return this.f42114d;
    }

    public String a() {
        ArrayList<String> arrayList = this.f42115e;
        return arrayList == null ? "" : arrayList.toString();
    }

    public void c(String str) {
        try {
            List<String> list = this.f42116f;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void b(String str) {
        try {
            List<String> list = this.f42117g;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void d(String str) {
        this.f42112b = str;
    }

    public void a(String str) {
        try {
            ArrayList<String> arrayList = this.f42115e;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(int i10) {
        this.f42114d = i10;
    }
}

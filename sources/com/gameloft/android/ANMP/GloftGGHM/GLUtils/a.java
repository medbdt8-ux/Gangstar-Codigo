package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19301d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f19302e = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19298a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19299b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19300c = 0;

    public ArrayList<String> getMnc() {
        return this.f19302e;
    }

    public String getName() {
        return this.f19301d;
    }

    public int getProxyPort() {
        return this.f19300c;
    }

    public String getProxyServer() {
        return this.f19299b;
    }

    public void setMnc(ArrayList<String> arrayList) {
        this.f19302e = arrayList;
    }

    public void setName(String str) {
        this.f19301d = str;
    }

    public boolean useProxy() {
        return this.f19298a;
    }
}

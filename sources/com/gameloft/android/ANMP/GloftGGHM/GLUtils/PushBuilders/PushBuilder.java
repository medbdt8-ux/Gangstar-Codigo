package com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PushBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f19218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f19219b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f19220c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PendingIntent f19221d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    PendingIntent f19222e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f19223f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f19224g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f19225h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f19226i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String[] f19227j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f19228k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f19229l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f19230m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f19231n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f19232o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    String f19233p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f19234q = 0;

    public PushBuilder(Context context) {
        this.f19218a = context;
    }

    public static PushBuilder getBuilder(Context context) {
        return Build.VERSION.SDK_INT >= 26 ? new d(context) : new a(context);
    }

    public abstract Notification build();

    public void setAutoCancel(boolean z10) {
        this.f19225h = z10;
    }

    public void setChannel(String str) {
        this.f19233p = str;
    }

    public void setContentIntent(PendingIntent pendingIntent) {
        this.f19221d = pendingIntent;
    }

    public void setDeleteIntent(PendingIntent pendingIntent) {
        this.f19222e = pendingIntent;
    }

    public void setIcon(int i10) {
        this.f19223f = i10;
    }

    public void setMessage(String str) {
        this.f19219b = str;
    }

    public void setNumber(int i10) {
        this.f19234q = i10;
    }

    public void setProgress(int i10, int i11, boolean z10) {
        this.f19228k = i10;
        this.f19229l = i11;
        this.f19230m = z10;
        this.f19231n = true;
    }

    public void setSilent(boolean z10) {
        this.f19232o = z10;
    }

    public void setStackCounter(int i10) {
        this.f19226i = i10;
    }

    public void setStackMessages(String[] strArr) {
        this.f19227j = strArr;
    }

    public void setTime(long j10) {
        this.f19224g = j10;
    }

    public void setTitle(String str) {
        this.f19220c = str;
    }
}

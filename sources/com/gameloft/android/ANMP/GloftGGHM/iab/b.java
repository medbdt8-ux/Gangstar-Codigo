package com.gameloft.android.ANMP.GloftGGHM.iab;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f19916b;

    public b(int i10, String str) {
        this.f19915a = i10;
        if (str == null || str.trim().length() == 0) {
            this.f19916b = GMPUtils.getInstance().getResponseDesc(i10);
            return;
        }
        this.f19916b = str + " (response: " + GMPUtils.getInstance().getResponseDesc(i10) + ")";
    }

    public String getMessage() {
        return this.f19916b;
    }

    public int getResponse() {
        return this.f19915a;
    }

    public boolean isFailure() {
        return !isSuccess();
    }

    public boolean isOwned() {
        return this.f19915a == 7;
    }

    public boolean isSuccess() {
        return this.f19915a == 0;
    }

    public String toString() {
        return "GMPResult: " + getMessage();
    }
}

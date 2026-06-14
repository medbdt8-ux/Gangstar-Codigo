package com.fyber.inneractive.sdk.click;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f15185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f15189f = new ArrayList();

    public b(String str, q qVar, String str2, Exception exc) {
        this.f15187d = str;
        this.f15184a = qVar;
        this.f15186c = str2;
        this.f15185b = exc;
    }

    public final String toString() {
        q qVar = this.f15184a;
        if (qVar == q.FAILED) {
            Throwable th = this.f15185b;
            return "Open result: Failed! error: " + (th != null ? th.getMessage() : "none");
        }
        return "Open result: Success! target: " + qVar + " method: " + this.f15186c;
    }
}

package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45742b;

    public g(String str, String str2) {
        this.f45741a = str;
        this.f45742b = str2;
    }

    public final String a() {
        return this.f45741a;
    }

    public final String b() {
        return this.f45742b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f45741a, gVar.f45741a) && TextUtils.equals(this.f45742b, gVar.f45742b);
    }

    public int hashCode() {
        return (this.f45741a.hashCode() * 31) + this.f45742b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f45741a + ",value=" + this.f45742b + C3411b4.j.f36702e;
    }
}

package com.fyber.inneractive.sdk.model.vast;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f16134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f16135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f16137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16140g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.vast.b f16142i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f16141h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f16143j = new ArrayList();

    public final boolean a() {
        return (TextUtils.isEmpty(this.f16139f) && TextUtils.isEmpty(this.f16138e) && this.f16137d == null) ? false : true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Companion:  w:");
        sb2.append(this.f16134a);
        sb2.append(" h:");
        sb2.append(this.f16135b);
        sb2.append(" ctr:");
        sb2.append(this.f16140g);
        sb2.append(" clt:");
        sb2.append(this.f16141h);
        if (!TextUtils.isEmpty(this.f16139f)) {
            sb2.append(" html:");
            sb2.append(this.f16139f);
        }
        if (this.f16137d != null) {
            sb2.append(" static:");
            sb2.append(this.f16137d.f16146b);
            sb2.append("creative:");
            sb2.append(this.f16137d.f16145a);
        }
        if (!TextUtils.isEmpty(this.f16138e)) {
            sb2.append(" iframe:");
            sb2.append(this.f16138e);
        }
        sb2.append(" events:");
        sb2.append(this.f16143j);
        if (this.f16142i != null) {
            sb2.append(" reason:");
            sb2.append(this.f16142i.f15929a);
            sb2.append(" exception:");
            sb2.append(this.f16142i.getMessage());
        }
        return sb2.toString();
    }
}

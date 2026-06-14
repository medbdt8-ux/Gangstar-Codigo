package com.bytedance.sdk.component.adexpress.dynamic.mml;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class tvp {
    public float qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    public float f12027ud;

    public tvp(float f10, float f11) {
        this.qdl = f10;
        this.f12027ud = f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            tvp tvpVar = (tvp) obj;
            if (Float.compare(tvpVar.qdl, this.qdl) == 0 && Float.compare(tvpVar.f12027ud, this.f12027ud) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.qdl), Float.valueOf(this.f12027ud)});
    }
}

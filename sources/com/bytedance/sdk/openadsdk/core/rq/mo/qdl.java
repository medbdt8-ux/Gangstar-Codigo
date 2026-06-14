package com.bytedance.sdk.openadsdk.core.rq.mo;

import com.bytedance.adsdk.ugeno.core.jl;
import com.bytedance.sdk.component.adexpress.ud.exu;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends exu {
    private float lnr;
    private float mml;
    private boolean mzz;
    private JSONObject qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private jl f13039ud;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rq.mo.qdl$qdl, reason: collision with other inner class name */
    public static class C0236qdl extends exu.qdl {
        private float lnr;
        private float mml;
        private boolean mzz;
        private JSONObject qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private jl f13040ud;

        public C0236qdl mo(boolean z10) {
            this.mzz = z10;
            return this;
        }

        public C0236qdl ud(float f10) {
            this.mml = f10;
            return this;
        }

        public C0236qdl qdl(JSONObject jSONObject) {
            this.qdl = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.ud.exu.qdl
        /* JADX INFO: renamed from: ud, reason: merged with bridge method [inline-methods] */
        public qdl qdl() {
            return new qdl(this);
        }

        public C0236qdl qdl(jl jlVar) {
            this.f13040ud = jlVar;
            return this;
        }

        public C0236qdl qdl(float f10) {
            this.lnr = f10;
            return this;
        }
    }

    public qdl(C0236qdl c0236qdl) {
        super(c0236qdl);
        this.qdl = c0236qdl.qdl;
        this.f13039ud = c0236qdl.f13040ud;
        this.lnr = c0236qdl.lnr;
        this.mml = c0236qdl.mml;
        this.mzz = c0236qdl.mzz;
    }

    public jl ekw() {
        return this.f13039ud;
    }

    public boolean hkc() {
        return this.mzz;
    }

    public JSONObject kdv() {
        return this.qdl;
    }

    public float rc() {
        return this.mml;
    }

    public float vu() {
        return this.lnr;
    }
}

package com.tiktok.appevents.contents;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTContentParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f53715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f53721g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f53722h = false;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f53726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f53727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f53728f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f53723a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53724b = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f53729g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f53730h = false;

        public TTContentParams build() {
            TTContentParams tTContentParams = new TTContentParams();
            tTContentParams.f53715a = this.f53723a;
            tTContentParams.f53721g = this.f53729g;
            tTContentParams.f53716b = this.f53724b;
            tTContentParams.f53722h = this.f53730h;
            tTContentParams.f53717c = this.f53725c;
            tTContentParams.f53718d = this.f53726d;
            tTContentParams.f53719e = this.f53727e;
            tTContentParams.f53720f = this.f53728f;
            return tTContentParams;
        }

        public a setBrand(String str) {
            this.f53728f = str;
            return this;
        }

        public a setContentCategory(String str) {
            this.f53726d = str;
            return this;
        }

        public a setContentId(String str) {
            this.f53725c = str;
            return this;
        }

        public a setContentName(String str) {
            this.f53727e = str;
            return this;
        }

        public a setPrice(float f10) {
            this.f53723a = f10;
            this.f53729g = true;
            return this;
        }

        public a setQuantity(int i10) {
            this.f53724b = i10;
            this.f53730h = true;
            return this;
        }
    }

    public static a newBuilder() {
        return new a();
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject;
        Throwable th;
        try {
            jSONObject = new JSONObject();
            try {
                if (this.f53722h) {
                    jSONObject.put("quantity", this.f53716b);
                }
                if (!TextUtils.isEmpty(this.f53717c)) {
                    jSONObject.put("content_id", this.f53717c);
                }
                if (!TextUtils.isEmpty(this.f53718d)) {
                    jSONObject.put("content_category", this.f53718d);
                }
                if (!TextUtils.isEmpty(this.f53719e)) {
                    jSONObject.put("content_name", this.f53719e);
                }
                if (!TextUtils.isEmpty(this.f53720f)) {
                    jSONObject.put("brand", this.f53720f);
                }
                if (this.f53721g) {
                    float f10 = this.f53715a;
                    if (f10 != Float.NaN) {
                        jSONObject.put("price", String.valueOf(f10));
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            jSONObject = null;
            th = th3;
        }
        return jSONObject;
    }
}

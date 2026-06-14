package com.tiktok.appevents.base;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTBaseEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f53702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f53704c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public JSONObject f53705a = new JSONObject();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f53706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f53707c;

        public a(String str) {
            this.f53706b = str;
        }

        private void a(String str, Object obj) {
            try {
                this.f53705a.put(str, obj);
            } catch (JSONException e10) {
                throw new RuntimeException(e10);
            }
        }

        public a addProperty(String str, Object obj) {
            a(str, obj);
            return this;
        }

        public TTBaseEvent build() {
            return new TTBaseEvent(this.f53706b, this.f53705a, this.f53707c);
        }

        public a addProperty(String str, String str2) {
            a(str, str2);
            return this;
        }

        public a addProperty(String str, boolean z10) {
            a(str, Boolean.valueOf(z10));
            return this;
        }

        public a(String str, String str2) {
            this.f53706b = str;
            this.f53707c = str2;
        }

        public a addProperty(String str, double d10) {
            a(str, Double.valueOf(d10));
            return this;
        }

        public a addProperty(String str, int i10) {
            a(str, Integer.valueOf(i10));
            return this;
        }

        public a addProperty(String str, long j10) {
            a(str, Long.valueOf(j10));
            return this;
        }
    }

    public TTBaseEvent(String str, JSONObject jSONObject, String str2) {
        this.f53703b = str;
        this.f53702a = jSONObject;
        this.f53704c = str2;
    }

    public static a newBuilder(String str) {
        return new a(str);
    }

    public static a newBuilder(String str, String str2) {
        return new a(str, str2);
    }
}

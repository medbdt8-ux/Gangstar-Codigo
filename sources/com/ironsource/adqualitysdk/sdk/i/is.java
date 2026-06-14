package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class is {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private long f2572;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private d f2573;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f2574;

    public static class d {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f2575;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private int f2576;

        public d(int i10, String str) {
            this.f2576 = i10;
            this.f2575 = str;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final String m7105() {
            return this.f2575;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final int m7106() {
            return this.f2576;
        }
    }

    public is(String str, int i10, String str2, long j10) {
        this.f2574 = str;
        this.f2572 = j10;
        this.f2573 = new d(i10, str2);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final JSONObject m7101() throws JSONException {
        return !TextUtils.isEmpty(this.f2574) ? new JSONObject(this.f2574) : new JSONObject();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final d m7102() {
        return this.f2573;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m7103() {
        return this.f2574;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final long m7104() {
        return this.f2572;
    }
}

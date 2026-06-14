package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.k;
import com.ironsource.adqualitysdk.sdk.i.ka;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class ISAdQualitySegment {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final long f65;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private double f66;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private final Map<String, String> f67;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final String f68;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final String f69;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final AtomicBoolean f70;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final int f71;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final int f72;

    public static class Builder {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private String f79;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f81;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private double f80 = 999999.99d;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private int f78 = -1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private int f77 = -1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private AtomicBoolean f74 = null;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private long f73 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private double f76 = -1.0d;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private Map<String, String> f75 = new HashMap();

        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f81, this.f78, this.f79, this.f77, this.f74, this.f76, this.f73, new HashMap(this.f75), (byte) 0);
        }

        public Builder setAge(int i10) {
            if (i10 == 0) {
                return this;
            }
            if (i10 <= 0 || i10 > 199) {
                StringBuilder sb2 = new StringBuilder("setAge( ");
                sb2.append(i10);
                sb2.append(" ) age must be between 1-199");
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            } else {
                this.f78 = i10;
            }
            return this;
        }

        public Builder setCustomData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            try {
                if (this.f75.size() >= 5) {
                    StringBuilder sb2 = new StringBuilder("setCustomData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) limited to 5 custom values. Ignoring custom value.");
                    k.m7397("ISAdQualitySegment Builder", sb2.toString());
                } else if (ka.m7416(str) && ka.m7416(str2) && ka.m7417(str, 32) && ka.m7417(str2, 32)) {
                    this.f75.put("sgct_".concat(String.valueOf(str)), str2);
                } else {
                    StringBuilder sb3 = new StringBuilder("setCustomData( ");
                    sb3.append(str);
                    sb3.append(" , ");
                    sb3.append(str2);
                    sb3.append(" ) key and value must be alphanumeric and 1-32 in length");
                    k.m7397("ISAdQualitySegment Builder", sb3.toString());
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return this;
        }

        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Locale locale = Locale.ENGLISH;
            if (str.toLowerCase(locale).equals(IronSourceConstants.a.f38345b) || str.toLowerCase(locale).equals(IronSourceConstants.a.f38346c)) {
                this.f79 = str.toLowerCase(locale);
            } else {
                StringBuilder sb2 = new StringBuilder("setGender( ");
                sb2.append(str);
                sb2.append(" ) is invalid");
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            }
            return this;
        }

        public Builder setInAppPurchasesTotal(double d10) {
            if (d10 < 0.0d || d10 >= this.f80) {
                StringBuilder sb2 = new StringBuilder("setIAPTotal( ");
                sb2.append(d10);
                sb2.append(" ) iapt must be between 0-");
                sb2.append(this.f80);
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            } else {
                this.f76 = Math.floor(d10 * 100.0d) / 100.0d;
            }
            return this;
        }

        public Builder setIsPaying(boolean z10) {
            if (this.f74 == null) {
                this.f74 = new AtomicBoolean();
            }
            this.f74.set(z10);
            return this;
        }

        public Builder setLevel(int i10) {
            if (i10 == 0) {
                return this;
            }
            if (i10 <= 0 || i10 >= 999999) {
                StringBuilder sb2 = new StringBuilder("setLevel( ");
                sb2.append(i10);
                sb2.append(" ) level must be between 1-999999");
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            } else {
                this.f77 = i10;
            }
            return this;
        }

        public Builder setSegmentName(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (ka.m7416(str) && ka.m7417(str, 32)) {
                this.f81 = str;
            } else {
                StringBuilder sb2 = new StringBuilder("setSegmentName( ");
                sb2.append(str);
                sb2.append(" ) segment name must be alphanumeric and 1-32 in length");
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            }
            return this;
        }

        public Builder setUserCreationDate(long j10) {
            if (j10 == 0) {
                return this;
            }
            if (j10 > 0) {
                this.f73 = j10;
            } else {
                StringBuilder sb2 = new StringBuilder("setUserCreationDate( ");
                sb2.append(j10);
                sb2.append(" ) is an invalid timestamp");
                k.m7397("ISAdQualitySegment Builder", sb2.toString());
            }
            return this;
        }
    }

    /* synthetic */ ISAdQualitySegment(String str, int i10, String str2, int i11, AtomicBoolean atomicBoolean, double d10, long j10, Map map, byte b10) {
        this(str, i10, str2, i11, atomicBoolean, d10, j10, map);
    }

    public int getAge() {
        return this.f71;
    }

    public Map<String, String> getCustomData() {
        return this.f67;
    }

    public String getGender() {
        return this.f69;
    }

    public double getInAppPurchasesTotal() {
        return this.f66;
    }

    public AtomicBoolean getIsPaying() {
        return this.f70;
    }

    public int getLevel() {
        return this.f72;
    }

    public String getName() {
        return this.f68;
    }

    public long getUserCreationDate() {
        return this.f65;
    }

    private ISAdQualitySegment(String str, int i10, String str2, int i11, AtomicBoolean atomicBoolean, double d10, long j10, Map<String, String> map) {
        this.f68 = str;
        this.f71 = i10;
        this.f69 = str2;
        this.f72 = i11;
        this.f70 = atomicBoolean;
        this.f66 = d10;
        this.f65 = j10;
        this.f67 = map;
    }
}

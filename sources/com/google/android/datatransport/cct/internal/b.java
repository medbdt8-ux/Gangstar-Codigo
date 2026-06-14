package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.AndroidClientInfo;

/* JADX INFO: loaded from: classes5.dex */
final class b extends AndroidClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f20643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f20647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f20648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f20651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f20652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f20653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f20654l;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    static final class C0293b extends AndroidClientInfo.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f20655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f20657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f20658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f20660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f20661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f20662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f20663i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f20664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f20665k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f20666l;

        C0293b() {
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo build() {
            return new b(this.f20655a, this.f20656b, this.f20657c, this.f20658d, this.f20659e, this.f20660f, this.f20661g, this.f20662h, this.f20663i, this.f20664j, this.f20665k, this.f20666l);
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setApplicationBuild(@Nullable String str) {
            this.f20666l = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setCountry(@Nullable String str) {
            this.f20664j = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setDevice(@Nullable String str) {
            this.f20658d = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setFingerprint(@Nullable String str) {
            this.f20662h = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setHardware(@Nullable String str) {
            this.f20657c = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setLocale(@Nullable String str) {
            this.f20663i = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setManufacturer(@Nullable String str) {
            this.f20661g = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setMccMnc(@Nullable String str) {
            this.f20665k = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setModel(@Nullable String str) {
            this.f20656b = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setOsBuild(@Nullable String str) {
            this.f20660f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setProduct(@Nullable String str) {
            this.f20659e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.a
        public AndroidClientInfo.a setSdkVersion(@Nullable Integer num) {
            this.f20655a = num;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AndroidClientInfo)) {
            return false;
        }
        AndroidClientInfo androidClientInfo = (AndroidClientInfo) obj;
        Integer num = this.f20643a;
        if (num != null ? num.equals(androidClientInfo.getSdkVersion()) : androidClientInfo.getSdkVersion() == null) {
            String str = this.f20644b;
            if (str != null ? str.equals(androidClientInfo.getModel()) : androidClientInfo.getModel() == null) {
                String str2 = this.f20645c;
                if (str2 != null ? str2.equals(androidClientInfo.getHardware()) : androidClientInfo.getHardware() == null) {
                    String str3 = this.f20646d;
                    if (str3 != null ? str3.equals(androidClientInfo.getDevice()) : androidClientInfo.getDevice() == null) {
                        String str4 = this.f20647e;
                        if (str4 != null ? str4.equals(androidClientInfo.getProduct()) : androidClientInfo.getProduct() == null) {
                            String str5 = this.f20648f;
                            if (str5 != null ? str5.equals(androidClientInfo.getOsBuild()) : androidClientInfo.getOsBuild() == null) {
                                String str6 = this.f20649g;
                                if (str6 != null ? str6.equals(androidClientInfo.getManufacturer()) : androidClientInfo.getManufacturer() == null) {
                                    String str7 = this.f20650h;
                                    if (str7 != null ? str7.equals(androidClientInfo.getFingerprint()) : androidClientInfo.getFingerprint() == null) {
                                        String str8 = this.f20651i;
                                        if (str8 != null ? str8.equals(androidClientInfo.getLocale()) : androidClientInfo.getLocale() == null) {
                                            String str9 = this.f20652j;
                                            if (str9 != null ? str9.equals(androidClientInfo.getCountry()) : androidClientInfo.getCountry() == null) {
                                                String str10 = this.f20653k;
                                                if (str10 != null ? str10.equals(androidClientInfo.getMccMnc()) : androidClientInfo.getMccMnc() == null) {
                                                    String str11 = this.f20654l;
                                                    if (str11 == null) {
                                                        if (androidClientInfo.getApplicationBuild() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(androidClientInfo.getApplicationBuild())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getApplicationBuild() {
        return this.f20654l;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getCountry() {
        return this.f20652j;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getDevice() {
        return this.f20646d;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getFingerprint() {
        return this.f20650h;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getHardware() {
        return this.f20645c;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getLocale() {
        return this.f20651i;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getManufacturer() {
        return this.f20649g;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getMccMnc() {
        return this.f20653k;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getModel() {
        return this.f20644b;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getOsBuild() {
        return this.f20648f;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public String getProduct() {
        return this.f20647e;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    @Nullable
    public Integer getSdkVersion() {
        return this.f20643a;
    }

    public int hashCode() {
        Integer num = this.f20643a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f20644b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f20645c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f20646d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f20647e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f20648f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f20649g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f20650h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f20651i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f20652j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f20653k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f20654l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.f20643a + ", model=" + this.f20644b + ", hardware=" + this.f20645c + ", device=" + this.f20646d + ", product=" + this.f20647e + ", osBuild=" + this.f20648f + ", manufacturer=" + this.f20649g + ", fingerprint=" + this.f20650h + ", locale=" + this.f20651i + ", country=" + this.f20652j + ", mccMnc=" + this.f20653k + ", applicationBuild=" + this.f20654l + "}";
    }

    private b(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f20643a = num;
        this.f20644b = str;
        this.f20645c = str2;
        this.f20646d = str3;
        this.f20647e = str4;
        this.f20648f = str5;
        this.f20649g = str6;
        this.f20650h = str7;
        this.f20651i = str8;
        this.f20652j = str9;
        this.f20653k = str10;
        this.f20654l = str11;
    }
}

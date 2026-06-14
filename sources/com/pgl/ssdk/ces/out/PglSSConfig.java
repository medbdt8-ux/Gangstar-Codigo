package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_ALLOWED_FIELDS = "fields_allowed";
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final String CUSTOMINFO_KEY_IPV6 = "key_ipv6";
    public static final String CUSTOMINFO_KEY_SEC_CONFIG_STR = "sec_config";
    public static final String CUSTOMINFO_KEY_TARGET_IDC = "target-idc";
    public static final String CUSTOMINFO_KEY_TRANSFER_HOST = "key_transfer_host";
    public static final int OVREGION_TYPE_SG = 2;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f52889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f52890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Object> f52892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PglSSCallBack f52893f;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f52894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f52895b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f52896c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f52897d;

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.f52894a)) {
                return null;
            }
            return new PglSSConfig(this.f52894a, this.f52895b, this.f52896c, this.f52897d);
        }

        public Builder setAdsdkVersion(String str) {
            this.f52897d = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f52894a = str;
            return this;
        }

        public Builder setCollectMode(int i10) {
            this.f52896c = i10;
            return this;
        }

        public Builder setOVRegionType(int i10) {
            this.f52895b = i10;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAdSdkVersion() {
        return this.f52891d;
    }

    public String getAppId() {
        return this.f52888a;
    }

    public PglSSCallBack getCallBack() {
        return this.f52893f;
    }

    public int getCollectMode() {
        return this.f52890c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f52892e;
    }

    public int getOVRegionType() {
        return this.f52889b;
    }

    public void setCallBack(PglSSCallBack pglSSCallBack) {
        this.f52893f = pglSSCallBack;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.f52892e = map;
    }

    private PglSSConfig(String str, int i10, int i11, String str2) {
        this.f52888a = str;
        this.f52889b = i10;
        this.f52890c = i11;
        this.f52891d = str2;
    }
}

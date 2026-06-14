package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.am;
import com.ironsource.adqualitysdk.sdk.i.k;
import com.ironsource.adqualitysdk.sdk.i.ka;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ISAdQualityConfig {

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private final Map<String, String> f27;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private final String f28;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final boolean f29;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final ISAdQualityLogLevel f30;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private final ISAdQualityDeviceIdType f31;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private final boolean f32;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f33;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final boolean f34;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final String f35;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final boolean f36;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final boolean f37;

    /* synthetic */ ISAdQualityConfig(String str, boolean z10, boolean z11, boolean z12, ISAdQualityLogLevel iSAdQualityLogLevel, Set set, String str2, boolean z13, boolean z14, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map map, byte b10) {
        this(str, z10, z11, z12, iSAdQualityLogLevel, set, str2, z13, z14, iSAdQualityDeviceIdType, map);
    }

    public static ISAdQualityConfig merge(ISAdQualityConfig iSAdQualityConfig, ISAdQualityConfig iSAdQualityConfig2) {
        Builder builder = new Builder();
        if (iSAdQualityConfig.f37) {
            builder.setUserId(iSAdQualityConfig.f35);
        } else if (iSAdQualityConfig2.f37) {
            builder.setUserId(iSAdQualityConfig2.f35);
        }
        if (iSAdQualityConfig.f34) {
            builder.setTestMode(iSAdQualityConfig.f36);
        } else if (iSAdQualityConfig2.f34) {
            builder.setTestMode(iSAdQualityConfig2.f36);
        }
        if (iSAdQualityConfig.f32) {
            builder.setCoppa(iSAdQualityConfig.f29);
        } else if (iSAdQualityConfig2.f32) {
            builder.setCoppa(iSAdQualityConfig2.f29);
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = iSAdQualityConfig.f30;
        if (iSAdQualityLogLevel == null) {
            iSAdQualityLogLevel = iSAdQualityConfig2.f30;
        }
        builder.setLogLevel(iSAdQualityLogLevel);
        Iterator<ISAdQualityInitListener> it = iSAdQualityConfig.f33.iterator();
        while (it.hasNext()) {
            builder.addAdQualityInitListener(it.next());
        }
        Iterator<ISAdQualityInitListener> it2 = iSAdQualityConfig2.f33.iterator();
        while (it2.hasNext()) {
            builder.addAdQualityInitListener(it2.next());
        }
        String str = iSAdQualityConfig.f28;
        if (str != null) {
            builder.setInitializationSource(str);
        } else {
            String str2 = iSAdQualityConfig2.f28;
            if (str2 != null) {
                builder.setInitializationSource(str2);
            }
        }
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = iSAdQualityConfig.f31;
        if (iSAdQualityDeviceIdType == null) {
            iSAdQualityDeviceIdType = iSAdQualityConfig2.f31;
        }
        builder.setDeviceIdType(iSAdQualityDeviceIdType);
        HashMap map = new HashMap(iSAdQualityConfig2.f27);
        map.putAll(iSAdQualityConfig.f27);
        for (Map.Entry entry : map.entrySet()) {
            builder.setMetaData((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.build();
    }

    public Set<ISAdQualityInitListener> getAdQualityInitListeners() {
        return this.f33;
    }

    public boolean getCoppa() {
        return this.f29;
    }

    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f31;
    }

    public String getInitializationSource() {
        return this.f28;
    }

    public ISAdQualityLogLevel getLogLevel() {
        return this.f30;
    }

    public Map<String, String> getMetaData() {
        return this.f27;
    }

    public String getUserId() {
        return this.f35;
    }

    public boolean isTestMode() {
        return this.f36;
    }

    public boolean isUserIdSet() {
        return this.f37;
    }

    private ISAdQualityConfig(String str, boolean z10, boolean z11, boolean z12, ISAdQualityLogLevel iSAdQualityLogLevel, Set<ISAdQualityInitListener> set, String str2, boolean z13, boolean z14, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map<String, String> map) {
        this.f35 = str;
        this.f37 = z10;
        this.f36 = z11;
        this.f34 = z12;
        this.f30 = iSAdQualityLogLevel;
        this.f33 = set;
        this.f28 = str2;
        this.f29 = z13;
        this.f32 = z14;
        this.f31 = iSAdQualityDeviceIdType;
        this.f27 = map;
    }

    public static class Builder {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f48 = null;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean f47 = false;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private boolean f45 = false;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f46 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private ISAdQualityLogLevel f44 = ISAdQualityLogLevel.INFO;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private final Set<ISAdQualityInitListener> f42 = new HashSet();

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private String f39 = null;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private boolean f40 = false;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private boolean f41 = false;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private ISAdQualityDeviceIdType f43 = ISAdQualityDeviceIdType.NONE;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private final Map<String, String> f38 = new HashMap();

        public Builder addAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f42.add(iSAdQualityInitListener);
            return this;
        }

        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f48, this.f47, this.f45, this.f46, this.f44, this.f42, this.f39, this.f40, this.f41, this.f43, this.f38, (byte) 0);
        }

        public Builder removeAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f42.remove(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            return addAdQualityInitListener(iSAdQualityInitListener);
        }

        public Builder setCoppa(boolean z10) {
            this.f40 = z10;
            this.f41 = true;
            return this;
        }

        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f43 = iSAdQualityDeviceIdType;
            return this;
        }

        public Builder setInitializationSource(String str) {
            if (ka.m7417(str, 20)) {
                this.f39 = str;
            } else {
                StringBuilder sb2 = new StringBuilder("setInitializationSource( ");
                sb2.append(str);
                sb2.append(" ) init source must have length of 1-20");
                k.m7397("ISAdQualityConfig", sb2.toString());
            }
            return this;
        }

        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f44 = iSAdQualityLogLevel;
            return this;
        }

        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                for (int i10 = 0; i10 < jSONObject.names().length(); i10++) {
                    try {
                        String string = jSONObject.names().getString(i10);
                        Object objOpt = jSONObject.opt(string);
                        if (objOpt instanceof String) {
                            setMetaData(string, (String) objOpt);
                        } else {
                            StringBuilder sb2 = new StringBuilder("setMetaData( ");
                            sb2.append(string);
                            sb2.append(" , ");
                            sb2.append(objOpt);
                            sb2.append(" ) value must be a string");
                            k.m7397("ISAdQualityConfig", sb2.toString());
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        public Builder setTestMode(boolean z10) {
            this.f45 = z10;
            this.f46 = true;
            return this;
        }

        public Builder setUserId(String str) {
            this.f48 = str;
            this.f47 = true;
            return this;
        }

        public Builder setMetaData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            if (!am.m5034(str)) {
                if (am.m5036(this.f38, str)) {
                    StringBuilder sb2 = new StringBuilder("setMetaData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) limited to 5 meta data values. Ignoring meta data value.");
                    k.m7397("ISAdQualityConfig", sb2.toString());
                    return this;
                }
                if (!am.m5032(str, str2)) {
                    StringBuilder sb3 = new StringBuilder("setMetaData( ");
                    sb3.append(str);
                    sb3.append(" , ");
                    sb3.append(str2);
                    sb3.append(" ) the length of both the key and the value should be between 1 and 64");
                    sb3.append(" characters.");
                    k.m7397("ISAdQualityConfig", sb3.toString());
                    return this;
                }
            }
            this.f38.put(str, str2);
            return this;
        }
    }
}

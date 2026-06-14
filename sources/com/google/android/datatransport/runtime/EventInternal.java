package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.b;
import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class EventInternal {

    public static abstract class a {
        protected abstract Map a();

        public final a addMetadata(String str, String str2) {
            a().put(str, str2);
            return this;
        }

        protected abstract a b(Map map);

        public abstract EventInternal build();

        public abstract a setCode(Integer num);

        public abstract a setEncodedPayload(g gVar);

        public abstract a setEventMillis(long j10);

        public abstract a setExperimentIdsClear(byte[] bArr);

        public abstract a setExperimentIdsEncrypted(byte[] bArr);

        public abstract a setProductId(Integer num);

        public abstract a setPseudonymousId(String str);

        public abstract a setTransportName(String str);

        public abstract a setUptimeMillis(long j10);

        public final a addMetadata(String str, long j10) {
            a().put(str, String.valueOf(j10));
            return this;
        }

        public final a addMetadata(String str, int i10) {
            a().put(str, String.valueOf(i10));
            return this;
        }
    }

    public static a builder() {
        return new b.C0295b().b(new HashMap());
    }

    protected abstract Map a();

    public final String get(String str) {
        String str2 = (String) a().get(str);
        return str2 == null ? "" : str2;
    }

    @Nullable
    public abstract Integer getCode();

    public abstract g getEncodedPayload();

    public abstract long getEventMillis();

    @Nullable
    public abstract byte[] getExperimentIdsClear();

    @Nullable
    public abstract byte[] getExperimentIdsEncrypted();

    public final int getInteger(String str) {
        String str2 = (String) a().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final long getLong(String str) {
        String str2 = (String) a().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    public final Map<String, String> getMetadata() {
        return Collections.unmodifiableMap(a());
    }

    public final String getOrDefault(String str, String str2) {
        String str3 = (String) a().get(str);
        return str3 == null ? str2 : str3;
    }

    @Deprecated
    public byte[] getPayload() {
        return getEncodedPayload().getBytes();
    }

    @Nullable
    public abstract Integer getProductId();

    @Nullable
    public abstract String getPseudonymousId();

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public a toBuilder() {
        return new b.C0295b().setTransportName(getTransportName()).setCode(getCode()).setProductId(getProductId()).setPseudonymousId(getPseudonymousId()).setExperimentIdsClear(getExperimentIdsClear()).setExperimentIdsEncrypted(getExperimentIdsEncrypted()).setEncodedPayload(getEncodedPayload()).setEventMillis(getEventMillis()).setUptimeMillis(getUptimeMillis()).b(new HashMap(a()));
    }
}

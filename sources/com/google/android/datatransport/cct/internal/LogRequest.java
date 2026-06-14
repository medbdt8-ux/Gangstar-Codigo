package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.j;
import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class LogRequest {

    public static abstract class a {
        abstract a a(Integer num);

        abstract a b(String str);

        @NonNull
        public abstract LogRequest build();

        @NonNull
        public abstract a setClientInfo(@Nullable ClientInfo clientInfo);

        @NonNull
        public abstract a setLogEvents(@Nullable List<LogEvent> list);

        @NonNull
        public abstract a setQosTier(@Nullable QosTier qosTier);

        @NonNull
        public abstract a setRequestTimeMs(long j10);

        @NonNull
        public abstract a setRequestUptimeMs(long j10);

        @NonNull
        public a setSource(int i10) {
            return a(Integer.valueOf(i10));
        }

        @NonNull
        public a setSource(@NonNull String str) {
            return b(str);
        }
    }

    @NonNull
    public static a builder() {
        return new j.b();
    }

    @Nullable
    public abstract ClientInfo getClientInfo();

    @Nullable
    @Encodable.Field(name = "logEvent")
    public abstract List<LogEvent> getLogEvents();

    @Nullable
    public abstract Integer getLogSource();

    @Nullable
    public abstract String getLogSourceName();

    @Nullable
    public abstract QosTier getQosTier();

    public abstract long getRequestTimeMs();

    public abstract long getRequestUptimeMs();
}

package com.google.firebase.analytics.connector;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.annotations.DeferredApi;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface AnalyticsConnector {

    @KeepForSdk
    public interface AnalyticsConnectorHandle {
        @KeepForSdk
        void registerEventNames(@NonNull Set<String> set);

        @KeepForSdk
        void unregister();

        @KeepForSdk
        void unregisterEventNames();
    }

    @KeepForSdk
    public interface AnalyticsConnectorListener {
        @KeepForSdk
        void onMessageTriggered(int i10, @Nullable Bundle bundle);
    }

    @KeepForSdk
    public static class ConditionalUserProperty {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f28486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f28487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f28488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f28489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f28490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f28491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f28492h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Bundle f28493i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f28494j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f28495k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Bundle f28496l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f28497m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f28498n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f28499o;
    }

    @KeepForSdk
    void clearConditionalUserProperty(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle);

    @NonNull
    @KeepForSdk
    @WorkerThread
    List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @Nullable @Size(max = 23, min = 1) String str2);

    @KeepForSdk
    @WorkerThread
    int getMaxUserProperties(@NonNull @Size(min = 1) String str);

    @NonNull
    @KeepForSdk
    @WorkerThread
    Map<String, Object> getUserProperties(boolean z10);

    @KeepForSdk
    void logEvent(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle);

    @Nullable
    @KeepForSdk
    @DeferredApi
    AnalyticsConnectorHandle registerAnalyticsConnectorListener(@NonNull String str, @NonNull AnalyticsConnectorListener analyticsConnectorListener);

    @KeepForSdk
    void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty);

    @KeepForSdk
    void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull Object obj);
}

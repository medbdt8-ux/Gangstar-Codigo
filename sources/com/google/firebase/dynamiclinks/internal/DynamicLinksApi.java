package com.google.firebase.dynamiclinks.internal;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;

/* JADX INFO: loaded from: classes5.dex */
public class DynamicLinksApi extends GoogleApi<Api.ApiOptions.NoOptions> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Api.ClientKey f29609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Api.AbstractClientBuilder f29610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Api f29611c;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        f29609a = clientKey;
        Api.AbstractClientBuilder<DynamicLinksClient, Api.ApiOptions.NoOptions> abstractClientBuilder = new Api.AbstractClientBuilder<DynamicLinksClient, Api.ApiOptions.NoOptions>() { // from class: com.google.firebase.dynamiclinks.internal.DynamicLinksApi.1
            @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
            public DynamicLinksClient buildClient(Context context, Looper looper, ClientSettings clientSettings, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
                return new DynamicLinksClient(context, looper, clientSettings, connectionCallbacks, onConnectionFailedListener);
            }
        };
        f29610b = abstractClientBuilder;
        f29611c = new Api("DynamicLinks.API", abstractClientBuilder, clientKey);
    }

    @VisibleForTesting
    public DynamicLinksApi(@NonNull Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) f29611c, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}

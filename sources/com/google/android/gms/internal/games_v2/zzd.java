package com.google.android.gms.internal.games_v2;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.games.Games;

/* JADX INFO: loaded from: classes6.dex */
public final class zzd extends GoogleApi {
    public zzd(Context context, @Nullable com.google.android.gms.games.zzn zznVar) {
        super(context, (Api<com.google.android.gms.games.zzn>) Games.zzd, zznVar, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.common.api.GoogleApi
    protected final ClientSettings.Builder createClientSettingsBuilder() {
        ClientSettings.Builder builderCreateClientSettingsBuilder = super.createClientSettingsBuilder();
        if (getApiOptions() != null) {
            String str = ((com.google.android.gms.games.zzn) getApiOptions()).zzl;
        }
        return builderCreateClientSettingsBuilder;
    }
}

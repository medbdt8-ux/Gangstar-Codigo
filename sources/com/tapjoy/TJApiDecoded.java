package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TJApiDecoded {

    @NotNull
    public static final TJApiDecoded INSTANCE = new TJApiDecoded();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f52983a;

    public final void decode(@NotNull String apiKey) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Context context = TapjoyConnectCore.getInstance().getContext();
        f52983a = context != null ? context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0) : null;
        try {
            com.tapjoy.internal.d dVar = new com.tapjoy.internal.d(apiKey);
            if (dVar.f53280c != 1) {
                throw new IllegalArgumentException("The given API key was not for Android.");
            }
            String str = dVar.f53281d;
            Intrinsics.checkNotNullExpressionValue(str, "getAppId(...)");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("The given API key is corrupted.");
            }
            SharedPreferences sharedPreferences = f52983a;
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("pref_app_id", dVar.f53281d)) == null || (editorPutString2 = editorPutString.putString("pref_secret", dVar.f53282e)) == null) {
                return;
            }
            editorPutString2.apply();
        } catch (IllegalArgumentException e10) {
            throw new TapjoyIntegrationException(e10.getMessage());
        }
    }

    @NotNull
    public final String getAppID() {
        String string;
        SharedPreferences sharedPreferences = f52983a;
        return (sharedPreferences == null || (string = sharedPreferences.getString("pref_app_id", "")) == null) ? "" : string;
    }

    @NotNull
    public final String getSecretKey() {
        String string;
        SharedPreferences sharedPreferences = f52983a;
        return (sharedPreferences == null || (string = sharedPreferences.getString("pref_secret", "")) == null) ? "" : string;
    }
}

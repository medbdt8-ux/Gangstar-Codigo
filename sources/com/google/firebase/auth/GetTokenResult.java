package com.google.firebase.auth;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GetTokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f28529b;

    @KeepForSdk
    public GetTokenResult(@Nullable String str, @NonNull Map<String, Object> map) {
        this.f28528a = str;
        this.f28529b = map;
    }

    private final long a(String str) {
        Integer num = (Integer) this.f28529b.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }

    public long getAuthTimestamp() {
        return a("auth_time");
    }

    @NonNull
    public Map<String, Object> getClaims() {
        return this.f28529b;
    }

    public long getExpirationTimestamp() {
        return a(AuthenticationTokenClaims.JSON_KEY_EXP);
    }

    public long getIssuedAtTimestamp() {
        return a(AuthenticationTokenClaims.JSON_KEY_IAT);
    }

    @Nullable
    public String getSignInProvider() {
        Map map = (Map) this.f28529b.get("firebase");
        if (map != null) {
            return (String) map.get("sign_in_provider");
        }
        return null;
    }

    @Nullable
    @KeepForSdk
    public String getSignInSecondFactor() {
        Map map = (Map) this.f28529b.get("firebase");
        if (map != null) {
            return (String) map.get("sign_in_second_factor");
        }
        return null;
    }

    @Nullable
    public String getToken() {
        return this.f28528a;
    }
}

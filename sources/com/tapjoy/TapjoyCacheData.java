package com.tapjoy;

import com.tapjoy.TJAdUnitConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class TapjoyCacheData {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f53174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53175d;

    public static final class Companion {
        public Companion(kotlin.jvm.internal.l lVar) {
        }

        @Nullable
        public final TapjoyCacheData fromJson(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("url", jSONObject.optString("assetURL", ""));
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("localFilePath", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            return new TapjoyCacheData(strOptString, strOptString2, (jSONObject.optLong(TapjoyConstants.TJC_TIME_TO_LIVE, TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) * ((long) 1000)) + System.currentTimeMillis(), jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID, ""));
        }
    }

    public TapjoyCacheData(@NotNull String url, @NotNull String localFilePath, long j10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        this.f53172a = url;
        this.f53173b = localFilePath;
        this.f53174c = j10;
        this.f53175d = str;
    }

    public static /* synthetic */ TapjoyCacheData copy$default(TapjoyCacheData tapjoyCacheData, String str, String str2, long j10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tapjoyCacheData.f53172a;
        }
        if ((i10 & 2) != 0) {
            str2 = tapjoyCacheData.f53173b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            j10 = tapjoyCacheData.f53174c;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            str3 = tapjoyCacheData.f53175d;
        }
        return tapjoyCacheData.copy(str, str4, j11, str3);
    }

    @NotNull
    public final String component1() {
        return this.f53172a;
    }

    @NotNull
    public final String component2() {
        return this.f53173b;
    }

    public final long component3() {
        return this.f53174c;
    }

    @Nullable
    public final String component4() {
        return this.f53175d;
    }

    @NotNull
    public final TapjoyCacheData copy(@NotNull String url, @NotNull String localFilePath, long j10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        return new TapjoyCacheData(url, localFilePath, j10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TapjoyCacheData)) {
            return false;
        }
        TapjoyCacheData tapjoyCacheData = (TapjoyCacheData) obj;
        return Intrinsics.areEqual(this.f53172a, tapjoyCacheData.f53172a) && Intrinsics.areEqual(this.f53173b, tapjoyCacheData.f53173b) && this.f53174c == tapjoyCacheData.f53174c && Intrinsics.areEqual(this.f53175d, tapjoyCacheData.f53175d);
    }

    public final long getExpiresAt() {
        return this.f53174c;
    }

    @NotNull
    public final String getLocalFilePath() {
        return this.f53173b;
    }

    @NotNull
    public final String getMimeType() {
        String strSubstring;
        String strSubstring2 = this.f53172a;
        if (kotlin.text.j.endsWith$default(strSubstring2, ".", false, 2, (Object) null)) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        if (kotlin.text.j.lastIndexOf$default((CharSequence) strSubstring2, '.', 0, false, 6, (Object) null) != -1) {
            strSubstring = strSubstring2.substring(kotlin.text.j.lastIndexOf$default((CharSequence) strSubstring2, '.', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        int iHashCode = strSubstring.hashCode();
        return iHashCode != 3401 ? iHashCode != 98819 ? (iHashCode == 3213227 && strSubstring.equals(TJAdUnitConstants.String.HTML)) ? "text/html" : "application/octet-stream" : !strSubstring.equals("css") ? "application/octet-stream" : "text/css" : !strSubstring.equals("js") ? "application/octet-stream" : "text/javascript";
    }

    @Nullable
    public final String getOfferId() {
        return this.f53175d;
    }

    @NotNull
    public final String getUrl() {
        return this.f53172a;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.f53174c) + ((this.f53173b.hashCode() + (this.f53172a.hashCode() * 31)) * 31)) * 31;
        String str = this.f53175d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isExpired() {
        return this.f53174c <= System.currentTimeMillis();
    }

    @NotNull
    public final String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", this.f53172a);
        jSONObject.put("localFilePath", this.f53173b);
        jSONObject.put(TapjoyConstants.TJC_TIME_TO_LIVE, (this.f53174c - System.currentTimeMillis()) / ((long) 1000));
        String str = this.f53175d;
        if (str != null) {
            jSONObject.put(TapjoyConstants.TJC_PLACEMENT_OFFER_ID, str);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public String toString() {
        return "TapjoyCacheData(url=" + this.f53172a + ", localFilePath=" + this.f53173b + ", expiresAt=" + this.f53174c + ", offerId=" + this.f53175d + ")";
    }

    public /* synthetic */ TapjoyCacheData(String str, String str2, long j10, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this(str, str2, j10, (i10 & 8) != 0 ? null : str3);
    }
}

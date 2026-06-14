package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.a3;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2 f7897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f7900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a3 f7902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f7903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7905i;

    public MaxAdWaterfallInfoImpl(y2 y2Var, long j10, List<MaxNetworkResponseInfo> list, String str) {
        this(y2Var, y2Var.U(), y2Var.V(), j10, list, y2Var.N(), y2Var.T(), str, y2Var.Q());
    }

    public String getEventId() {
        return this.f7905i;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.f7901e;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.f7897a;
    }

    public String getMCode() {
        return this.f7904h;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.f7898b;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.f7900d;
    }

    public List<String> getPostbackUrls() {
        return this.f7903g;
    }

    public a3 getRequestParameters() {
        return this.f7902f;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.f7899c;
    }

    @NonNull
    public String toString() {
        return "MaxAdWaterfallInfo{name=" + this.f7898b + ", testName=" + this.f7899c + ", networkResponses=" + this.f7900d + ", latencyMillis=" + this.f7901e + '}';
    }

    public MaxAdWaterfallInfoImpl(@Nullable y2 y2Var, String str, String str2, long j10, List<MaxNetworkResponseInfo> list, a3 a3Var, List<String> list2, String str3, String str4) {
        this.f7897a = y2Var;
        this.f7898b = str;
        this.f7899c = str2;
        this.f7901e = j10;
        this.f7900d = list;
        this.f7902f = a3Var;
        this.f7903g = list2;
        this.f7904h = str3;
        this.f7905i = str4;
    }
}

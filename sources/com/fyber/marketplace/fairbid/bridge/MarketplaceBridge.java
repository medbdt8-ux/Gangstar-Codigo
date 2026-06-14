package com.fyber.marketplace.fairbid.bridge;

import android.content.Context;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Map;
import org.json.JSONObject;
import r1.b;
import r1.e;
import r1.j;
import r1.k;
import r1.m;
import s1.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MarketplaceBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f19033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f19034b = new Object();

    public static void currentAudienceAppliesCoppa() {
        InneractiveAdManager.currentAudienceAppliesToCoppa();
    }

    public static void currentAudienceIsAChild() {
        InneractiveAdManager.currentAudienceIsAChild();
    }

    public static MarketplaceBridge getInstance() {
        h hVar = f19033a;
        if (hVar == null) {
            synchronized (f19034b) {
                try {
                    hVar = f19033a;
                    if (hVar == null) {
                        hVar = new h();
                        f19033a = hVar;
                    }
                } finally {
                }
            }
        }
        return hVar;
    }

    public static String getVersion() {
        return InneractiveAdManager.getVersion();
    }

    public static MarketplaceBridge initialize(Context context, String str, String str2, boolean z10) {
        InneractiveAdManager.initialize(context, str);
        IAConfigManager.O.f15249t = str2;
        IAlog.f18772a = z10 ? 2 : 5;
        return getInstance();
    }

    public static boolean isChild() {
        return InneractiveAdManager.isCurrentUserAChild();
    }

    public abstract b getAuctionParameters();

    public abstract b getAuctionParameters(String str);

    public abstract boolean isMuted();

    public abstract void loadBannerAd(String str, JSONObject jSONObject, Map<String, String> map, e eVar);

    public abstract void loadInterstitialAd(String str, JSONObject jSONObject, Map<String, String> map, j jVar);

    public abstract void loadRewardedAd(String str, JSONObject jSONObject, Map<String, String> map, m mVar);

    public abstract String requestUserAgent(k kVar);

    public abstract void setMuted(boolean z10);
}

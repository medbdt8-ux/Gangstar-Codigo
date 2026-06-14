package com.moloco.sdk.common_adapter_internal;

import com.moloco.sdk.Init;
import com.moloco.sdk.publisher.bidrequest.Geo;

/* JADX INFO: loaded from: classes8.dex */
public final class AdapterAccessKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Geo f47861a = new Geo(null, null, null, null, null, null);

    public static final AdapterSessionData a(Init.SDKInitResponse sDKInitResponse, String str) {
        Geo geo;
        Init.SDKInitResponse.Geo geo2 = sDKInitResponse.getGeo();
        if (geo2 != null) {
            geo = new Geo(geo2.getCity(), geo2.getCountryIso3Code(), geo2.getCountryIso2Code(), geo2.getZipCode(), Float.valueOf(geo2.getLatitude()), Float.valueOf(geo2.getLongitude()));
        } else {
            geo = f47861a;
        }
        Geo geo3 = geo;
        Init.SDKInitResponse.DirectAdsConfig directAdsConfig = sDKInitResponse.getDirectAdsConfig();
        return new AdapterSessionData(geo3, directAdsConfig != null ? directAdsConfig.getUrl() : null, sDKInitResponse.getAppId(), sDKInitResponse.getPublisherId(), sDKInitResponse.getPlatformId());
    }
}

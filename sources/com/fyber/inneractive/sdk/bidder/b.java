package com.fyber.inneractive.sdk.bidder;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.Topic;
import android.app.NotificationManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.v0;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.protobuf.y0;
import com.fyber.inneractive.sdk.protobuf.z0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.s1;
import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e, v0, com.fyber.inneractive.sdk.config.cellular.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f15107h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f15108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.serverapi.c f15109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f15110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f15111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f15112e = new AtomicReference(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f15113f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15114g = new Object();

    public b() {
        com.fyber.inneractive.sdk.config.cellular.a aVar;
        com.fyber.inneractive.sdk.serverapi.c cVar = new com.fyber.inneractive.sdk.serverapi.c(com.fyber.inneractive.sdk.config.global.r.a());
        this.f15109b = cVar;
        d dVar = new d(cVar);
        this.f15110c = dVar;
        this.f15108a = TokenParametersOuterClass$TokenParameters.newBuilder();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        iAConfigManager.f15253x.f15447d = this;
        if (iAConfigManager.f15250u.f15418b.a(true, "bidding_token_wait_for_ua")) {
            s1 s1Var = iAConfigManager.f15254y;
            s1Var.b();
            if (!s1Var.f18838d.get()) {
                s1Var.c();
            }
            dVar.f15117b = iAConfigManager.f15254y.a();
        }
        if (!InneractiveAdManager.isCurrentUserAChild() && (aVar = iAConfigManager.N) != null) {
            try {
                aVar.f15264c.add(this);
            } catch (Throwable th) {
                IAlog.a("failed to add network observer", th, new Object[0]);
            }
        }
        f fVar = new f(this);
        this.f15111d = fVar;
        fVar.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final byte[] a() {
        JSONArray jSONArrayA;
        int i10;
        int i11;
        r0 r0Var;
        l0 l0Var;
        String str;
        int i12 = 3;
        int i13 = 4;
        char c10 = 0;
        k kVar = this.f15108a;
        kVar.f18507b = (z0) kVar.f18507b.dynamicMethod(y0.NEW_MUTABLE_INSTANCE);
        k kVar2 = this.f15108a;
        this.f15110c.getClass();
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA = h.a("1.2");
        kVar2.c();
        ((TokenParametersOuterClass$TokenParameters) kVar2.f18507b).setVersion(nullableStringA);
        if (this.f15112e.get() != null) {
            this.f15110c.a();
        }
        k kVar3 = this.f15108a;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA2 = h.a(this.f15110c.f15117b);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setUserAgent(nullableStringA2);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA3 = h.a(this.f15110c.f15118c);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setSdkVersion(nullableStringA3);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA4 = h.a(this.f15110c.f15119d);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setBundleID(nullableStringA4);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA5 = h.a(this.f15110c.f15120e);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceModel(nullableStringA5);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA6 = h.a(this.f15110c.f15121f);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setAppVersion(nullableStringA6);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA7 = h.a("Android");
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceOS(nullableStringA7);
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32A = h.a(Build.VERSION.SDK_INT);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceApi(nullableUInt32A);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA8 = h.a(Build.VERSION.RELEASE);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setOsVersion(nullableStringA8);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA9 = h.a(this.f15110c.f15122g);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceLanguage(nullableStringA9);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA10 = h.a(this.f15110c.f15123h);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setCountryCode(nullableStringA10);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA11 = h.a(this.f15110c.f15124i);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setCarrierName(nullableStringA11);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA12 = h.a(this.f15110c.f15125j);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setMobileCountryCode(nullableStringA12);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA13 = h.a(this.f15110c.f15126k);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setMobileNetworkCode(nullableStringA13);
        Long l10 = this.f15110c.f15127l;
        x xVarNewBuilder = TokenParametersOuterClass$TokenParameters.NullableSInt32.newBuilder();
        if (l10 != null) {
            int iIntValue = l10.intValue();
            xVarNewBuilder.c();
            ((TokenParametersOuterClass$TokenParameters.NullableSInt32) xVarNewBuilder.f18507b).setData(iIntValue);
        }
        TokenParametersOuterClass$TokenParameters.NullableSInt32 nullableSInt32 = (TokenParametersOuterClass$TokenParameters.NullableSInt32) xVarNewBuilder.a();
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setOffsetFromGMT(nullableSInt32);
        IAConfigManager iAConfigManager = IAConfigManager.O;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA14 = h.a(iAConfigManager.D.f15293g);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setUserID(nullableStringA14);
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32A2 = h.a(this.f15110c.f15128m);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceWidth(nullableUInt32A2);
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32A3 = h.a(this.f15110c.f15129n);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setDeviceHeight(nullableUInt32A3);
        q qVar = this.f15110c.f15130o;
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setFrameworkName(qVar);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA15 = h.a(this.f15110c.f15131p);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setInputLanguages(nullableStringA15);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA16 = h.a(this.f15110c.H);
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setMediationType(nullableStringA16);
        this.f15110c.getClass();
        com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.f16017p;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA17 = h.a(lVar != null ? lVar.getOdt() : "");
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setOdt(nullableStringA17);
        Integer numA = com.fyber.inneractive.sdk.serverapi.b.a();
        z zVarNewBuilder = TokenParametersOuterClass$TokenParameters.NullableUInt32.newBuilder();
        if (numA != null) {
            int iIntValue2 = numA.intValue();
            zVarNewBuilder.c();
            ((TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder.f18507b).setData(iIntValue2);
        }
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32 = (TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder.a();
        kVar3.c();
        ((TokenParametersOuterClass$TokenParameters) kVar3.f18507b).setAdServicesVersion(nullableUInt32);
        com.fyber.inneractive.sdk.config.g gVar = iAConfigManager.D;
        if (gVar != null) {
            k kVar4 = this.f15108a;
            if (gVar.f15290d == null) {
                gVar.f15291e = gVar.h();
            }
            if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
                str = null;
            } else {
                str = gVar.f15290d;
                if (str == null) {
                    str = gVar.f15291e;
                }
            }
            TokenParametersOuterClass$TokenParameters.NullableString nullableStringA18 = h.a(str);
            kVar4.c();
            ((TokenParametersOuterClass$TokenParameters) kVar4.f18507b).setGdprString(nullableStringA18);
            TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA = h.a(gVar.d());
            kVar4.c();
            ((TokenParametersOuterClass$TokenParameters) kVar4.f18507b).setGdprConsent(nullableBoolA);
            TokenParametersOuterClass$TokenParameters.NullableString nullableStringA19 = h.a(com.fyber.inneractive.sdk.util.o.f18820a == null ? null : gVar.f15294h);
            kVar4.c();
            ((TokenParametersOuterClass$TokenParameters) kVar4.f18507b).setCcpaString(nullableStringA19);
            TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA2 = h.a(com.fyber.inneractive.sdk.util.o.f18820a == null ? null : gVar.f15295i);
            kVar4.c();
            ((TokenParametersOuterClass$TokenParameters) kVar4.f18507b).setLgpdConsent(nullableBoolA2);
            Boolean bool = gVar.f15296j;
            if (bool != null && bool.booleanValue()) {
                k kVar5 = this.f15108a;
                TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA3 = h.a(bool);
                kVar5.c();
                ((TokenParametersOuterClass$TokenParameters) kVar5.f18507b).setCoppaApplies(nullableBoolA3);
            }
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            k kVar6 = this.f15108a;
            com.fyber.inneractive.sdk.config.v vVar = com.fyber.inneractive.sdk.config.u.f15434a.f15442b;
            boolean z10 = vVar != null ? vVar.f15439b : false;
            kVar6.c();
            ((TokenParametersOuterClass$TokenParameters) kVar6.f18507b).setDnt(z10);
        }
        k kVar7 = this.f15108a;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA20 = h.a(this.f15110c.f15132q);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setNetwork(nullableStringA20);
        d0 d0Var = this.f15110c.f15133r;
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setSecureContent(d0Var);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA4 = h.a(this.f15110c.B);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setBatteryCharging(nullableBoolA4);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA5 = h.a(this.f15110c.f15134s);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setHeadsetPlugged(nullableBoolA5);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA6 = h.a(this.f15110c.f15135t);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setBluetoothPlugged(nullableBoolA6);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA7 = h.a(this.f15110c.f15136u);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setLowPowerMode(nullableBoolA7);
        boolean z11 = this.f15110c.f15137v;
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setDarkMode(z11);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA8 = h.a(this.f15110c.f15138w);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setAirplaneMode(nullableBoolA8);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA9 = h.a(this.f15110c.f15139x);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setDndMode(nullableBoolA9);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA10 = h.a(this.f15110c.f15140y);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setIsRingMuted(nullableBoolA10);
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32A4 = h.a(this.f15110c.f15141z);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setSessionDuration(nullableUInt32A4);
        String str2 = this.f15110c.C;
        z zVarNewBuilder2 = TokenParametersOuterClass$TokenParameters.NullableUInt32.newBuilder();
        if (!TextUtils.isEmpty(str2)) {
            int i14 = Integer.parseInt(str2);
            zVarNewBuilder2.c();
            ((TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder2.f18507b).setData(i14);
        }
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt322 = (TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder2.a();
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setBatteryLevel(nullableUInt322);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA11 = h.a(Boolean.valueOf(TextUtils.equals(iAConfigManager.f15253x.a(UnitDisplayType.INTERSTITIAL, "LAST_VAST_SKIPED"), "1")));
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setPriorSkip(nullableBoolA11);
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt32A5 = h.a(this.f15110c.D);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setUserAge(nullableUInt32A5);
        InneractiveUserConfig.Gender gender = this.f15110c.E;
        n0 n0Var = gender == InneractiveUserConfig.Gender.FEMALE ? n0.FEMALE : gender == InneractiveUserConfig.Gender.MALE ? n0.MALE : n0.UNKNOWN;
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setUserGender(n0Var);
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA21 = h.a(this.f15110c.G);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setZipCode(nullableStringA21);
        boolean z12 = this.f15110c.F;
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setMuteAudio(z12);
        TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA12 = h.a(this.f15110c.L);
        kVar7.c();
        ((TokenParametersOuterClass$TokenParameters) kVar7.f18507b).setMediaMuted(nullableBoolA12);
        com.fyber.inneractive.sdk.config.v vVar2 = com.fyber.inneractive.sdk.config.u.f15434a.f15442b;
        if (vVar2 != null ? vVar2.f15440c : false) {
            k kVar8 = this.f15108a;
            TokenParametersOuterClass$TokenParameters.NullableString nullableStringA22 = h.a(this.f15110c.A);
            kVar8.c();
            ((TokenParametersOuterClass$TokenParameters) kVar8.f18507b).setAmazonId(nullableStringA22);
        } else {
            k kVar9 = this.f15108a;
            TokenParametersOuterClass$TokenParameters.NullableString nullableStringA23 = h.a(this.f15110c.A);
            kVar9.c();
            ((TokenParametersOuterClass$TokenParameters) kVar9.f18507b).setAaid(nullableStringA23);
        }
        UnitDisplayType[] unitDisplayTypeArrValues = UnitDisplayType.values();
        int length = unitDisplayTypeArrValues.length;
        int i15 = 0;
        while (i15 < length) {
            UnitDisplayType unitDisplayType = unitDisplayTypeArrValues[i15];
            if (unitDisplayType.isDeprecated()) {
                i10 = i12;
                i11 = i13;
            } else {
                int[] iArr = g.f15143a;
                int i16 = iArr[unitDisplayType.ordinal()];
                l0 l0Var2 = i16 != 1 ? i16 != 2 ? i16 != i12 ? i16 != i13 ? i16 != 5 ? l0.UNITDISPLAYTYPEUNKNOWN : l0.TYPENATIVE : l0.MRECT : l0.REWARDED : l0.INTERSTITIAL : l0.BANNER;
                com.fyber.inneractive.sdk.serverapi.a aVar = com.fyber.inneractive.sdk.serverapi.b.f18705a;
                IAConfigManager iAConfigManager2 = IAConfigManager.O;
                String strA = iAConfigManager2.f15253x.a(unitDisplayType, "LAST_DOMAIN_SHOWED");
                if (!TextUtils.isEmpty(strA) && strA.contains(",")) {
                    strA = strA.split(",")[c10];
                }
                if (!TextUtils.isEmpty(strA)) {
                    k kVar10 = this.f15108a;
                    r rVarNewBuilder = TokenParametersOuterClass$TokenParameters.LastAdomain.newBuilder();
                    rVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.LastAdomain) rVarNewBuilder.f18507b).setAdomain(strA);
                    rVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.LastAdomain) rVarNewBuilder.f18507b).setType(l0Var2);
                    TokenParametersOuterClass$TokenParameters.LastAdomain lastAdomain = (TokenParametersOuterClass$TokenParameters.LastAdomain) rVarNewBuilder.a();
                    kVar10.c();
                    ((TokenParametersOuterClass$TokenParameters) kVar10.f18507b).addLastAdomains(lastAdomain);
                }
                String strA2 = iAConfigManager2.f15253x.a(unitDisplayType, "LAST_APP_BUNDLE_ID");
                if (!TextUtils.isEmpty(strA2)) {
                    k kVar11 = this.f15108a;
                    t tVarNewBuilder = TokenParametersOuterClass$TokenParameters.LastAdvertisedBundle.newBuilder();
                    tVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.LastAdvertisedBundle) tVarNewBuilder.f18507b).setLastBundle(strA2);
                    tVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.LastAdvertisedBundle) tVarNewBuilder.f18507b).setType(l0Var2);
                    TokenParametersOuterClass$TokenParameters.LastAdvertisedBundle lastAdvertisedBundle = (TokenParametersOuterClass$TokenParameters.LastAdvertisedBundle) tVarNewBuilder.a();
                    kVar11.c();
                    ((TokenParametersOuterClass$TokenParameters) kVar11.f18507b).addLastAdvertisedBundles(lastAdvertisedBundle);
                }
                if (TextUtils.equals(iAConfigManager2.f15253x.a(unitDisplayType, "LAST_CLICKED"), "1")) {
                    k kVar12 = this.f15108a;
                    int i17 = iArr[unitDisplayType.ordinal()];
                    if (i17 == 1) {
                        i10 = 3;
                        i11 = 4;
                        l0Var = l0.BANNER;
                    } else if (i17 != 2) {
                        i10 = 3;
                        if (i17 != 3) {
                            i11 = 4;
                            l0Var = i17 != 4 ? i17 != 5 ? l0.UNITDISPLAYTYPEUNKNOWN : l0.TYPENATIVE : l0.MRECT;
                        } else {
                            i11 = 4;
                            l0Var = l0.REWARDED;
                        }
                    } else {
                        i10 = 3;
                        i11 = 4;
                        l0Var = l0.INTERSTITIAL;
                    }
                    kVar12.c();
                    ((TokenParametersOuterClass$TokenParameters) kVar12.f18507b).addPriorClicks(l0Var);
                } else {
                    i10 = 3;
                    i11 = 4;
                }
                a("display", unitDisplayType, l0Var2);
                if (unitDisplayType.isFullscreenUnit()) {
                    a("video", unitDisplayType, l0Var2);
                    String strA3 = iAConfigManager2.f15253x.a(unitDisplayType, "LAST_VAST_CLICKED_TYPE");
                    if (!TextUtils.isEmpty(strA3)) {
                        k kVar13 = this.f15108a;
                        a0 a0VarNewBuilder = TokenParametersOuterClass$TokenParameters.PriorVideoClickType.newBuilder();
                        strA3.getClass();
                        int i18 = -1;
                        switch (strA3.hashCode()) {
                            case 49:
                                if (strA3.equals("1")) {
                                    i18 = 0;
                                }
                                break;
                            case 50:
                                if (strA3.equals("2")) {
                                    i18 = 1;
                                }
                                break;
                            case 51:
                                if (strA3.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                    i18 = 2;
                                }
                                break;
                            case 52:
                                if (strA3.equals(ConstantDef.SDK_CONTENT_VERSION)) {
                                    i18 = i10;
                                }
                                break;
                            case 53:
                                if (strA3.equals(CampaignEx.CLICKMODE_ON)) {
                                    i18 = i11;
                                }
                                break;
                        }
                        switch (i18) {
                            case 0:
                                r0Var = r0.CTABUTTON;
                                break;
                            case 1:
                                r0Var = r0.COMPANION;
                                break;
                            case 2:
                                r0Var = r0.VIDEOVIEW;
                                break;
                            case 3:
                                r0Var = r0.APPINFO;
                                break;
                            case 4:
                                r0Var = r0.STOREPROMO;
                                break;
                            default:
                                r0Var = r0.NOCLICK;
                                break;
                        }
                        a0VarNewBuilder.c();
                        ((TokenParametersOuterClass$TokenParameters.PriorVideoClickType) a0VarNewBuilder.f18507b).setClickType(r0Var);
                        a0VarNewBuilder.c();
                        ((TokenParametersOuterClass$TokenParameters.PriorVideoClickType) a0VarNewBuilder.f18507b).setType(l0Var2);
                        TokenParametersOuterClass$TokenParameters.PriorVideoClickType priorVideoClickType = (TokenParametersOuterClass$TokenParameters.PriorVideoClickType) a0VarNewBuilder.a();
                        kVar13.c();
                        ((TokenParametersOuterClass$TokenParameters) kVar13.f18507b).addPriorClickTypes(priorVideoClickType);
                    }
                }
            }
            i15++;
            i12 = i10;
            i13 = i11;
            c10 = 0;
        }
        com.fyber.inneractive.sdk.serverapi.c cVar = this.f15109b;
        cVar.getClass();
        com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
        cVar.f18709a = rVarA;
        rVarA.a(false, "");
        com.fyber.inneractive.sdk.config.global.r rVar = this.f15109b.f18709a;
        if (rVar != null) {
            jSONArrayA = com.fyber.inneractive.sdk.config.global.g.a(rVar.f15333b, true);
            IAlog.a("%s: active experiments json set = %s", "SupportedFeaturesProvider", jSONArrayA);
        } else {
            jSONArrayA = null;
        }
        if (jSONArrayA != null) {
            for (int i19 = 0; i19 < jSONArrayA.length(); i19++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayA.optJSONObject(i19);
                if (jSONObjectOptJSONObject != null) {
                    n nVarNewBuilder = TokenParametersOuterClass$TokenParameters.Experiment.newBuilder();
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    nVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.Experiment) nVarNewBuilder.f18507b).setIdentifier(strOptString);
                    String strOptString2 = jSONObjectOptJSONObject.optString("v");
                    nVarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.Experiment) nVarNewBuilder.f18507b).setVariant(strOptString2);
                    k kVar14 = this.f15108a;
                    TokenParametersOuterClass$TokenParameters.Experiment experiment = (TokenParametersOuterClass$TokenParameters.Experiment) nVarNewBuilder.a();
                    kVar14.c();
                    ((TokenParametersOuterClass$TokenParameters) kVar14.f18507b).addAbExperiments(experiment);
                }
            }
        }
        k kVar15 = this.f15108a;
        int i20 = com.fyber.inneractive.sdk.config.k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.number");
        z zVarNewBuilder3 = TokenParametersOuterClass$TokenParameters.NullableUInt32.newBuilder();
        if (!TextUtils.isEmpty(property)) {
            int i21 = Integer.parseInt(property);
            zVarNewBuilder3.c();
            ((TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder3.f18507b).setData(i21);
        }
        TokenParametersOuterClass$TokenParameters.NullableUInt32 nullableUInt323 = (TokenParametersOuterClass$TokenParameters.NullableUInt32) zVarNewBuilder3.a();
        kVar15.c();
        ((TokenParametersOuterClass$TokenParameters) kVar15.f18507b).setPortal(nullableUInt323);
        k kVar16 = this.f15108a;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA24 = h.a(System.getProperty("ia.testEnvironmentConfiguration.response"));
        kVar16.c();
        ((TokenParametersOuterClass$TokenParameters) kVar16.f18507b).setMockResponseId(nullableStringA24);
        k kVar17 = this.f15108a;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA25 = h.a(this.f15110c.I);
        kVar17.c();
        ((TokenParametersOuterClass$TokenParameters) kVar17.f18507b).setIgniteVersion(nullableStringA25);
        k kVar18 = this.f15108a;
        TokenParametersOuterClass$TokenParameters.NullableString nullableStringA26 = h.a(this.f15110c.J);
        kVar18.c();
        ((TokenParametersOuterClass$TokenParameters) kVar18.f18507b).setIgnitePackageName(nullableStringA26);
        if (this.f15110c.K) {
            k kVar19 = this.f15108a;
            TokenParametersOuterClass$TokenParameters.NullableBool nullableBoolA13 = h.a(Boolean.TRUE);
            kVar19.c();
            ((TokenParametersOuterClass$TokenParameters) kVar19.f18507b).setChildMode(nullableBoolA13);
        }
        ArrayList arrayList = this.f15110c.M;
        if (IAConfigManager.c() && arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                EncryptedTopic encryptedTopicA = o1.a.a(it.next());
                l lVarNewBuilder = TokenParametersOuterClass$TokenParameters.EncryptedTopic.newBuilder();
                byte[] encryptedTopic = encryptedTopicA.getEncryptedTopic();
                com.fyber.inneractive.sdk.protobuf.q qVar2 = com.fyber.inneractive.sdk.protobuf.s.f18495b;
                int length2 = encryptedTopic.length;
                com.fyber.inneractive.sdk.protobuf.s.a(0, length2, encryptedTopic.length);
                com.fyber.inneractive.sdk.protobuf.o oVar = com.fyber.inneractive.sdk.protobuf.s.f18496c;
                com.fyber.inneractive.sdk.protobuf.q qVar3 = new com.fyber.inneractive.sdk.protobuf.q(oVar.a(encryptedTopic, 0, length2));
                lVarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.EncryptedTopic) lVarNewBuilder.f18507b).setEncryptedTopic(qVar3);
                String keyIdentifier = encryptedTopicA.getKeyIdentifier();
                lVarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.EncryptedTopic) lVarNewBuilder.f18507b).setKeyIdentifier(keyIdentifier);
                byte[] encapsulatedKey = encryptedTopicA.getEncapsulatedKey();
                int length3 = encapsulatedKey.length;
                com.fyber.inneractive.sdk.protobuf.s.a(0, length3, encapsulatedKey.length);
                com.fyber.inneractive.sdk.protobuf.q qVar4 = new com.fyber.inneractive.sdk.protobuf.q(oVar.a(encapsulatedKey, 0, length3));
                lVarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.EncryptedTopic) lVarNewBuilder.f18507b).setEncapsulatedKey(qVar4);
                TokenParametersOuterClass$TokenParameters.EncryptedTopic encryptedTopic2 = (TokenParametersOuterClass$TokenParameters.EncryptedTopic) lVarNewBuilder.a();
                k kVar20 = this.f15108a;
                kVar20.c();
                ((TokenParametersOuterClass$TokenParameters) kVar20.f18507b).addEncryptedTopics(encryptedTopic2);
            }
        }
        ArrayList arrayList2 = this.f15110c.N;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Topic topicA = androidx.privacysandbox.ads.adservices.topics.i.a(it2.next());
                g0 g0VarNewBuilder = TokenParametersOuterClass$TokenParameters.Topic.newBuilder();
                int topicId = topicA.getTopicId();
                g0VarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.Topic) g0VarNewBuilder.f18507b).setTopicId(topicId);
                long modelVersion = topicA.getModelVersion();
                g0VarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.Topic) g0VarNewBuilder.f18507b).setModelVersion(modelVersion);
                long taxonomyVersion = topicA.getTaxonomyVersion();
                g0VarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.Topic) g0VarNewBuilder.f18507b).setTaxonomyVersion(taxonomyVersion);
                TokenParametersOuterClass$TokenParameters.Topic topic = (TokenParametersOuterClass$TokenParameters.Topic) g0VarNewBuilder.a();
                k kVar21 = this.f15108a;
                kVar21.c();
                ((TokenParametersOuterClass$TokenParameters) kVar21.f18507b).addTopics(topic);
            }
        }
        return ((TokenParametersOuterClass$TokenParameters) this.f15108a.a()).toByteArray();
    }

    public final void b() {
        if (this.f15113f.compareAndSet(false, true)) {
            try {
                this.f15112e.set(Base64.encodeToString(a(), 2));
            } catch (Throwable th) {
                IAlog.b("Failed to generate token with error: %s", th.getMessage());
            }
            this.f15113f.set(false);
        }
    }

    public final void c() {
        int currentInterruptionFilter = ((NotificationManager) com.fyber.inneractive.sdk.util.o.f18820a.getSystemService("notification")).getCurrentInterruptionFilter();
        boolean z10 = currentInterruptionFilter >= 2 && currentInterruptionFilter <= 4;
        Boolean bool = this.f15110c.f15139x;
        if (bool == null || bool.booleanValue() != z10) {
            this.f15110c.f15139x = Boolean.valueOf(z10);
            d();
        }
    }

    public final void d() {
        com.fyber.inneractive.sdk.util.r.f18827a.execute(new a(this));
    }

    @Override // com.fyber.inneractive.sdk.config.cellular.h
    public final void a(com.fyber.inneractive.sdk.util.z0 z0Var) {
        if (TextUtils.equals(this.f15110c.f15132q, z0Var.b())) {
            return;
        }
        this.f15110c.f15132q = z0Var.b();
        d();
    }

    public final void a(String str, UnitDisplayType unitDisplayType, l0 l0Var) {
        ArrayList<com.fyber.inneractive.sdk.cache.session.g> arrayList;
        int i10;
        j0 j0Var;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.cache.session.e eVar = iAConfigManager.f15253x.f15444a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.cache.session.k kVar = (com.fyber.inneractive.sdk.cache.session.k) eVar.f15173b.get(com.fyber.inneractive.sdk.cache.session.enums.c.a(unitDisplayType.value(), str));
            TokenParametersOuterClass$TokenParameters.UserSession userSession = null;
            if (kVar != null) {
                ArrayList arrayList2 = new ArrayList(kVar);
                Collections.sort(arrayList2, new com.fyber.inneractive.sdk.cache.session.j());
                arrayList = new ArrayList(arrayList2);
            } else {
                arrayList = null;
            }
            try {
                i10 = Integer.parseInt(iAConfigManager.f15250u.f15418b.a("number_of_sessions", Integer.toString(5)));
            } catch (Throwable unused) {
                i10 = 5;
            }
            int i11 = i10 >= 0 ? i10 : 5;
            if (i11 > 0 && arrayList != null && arrayList.size() >= i11) {
                if (str.equals("video")) {
                    j0Var = j0.VIDEO;
                } else if (!str.equals("display")) {
                    j0Var = j0.UNITCONTENTTYPEUNKNOWN;
                } else {
                    j0Var = j0.DISPLAY;
                }
                o0 o0VarNewBuilder = TokenParametersOuterClass$TokenParameters.UserSession.newBuilder();
                o0VarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.UserSession) o0VarNewBuilder.f18507b).setSubType(j0Var);
                int i12 = 0;
                for (com.fyber.inneractive.sdk.cache.session.g gVar : arrayList) {
                    e0 e0VarNewBuilder = TokenParametersOuterClass$TokenParameters.SessionData.newBuilder();
                    int i13 = gVar.f15179b;
                    e0VarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.SessionData) e0VarNewBuilder.f18507b).setClicks(i13);
                    int i14 = gVar.f15178a;
                    e0VarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.SessionData) e0VarNewBuilder.f18507b).setImpressions(i14);
                    if (str.equals("video") || l0Var.equals(l0.REWARDED)) {
                        int i15 = gVar.f15180c;
                        e0VarNewBuilder.c();
                        ((TokenParametersOuterClass$TokenParameters.SessionData) e0VarNewBuilder.f18507b).setCompletions(i15);
                    }
                    TokenParametersOuterClass$TokenParameters.SessionData sessionData = (TokenParametersOuterClass$TokenParameters.SessionData) e0VarNewBuilder.a();
                    o0VarNewBuilder.c();
                    ((TokenParametersOuterClass$TokenParameters.UserSession) o0VarNewBuilder.f18507b).addSessionDataItems(sessionData);
                    i12++;
                    if (i12 >= i11) {
                        break;
                    }
                }
                o0VarNewBuilder.c();
                ((TokenParametersOuterClass$TokenParameters.UserSession) o0VarNewBuilder.f18507b).setType(l0Var);
                userSession = (TokenParametersOuterClass$TokenParameters.UserSession) o0VarNewBuilder.a();
            }
            if (userSession == null || userSession.getSessionDataItemsList().size() <= 0) {
                return;
            }
            k kVar2 = this.f15108a;
            kVar2.c();
            ((TokenParametersOuterClass$TokenParameters) kVar2.f18507b).addUserSessions(userSession);
        }
    }
}

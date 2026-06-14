package io.bidmachine;

import a7.d;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdFormat;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.measurer.OMSDKSettings;
import io.bidmachine.nativead.p;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.ResponsePayload;
import io.bidmachine.protobuf.TokenConfiguration;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.protobuf.sdk.Placement;
import io.bidmachine.protobuf.sdk.SDK;
import io.bidmachine.protobuf.sdk.User;
import io.bidmachine.r2;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import m7.d;
import y9.d;

/* JADX INFO: loaded from: classes9.dex */
abstract class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z9.k f63530a = new BidMachineTrackingObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f63531b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f63532c = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements ExpirationListener {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b(BidToken bidToken) {
            return String.format("BidToken expired - %s", bidToken.getId());
        }

        @Override // io.bidmachine.ExpirationListener
        public void onExpired(@NonNull final BidToken bidToken) {
            Logger.d("BidTokenManager", new ga.b() { // from class: io.bidmachine.s2
                @Override // ga.b
                public final Object get() {
                    return r2.b.b(bidToken);
                }
            });
            r2.u(bidToken);
            bidToken.destroyAdRequest();
        }
    }

    private static void A(AdsType adsType, BMError bMError) {
        f63530a.eventFinish(TrackEventType.GetBidToken, adsType, null, bMError);
    }

    static String f(Context context, AdPlacementConfig adPlacementConfig) {
        AdsType adsType = adPlacementConfig.getAdFormat().getAdsType();
        RequestTokenPayload requestTokenPayloadG = g(context, adPlacementConfig);
        if (requestTokenPayloadG == null) {
            w(adsType, BMError.internal("Failed to create RequestTokenPayload"));
            return "";
        }
        try {
            String strEncodeToString = Base64.encodeToString(requestTokenPayloadG.toByteArray(), 2);
            x(adsType);
            return strEncodeToString;
        } catch (Exception e10) {
            w(adsType, BMError.throwable("Failed to encode RequestTokenPayload", e10));
            v(requestTokenPayloadG.getTokenHashValue());
            return "";
        }
    }

    private static RequestTokenPayload g(Context context, AdPlacementConfig adPlacementConfig) {
        try {
            AdFormat adFormat = adPlacementConfig.getAdFormat();
            AdsType adsType = adFormat.getAdsType();
            g2 g2VarE = g2.e();
            RequestTokenPayload.Builder builderNewBuilder = RequestTokenPayload.newBuilder();
            final Placement.Builder placementBuilder = builderNewBuilder.getPlacementBuilder();
            placementBuilder.setAdFormat(ProtoUtils.createAdFormatBuilder(adFormat));
            placementBuilder.setAdType(adsType.getName());
            Utils.ifNotNull(adPlacementConfig.getPlacementId(), new Executable() { // from class: io.bidmachine.o2
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r2.m(placementBuilder, (String) obj);
                }
            });
            Utils.ifNotNull(adPlacementConfig.getCustomParams(), new Executable() { // from class: io.bidmachine.p2
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    r2.n(placementBuilder, (CustomParams) obj);
                }
            });
            App.Builder builderNewBuilder2 = App.newBuilder();
            g2VarE.h().build(context, builderNewBuilder2);
            builderNewBuilder.setAppData(builderNewBuilder2);
            User.Builder builderH = h(g2VarE);
            if (builderH != null) {
                builderNewBuilder.setUserData(builderH);
            }
            SDK.Builder sdkver = SDK.newBuilder().setSdk(BidMachine.NAME).setSdkver("3.5.0");
            OMSDKSettings.fill(sdkver);
            builderNewBuilder.setPlacementData(sdkver);
            g2VarE.i().b(context, builderNewBuilder, g2VarE.v());
            g2VarE.getSessionParams().h(context, builderNewBuilder, adsType);
            t(context, builderNewBuilder, adPlacementConfig);
            Struct.Builder builderNewBuilder3 = Struct.newBuilder();
            Struct privateStruct = ExtraParamsManager.get().getPrivateStruct(context);
            if (privateStruct != null) {
                builderNewBuilder3.putAllFields(privateStruct.getFieldsMap());
            }
            if (builderNewBuilder3.getFieldsCount() > 0) {
                builderNewBuilder.setExt(builderNewBuilder3.build());
            }
            return builderNewBuilder.build();
        } catch (Throwable th) {
            Logger.w(th);
            return null;
        }
    }

    private static User.Builder h(g2 g2Var) {
        try {
            y5 y5VarV = g2Var.v();
            User.Builder builderNewBuilder = User.newBuilder();
            y5VarV.c(builderNewBuilder);
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void i(HeaderBiddingPlacement.Builder builder, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                builder.addAllAdUnits(((HeaderBiddingPlacement) ((Any) it.next()).unpack(HeaderBiddingPlacement.class)).getAdUnitsList());
            } catch (Throwable unused) {
            }
        }
    }

    static AdRequest j(ResponsePayload responsePayload) {
        if (responsePayload == null) {
            return null;
        }
        final String strK = k(responsePayload);
        Logger.d("BidTokenManager", new ga.b() { // from class: io.bidmachine.m2
            @Override // ga.b
            public final Object get() {
                return r2.o(strK);
            }
        });
        if (TextUtils.isEmpty(strK)) {
            return null;
        }
        BidToken bidTokenV = v(strK);
        if (bidTokenV != null) {
            return bidTokenV.getAdRequest();
        }
        Logger.d("BidTokenManager", new ga.b() { // from class: io.bidmachine.n2
            @Override // ga.b
            public final Object get() {
                return r2.p(strK);
            }
        });
        return null;
    }

    private static String k(ResponsePayload responsePayload) {
        try {
            Value value = responsePayload.getResponseCache().getResponse().getExt().getFieldsMap().get("tokenHashValue");
            if (value == null) {
                return null;
            }
            return value.getStringValue();
        } catch (Throwable unused) {
            return null;
        }
    }

    static TokenConfiguration l(AdFormat adFormat) {
        if (adFormat == null) {
            return null;
        }
        return (TokenConfiguration) f63531b.get(adFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Placement.Builder builder, String str) {
        builder.setPlacementId(StringValue.of(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Placement.Builder builder, CustomParams customParams) {
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        customParams.fillStructBuilder(builderNewBuilder);
        if (builderNewBuilder.getFieldsCount() > 0) {
            builder.setCustomData(builderNewBuilder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String o(String str) {
        return String.format("BidTokenId from bidPayload - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String p(String str) {
        return String.format("BidToken is null by bidTokenId - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String q(BidToken bidToken) {
        return String.format("BidTokenId - %s", bidToken.getId());
    }

    private static AdRequest r(AdPlacementConfig adPlacementConfig) {
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        b9.n cVar = adFormat instanceof AdFormat.Banner ? new d.c(adPlacementConfig) : adFormat instanceof AdFormat.Interstitial ? new d.b(adPlacementConfig) : adFormat instanceof AdFormat.Rewarded ? new d.b(adPlacementConfig) : adFormat instanceof AdFormat.Native ? new p.b(adPlacementConfig) : null;
        if (cVar == null) {
            return null;
        }
        return cVar.build();
    }

    private static TokenConfiguration s(AdFormat adFormat) {
        TokenConfiguration tokenConfigurationL = l(adFormat);
        return tokenConfigurationL == null ? TokenConfiguration.newBuilder().setExpirationTime(300).build() : tokenConfigurationL;
    }

    private static void t(Context context, RequestTokenPayload.Builder builder, AdPlacementConfig adPlacementConfig) {
        try {
            AdRequest adRequestR = r(adPlacementConfig);
            if (adRequestR == null) {
                return;
            }
            NetworkRegistry.registerAndInitializeCoreNetworks(context);
            TokenConfiguration tokenConfigurationS = s(adPlacementConfig.getAdFormat());
            HeaderBiddingPlacement.Builder builderNewBuilder = HeaderBiddingPlacement.newBuilder();
            for (Message.Builder builder2 : adRequestR.collectPlacementFormats(context, tokenConfigurationS.getAdNetworksList(), null)) {
                if (builder2 instanceof Placement.DisplayPlacement.Builder) {
                    i(builderNewBuilder, ((Placement.DisplayPlacement.Builder) builder2).getExtProtoList());
                } else if (builder2 instanceof Placement.VideoPlacement.Builder) {
                    i(builderNewBuilder, ((Placement.VideoPlacement.Builder) builder2).getExtProtoList());
                }
            }
            if (builderNewBuilder.getAdUnitsList().isEmpty()) {
                return;
            }
            final BidToken bidToken = new BidToken(adRequestR, tokenConfigurationS.getExpirationTime(), new b());
            z(bidToken);
            builder.getPlacementBuilder().setHbPlacement(builderNewBuilder);
            builder.setTokenHashValue(bidToken.getId());
            Logger.d("BidTokenManager", new ga.b() { // from class: io.bidmachine.q2
                @Override // ga.b
                public final Object get() {
                    return r2.q(bidToken);
                }
            });
        } catch (Throwable unused) {
            v(builder.getTokenHashValue());
        }
    }

    static BidToken u(BidToken bidToken) {
        return v(bidToken.getId());
    }

    static BidToken v(String str) {
        BidToken bidToken = (BidToken) f63532c.remove(str);
        if (bidToken != null) {
            bidToken.stopExpiration();
        }
        return bidToken;
    }

    private static void w(AdsType adsType, BMError bMError) {
        A(adsType, bMError);
    }

    private static void x(AdsType adsType) {
        A(adsType, null);
    }

    static void y(List list) {
        f63531b.clear();
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TokenConfiguration tokenConfiguration = (TokenConfiguration) it.next();
            AdFormat adFormatByRemoteName = AdFormat.byRemoteName(tokenConfiguration.getType());
            if (adFormatByRemoteName != null) {
                f63531b.put(adFormatByRemoteName, tokenConfiguration);
            }
        }
    }

    static void z(BidToken bidToken) {
        f63532c.put(bidToken.getId(), bidToken);
        bidToken.startExpiration();
    }
}

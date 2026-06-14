package com.moloco.sdk.internal.services.bidtoken;

import androidx.media3.common.PlaybackException;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.moloco.sdk.BidToken;
import com.moloco.sdk.internal.services.E;
import com.moloco.sdk.internal.services.H;
import com.moloco.sdk.internal.services.a;
import com.moloco.sdk.internal.services.c;
import com.moloco.sdk.internal.services.j0;
import java.util.Date;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f49243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.j f49244c;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f49246b;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.f49039a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.f49040b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.f49041c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49245a = iArr;
            int[] iArr2 = new int[com.moloco.sdk.internal.services.z.values().length];
            try {
                iArr2[com.moloco.sdk.internal.services.z.f49494a.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.moloco.sdk.internal.services.z.f49495b.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.moloco.sdk.internal.services.z.f49496c.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f49246b = iArr2;
        }
    }

    public t(@NotNull j0 deviceInfoService, @NotNull com.moloco.sdk.internal.services.j screenInfoService) {
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(screenInfoService, "screenInfoService");
        this.f49243b = deviceInfoService;
        this.f49244c = screenInfoService;
    }

    public final long a(long j10) {
        return j10 * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.s
    @NotNull
    public BidToken.ClientBidTokenComponents b(@NotNull byte[] payload) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        BidToken.ClientBidTokenComponents from = BidToken.ClientBidTokenComponents.parseFrom(payload);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.s
    @NotNull
    public byte[] a(@NotNull byte[] bidTokenComponents, @NotNull byte[] secret) {
        Intrinsics.checkNotNullParameter(bidTokenComponents, "bidTokenComponents");
        Intrinsics.checkNotNullParameter(secret, "secret");
        BidToken.ClientBidToken.a aVarNewBuilder = BidToken.ClientBidToken.newBuilder();
        aVarNewBuilder.setEs(ByteString.copyFrom(secret));
        aVarNewBuilder.setPayload(ByteString.copyFrom(bidTokenComponents));
        byte[] byteArray = ((BidToken.ClientBidToken) aVarNewBuilder.build()).toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.s
    @NotNull
    public BidToken.ClientBidTokenComponents a(@NotNull com.moloco.sdk.internal.services.bidtoken.providers.k clientSignals, @NotNull f bidTokenConfig) {
        BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus batteryStatus;
        BidToken.ClientBidTokenComponents.NetworkInfo.ConnectionType connectionType;
        Intrinsics.checkNotNullParameter(clientSignals, "clientSignals");
        Intrinsics.checkNotNullParameter(bidTokenConfig, "bidTokenConfig");
        com.moloco.sdk.internal.services.x xVarB = this.f49243b.b();
        E eA = this.f49244c.a();
        BidToken.ClientBidTokenComponents.e eVarNewBuilder = BidToken.ClientBidTokenComponents.newBuilder();
        BidToken.ClientBidTokenComponents.SdkInfo.a aVarNewBuilder = BidToken.ClientBidTokenComponents.SdkInfo.newBuilder();
        aVarNewBuilder.setInitialized(clientSignals.v());
        eVarNewBuilder.setInfo((BidToken.ClientBidTokenComponents.SdkInfo) aVarNewBuilder.build());
        BidToken.ClientBidTokenComponents.MemoryInfo.a aVarNewBuilder2 = BidToken.ClientBidTokenComponents.MemoryInfo.newBuilder();
        Boolean boolD = clientSignals.s().d();
        if (boolD != null) {
            aVarNewBuilder2.setLowMem(boolD.booleanValue());
        }
        Long lE = clientSignals.s().e();
        if (lE != null) {
            aVarNewBuilder2.setLowMemThresholdBytes(lE.longValue());
        }
        Long lF = clientSignals.s().f();
        if (lF != null) {
            aVarNewBuilder2.setTotalMemBytes(lF.longValue());
        }
        eVarNewBuilder.setMemoryInfo((BidToken.ClientBidTokenComponents.MemoryInfo) aVarNewBuilder2.build());
        BidToken.ClientBidTokenComponents.DirInfo.a aVarNewBuilder3 = BidToken.ClientBidTokenComponents.DirInfo.newBuilder();
        Long lB = clientSignals.n().b();
        if (lB != null) {
            aVarNewBuilder3.setDsizeBytes(lB.longValue());
        }
        eVarNewBuilder.setDirInfo((BidToken.ClientBidTokenComponents.DirInfo) aVarNewBuilder3.build());
        BidToken.ClientBidTokenComponents.NetworkInfo.a aVarNewBuilder4 = BidToken.ClientBidTokenComponents.NetworkInfo.newBuilder();
        if (clientSignals.t().e() != null) {
            aVarNewBuilder4.setMcc(clientSignals.t().e().intValue());
        }
        Integer numF = clientSignals.t().f();
        if (numF != null) {
            aVarNewBuilder4.setMnc(numF.intValue());
        }
        Boolean boolG = clientSignals.t().g();
        if (boolG != null) {
            aVarNewBuilder4.setRestricted(boolG.booleanValue());
        }
        com.moloco.sdk.internal.services.a aVarH = clientSignals.t().h();
        if (aVarH != null) {
            if (aVarH instanceof a.C0615a) {
                connectionType = BidToken.ClientBidTokenComponents.NetworkInfo.ConnectionType.CELLULAR;
            } else if (Intrinsics.areEqual(aVarH, a.b.f49049a)) {
                connectionType = BidToken.ClientBidTokenComponents.NetworkInfo.ConnectionType.NO_NETWORK;
            } else {
                if (!Intrinsics.areEqual(aVarH, a.c.f49050a)) {
                    throw new NoWhenBranchMatchedException();
                }
                connectionType = BidToken.ClientBidTokenComponents.NetworkInfo.ConnectionType.WIFI;
            }
            aVarNewBuilder4.setType(connectionType);
        }
        eVarNewBuilder.setNetworkInfo((BidToken.ClientBidTokenComponents.NetworkInfo) aVarNewBuilder4.build());
        BidToken.ClientBidTokenComponents.BatteryInfo.a aVarNewBuilder5 = BidToken.ClientBidTokenComponents.BatteryInfo.newBuilder();
        Integer numE = clientSignals.p().e();
        if (numE != null) {
            aVarNewBuilder5.setMaxBatteryLevel(numE.intValue());
        }
        Integer numD = clientSignals.p().d();
        if (numD != null) {
            int iIntValue = numD.intValue();
            if (iIntValue == 2) {
                batteryStatus = BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus.CHARGING;
            } else if (iIntValue == 3) {
                batteryStatus = BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus.DISCHARGING;
            } else if (iIntValue == 4) {
                batteryStatus = BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus.NOT_CHARGING;
            } else if (iIntValue != 5) {
                batteryStatus = BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus.UNKNOWN;
            } else {
                batteryStatus = BidToken.ClientBidTokenComponents.BatteryInfo.BatteryStatus.FULL;
            }
            aVarNewBuilder5.setBatteryStatus(batteryStatus);
        }
        Boolean boolF = clientSignals.p().f();
        if (boolF != null) {
            aVarNewBuilder5.setLowPowMode(boolF.booleanValue());
        }
        eVarNewBuilder.setBatteryInfo((BidToken.ClientBidTokenComponents.BatteryInfo) aVarNewBuilder5.build());
        BidToken.ClientBidTokenComponents.AdvertisingInfo.a aVarNewBuilder6 = BidToken.ClientBidTokenComponents.AdvertisingInfo.newBuilder();
        com.moloco.sdk.internal.services.c cVarM = clientSignals.m();
        if (cVarM instanceof c.a) {
            aVarNewBuilder6.setDnt(false);
            aVarNewBuilder6.setId(((c.a) cVarM).b());
        } else if (Intrinsics.areEqual(cVarM, c.b.f49291a)) {
            aVarNewBuilder6.setDnt(true);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        eVarNewBuilder.setAdInfo((BidToken.ClientBidTokenComponents.AdvertisingInfo) aVarNewBuilder6.build());
        BidToken.ClientBidTokenComponents.Privacy.a aVarNewBuilder7 = BidToken.ClientBidTokenComponents.Privacy.newBuilder();
        Boolean boolIsAgeRestrictedUser = clientSignals.u().isAgeRestrictedUser();
        if (boolIsAgeRestrictedUser != null) {
            aVarNewBuilder7.setCoppa(boolIsAgeRestrictedUser.booleanValue());
        }
        Boolean boolIsUserConsent = clientSignals.u().isUserConsent();
        if (boolIsUserConsent != null) {
            aVarNewBuilder7.setGdpr(boolIsUserConsent.booleanValue());
        }
        Boolean boolIsDoNotSell = clientSignals.u().isDoNotSell();
        if (boolIsDoNotSell != null) {
            aVarNewBuilder7.setCcpa(boolIsDoNotSell.booleanValue());
        }
        String tCFConsent = clientSignals.u().getTCFConsent();
        if (tCFConsent != null) {
            aVarNewBuilder7.setTcfConsentString(tCFConsent);
        }
        aVarNewBuilder7.setUsPrivacy(clientSignals.u().getUsPrivacy());
        eVarNewBuilder.setPrivacy((BidToken.ClientBidTokenComponents.Privacy) aVarNewBuilder7.build());
        BidToken.ClientBidTokenComponents.Device.a aVarNewBuilder8 = BidToken.ClientBidTokenComponents.Device.newBuilder();
        aVarNewBuilder8.setLanguage(xVarB.s());
        aVarNewBuilder8.setOsv(xVarB.x());
        aVarNewBuilder8.setMake(xVarB.t());
        aVarNewBuilder8.setModel(xVarB.v());
        aVarNewBuilder8.setHwv(xVarB.r());
        aVarNewBuilder8.setCarrier(xVarB.u());
        aVarNewBuilder8.setDevicetype(xVarB.z() ? 5 : 1);
        aVarNewBuilder8.setJs(1);
        BidToken.ClientBidTokenComponents.Geo.a aVarNewBuilder9 = BidToken.ClientBidTokenComponents.Geo.newBuilder();
        aVarNewBuilder9.setUtcoffset(TimeZone.getDefault().getOffset(new Date().getTime()) / 60000);
        aVarNewBuilder8.setGeo((BidToken.ClientBidTokenComponents.Geo) aVarNewBuilder9.build());
        aVarNewBuilder8.setW(eA.n());
        aVarNewBuilder8.setH(eA.l());
        aVarNewBuilder8.setPxratio(eA.i());
        aVarNewBuilder8.setPpi(eA.j());
        aVarNewBuilder8.setOs(xVarB.w());
        if (bidTokenConfig.b()) {
            aVarNewBuilder8.setDbt(a(xVarB.p()));
        }
        H hF = clientSignals.q().f();
        if (hF != null) {
            aVarNewBuilder8.setOrtn(a(hF));
        }
        Boolean boolA = this.f49243b.a();
        if (boolA != null) {
            aVarNewBuilder8.setHasGy(boolA.booleanValue());
        }
        String strD = clientSignals.q().d();
        if (strD != null) {
            aVarNewBuilder8.setKbLoc(strD);
        }
        String strE = clientSignals.q().e();
        if (strE != null) {
            aVarNewBuilder8.setLocale(strE);
        }
        aVarNewBuilder8.setXdpi(eA.o());
        aVarNewBuilder8.setYdpi(eA.p());
        aVarNewBuilder8.setHardware(xVarB.q());
        aVarNewBuilder8.setBrand(xVarB.o());
        eVarNewBuilder.setDevice((BidToken.ClientBidTokenComponents.Device) aVarNewBuilder8.build());
        BidToken.ClientBidTokenComponents.AudioInfo.a aVarNewBuilder10 = BidToken.ClientBidTokenComponents.AudioInfo.newBuilder();
        com.moloco.sdk.internal.services.z zVarD = clientSignals.o().d();
        if (zVarD != null) {
            aVarNewBuilder10.setMuteSwitch(a(zVarD));
        }
        Integer numC = clientSignals.o().c();
        if (numC != null) {
            aVarNewBuilder10.setVol(numC.intValue());
        }
        eVarNewBuilder.setAudioInfo((BidToken.ClientBidTokenComponents.AudioInfo) aVarNewBuilder10.build());
        BidToken.ClientBidTokenComponents.AccessibilityInfo.a aVarNewBuilder11 = BidToken.ClientBidTokenComponents.AccessibilityInfo.newBuilder();
        Float fG = clientSignals.l().g();
        if (fG != null) {
            aVarNewBuilder11.setFontScale(fG.floatValue());
        }
        Boolean boolF2 = clientSignals.l().f();
        if (boolF2 != null) {
            aVarNewBuilder11.setAccessibilityLargePointerIcon(boolF2.booleanValue());
        }
        Boolean boolE = clientSignals.l().e();
        if (boolE != null) {
            aVarNewBuilder11.setAccessibilityCaptioningEnabled(boolE.booleanValue());
        }
        Boolean boolH = clientSignals.l().h();
        if (boolH != null) {
            aVarNewBuilder11.setReduceBrightColorsActivated(boolH.booleanValue());
        }
        eVarNewBuilder.setAccessibilityInfo((BidToken.ClientBidTokenComponents.AccessibilityInfo) aVarNewBuilder11.build());
        if (clientSignals.r().q()) {
            BidToken.ClientBidTokenComponents.ImpLvlRevData.a aVarNewBuilder12 = BidToken.ClientBidTokenComponents.ImpLvlRevData.newBuilder();
            aVarNewBuilder12.setSessionId(clientSignals.r().o());
            aVarNewBuilder12.setLastImpTs(clientSignals.r().k());
            aVarNewBuilder12.setSessionStartTs(clientSignals.r().p());
            BidToken.ClientBidTokenComponents.ImpLvlRevData.ImpCounts.a aVarNewBuilder13 = BidToken.ClientBidTokenComponents.ImpLvlRevData.ImpCounts.newBuilder();
            aVarNewBuilder13.setBanner(clientSignals.r().i());
            aVarNewBuilder13.setMrec(clientSignals.r().l());
            aVarNewBuilder13.setNative(clientSignals.r().m());
            aVarNewBuilder13.setInterstitial(clientSignals.r().j());
            aVarNewBuilder13.setRewarded(clientSignals.r().n());
            aVarNewBuilder12.setImpCounts((BidToken.ClientBidTokenComponents.ImpLvlRevData.ImpCounts) aVarNewBuilder13.build());
            eVarNewBuilder.setImpLvlRevData((BidToken.ClientBidTokenComponents.ImpLvlRevData) aVarNewBuilder12.build());
        }
        GeneratedMessageLite generatedMessageLiteBuild = eVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return (BidToken.ClientBidTokenComponents) generatedMessageLiteBuild;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.s
    @NotNull
    public BidToken.ClientBidToken a(@NotNull byte[] payload) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        BidToken.ClientBidToken from = BidToken.ClientBidToken.parseFrom(payload);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    public final BidToken.ClientBidTokenComponents.Device.Orientation a(H h10) {
        int i10 = a.f49245a[h10.ordinal()];
        if (i10 == 1) {
            return BidToken.ClientBidTokenComponents.Device.Orientation.UNKNOWN;
        }
        if (i10 == 2) {
            return BidToken.ClientBidTokenComponents.Device.Orientation.PORTRAIT;
        }
        if (i10 == 3) {
            return BidToken.ClientBidTokenComponents.Device.Orientation.LANDSCAPE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final BidToken.ClientBidTokenComponents.AudioInfo.MuteSwitchState a(com.moloco.sdk.internal.services.z zVar) {
        int i10 = a.f49246b[zVar.ordinal()];
        if (i10 == 1) {
            return BidToken.ClientBidTokenComponents.AudioInfo.MuteSwitchState.SILENT;
        }
        if (i10 == 2) {
            return BidToken.ClientBidTokenComponents.AudioInfo.MuteSwitchState.VIBRATE;
        }
        if (i10 == 3) {
            return BidToken.ClientBidTokenComponents.AudioInfo.MuteSwitchState.NORMAL;
        }
        throw new NoWhenBranchMatchedException();
    }
}

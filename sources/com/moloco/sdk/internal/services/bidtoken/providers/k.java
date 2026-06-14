package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MolocoPrivacy.PrivacySettings f49169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f49170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f49171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f49172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f49173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.c f49174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f49175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f49176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f49177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f49178k;

    public k(boolean z10, @NotNull MolocoPrivacy.PrivacySettings privacySettings, @NotNull r memoryInfo, @NotNull d appDirInfo, @NotNull t networkInfoSignal, @NotNull h batteryInfoSignal, @NotNull com.moloco.sdk.internal.services.c adDataSignal, @NotNull n deviceSignal, @NotNull f audioSignal, @NotNull a accessibilitySignal, @NotNull p ilrdSignal) {
        Intrinsics.checkNotNullParameter(privacySettings, "privacySettings");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Intrinsics.checkNotNullParameter(appDirInfo, "appDirInfo");
        Intrinsics.checkNotNullParameter(networkInfoSignal, "networkInfoSignal");
        Intrinsics.checkNotNullParameter(batteryInfoSignal, "batteryInfoSignal");
        Intrinsics.checkNotNullParameter(adDataSignal, "adDataSignal");
        Intrinsics.checkNotNullParameter(deviceSignal, "deviceSignal");
        Intrinsics.checkNotNullParameter(audioSignal, "audioSignal");
        Intrinsics.checkNotNullParameter(accessibilitySignal, "accessibilitySignal");
        Intrinsics.checkNotNullParameter(ilrdSignal, "ilrdSignal");
        this.f49168a = z10;
        this.f49169b = privacySettings;
        this.f49170c = memoryInfo;
        this.f49171d = appDirInfo;
        this.f49172e = networkInfoSignal;
        this.f49173f = batteryInfoSignal;
        this.f49174g = adDataSignal;
        this.f49175h = deviceSignal;
        this.f49176i = audioSignal;
        this.f49177j = accessibilitySignal;
        this.f49178k = ilrdSignal;
    }

    public final boolean a() {
        return this.f49168a;
    }

    @NotNull
    public final a b() {
        return this.f49177j;
    }

    @NotNull
    public final p c() {
        return this.f49178k;
    }

    @NotNull
    public final MolocoPrivacy.PrivacySettings d() {
        return this.f49169b;
    }

    @NotNull
    public final r e() {
        return this.f49170c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f49168a == kVar.f49168a && Intrinsics.areEqual(this.f49169b, kVar.f49169b) && Intrinsics.areEqual(this.f49170c, kVar.f49170c) && Intrinsics.areEqual(this.f49171d, kVar.f49171d) && Intrinsics.areEqual(this.f49172e, kVar.f49172e) && Intrinsics.areEqual(this.f49173f, kVar.f49173f) && Intrinsics.areEqual(this.f49174g, kVar.f49174g) && Intrinsics.areEqual(this.f49175h, kVar.f49175h) && Intrinsics.areEqual(this.f49176i, kVar.f49176i) && Intrinsics.areEqual(this.f49177j, kVar.f49177j) && Intrinsics.areEqual(this.f49178k, kVar.f49178k);
    }

    @NotNull
    public final d f() {
        return this.f49171d;
    }

    @NotNull
    public final t g() {
        return this.f49172e;
    }

    @NotNull
    public final h h() {
        return this.f49173f;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.f49168a) * 31) + this.f49169b.hashCode()) * 31) + this.f49170c.hashCode()) * 31) + this.f49171d.hashCode()) * 31) + this.f49172e.hashCode()) * 31) + this.f49173f.hashCode()) * 31) + this.f49174g.hashCode()) * 31) + this.f49175h.hashCode()) * 31) + this.f49176i.hashCode()) * 31) + this.f49177j.hashCode()) * 31) + this.f49178k.hashCode();
    }

    @NotNull
    public final com.moloco.sdk.internal.services.c i() {
        return this.f49174g;
    }

    @NotNull
    public final n j() {
        return this.f49175h;
    }

    @NotNull
    public final f k() {
        return this.f49176i;
    }

    @NotNull
    public final a l() {
        return this.f49177j;
    }

    @NotNull
    public final com.moloco.sdk.internal.services.c m() {
        return this.f49174g;
    }

    @NotNull
    public final d n() {
        return this.f49171d;
    }

    @NotNull
    public final f o() {
        return this.f49176i;
    }

    @NotNull
    public final h p() {
        return this.f49173f;
    }

    @NotNull
    public final n q() {
        return this.f49175h;
    }

    @NotNull
    public final p r() {
        return this.f49178k;
    }

    @NotNull
    public final r s() {
        return this.f49170c;
    }

    @NotNull
    public final t t() {
        return this.f49172e;
    }

    @NotNull
    public String toString() {
        return "ClientSignals(sdkInitialized=" + this.f49168a + ", privacySettings=" + this.f49169b + ", memoryInfo=" + this.f49170c + ", appDirInfo=" + this.f49171d + ", networkInfoSignal=" + this.f49172e + ", batteryInfoSignal=" + this.f49173f + ", adDataSignal=" + this.f49174g + ", deviceSignal=" + this.f49175h + ", audioSignal=" + this.f49176i + ", accessibilitySignal=" + this.f49177j + ", ilrdSignal=" + this.f49178k + ')';
    }

    @NotNull
    public final MolocoPrivacy.PrivacySettings u() {
        return this.f49169b;
    }

    public final boolean v() {
        return this.f49168a;
    }

    @NotNull
    public final k a(boolean z10, @NotNull MolocoPrivacy.PrivacySettings privacySettings, @NotNull r memoryInfo, @NotNull d appDirInfo, @NotNull t networkInfoSignal, @NotNull h batteryInfoSignal, @NotNull com.moloco.sdk.internal.services.c adDataSignal, @NotNull n deviceSignal, @NotNull f audioSignal, @NotNull a accessibilitySignal, @NotNull p ilrdSignal) {
        Intrinsics.checkNotNullParameter(privacySettings, "privacySettings");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Intrinsics.checkNotNullParameter(appDirInfo, "appDirInfo");
        Intrinsics.checkNotNullParameter(networkInfoSignal, "networkInfoSignal");
        Intrinsics.checkNotNullParameter(batteryInfoSignal, "batteryInfoSignal");
        Intrinsics.checkNotNullParameter(adDataSignal, "adDataSignal");
        Intrinsics.checkNotNullParameter(deviceSignal, "deviceSignal");
        Intrinsics.checkNotNullParameter(audioSignal, "audioSignal");
        Intrinsics.checkNotNullParameter(accessibilitySignal, "accessibilitySignal");
        Intrinsics.checkNotNullParameter(ilrdSignal, "ilrdSignal");
        return new k(z10, privacySettings, memoryInfo, appDirInfo, networkInfoSignal, batteryInfoSignal, adDataSignal, deviceSignal, audioSignal, accessibilitySignal, ilrdSignal);
    }
}

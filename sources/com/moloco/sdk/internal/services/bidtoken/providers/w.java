package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.bidtoken.y;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f49219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MolocoPrivacy.PrivacySettings f49221d;

    public w(@NotNull y privacyProvider) {
        Intrinsics.checkNotNullParameter(privacyProvider, "privacyProvider");
        this.f49219b = privacyProvider;
        this.f49220c = "PrivacyStateSignalProvider";
        this.f49221d = privacyProvider.getPrivacy();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public void a() {
        this.f49221d = this.f49219b.getPrivacy();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public boolean b() {
        boolean zAreEqual = Intrinsics.areEqual(this.f49221d, this.f49219b.getPrivacy());
        boolean z10 = !zAreEqual;
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49220c, !zAreEqual ? "[CBT] privacy updated" : "[CBT] privacy didn't change", false, 4, null);
        return z10;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    public String c() {
        return this.f49220c;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MolocoPrivacy.PrivacySettings d() {
        return this.f49221d;
    }
}

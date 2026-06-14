package io.odeeo.internal.e1;

import android.content.res.Resources;
import android.text.TextUtils;
import com.iab.omid.library.odeeoio.adsession.AdEvents;
import com.iab.omid.library.odeeoio.adsession.AdSession;
import com.iab.omid.library.odeeoio.adsession.AdSessionConfiguration;
import com.iab.omid.library.odeeoio.adsession.AdSessionContext;
import com.iab.omid.library.odeeoio.adsession.CreativeType;
import com.iab.omid.library.odeeoio.adsession.ImpressionType;
import com.iab.omid.library.odeeoio.adsession.Owner;
import com.iab.omid.library.odeeoio.adsession.Partner;
import com.iab.omid.library.odeeoio.adsession.VerificationScriptResource;
import com.iab.omid.library.odeeoio.adsession.media.InteractionType;
import com.iab.omid.library.odeeoio.adsession.media.MediaEvents;
import com.iab.omid.library.odeeoio.adsession.media.VastProperties;
import io.odeeo.internal.k2.w;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.R;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AdSession f71599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AdSessionContext f71600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public AdSessionConfiguration f71601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public AdEvents f71602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public MediaEvents f71603f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Partner f71598a = Partner.createPartner("odeeoio", OdeeoSDK.SDK_VERSION);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public String f71604g = "";

    public final AdSessionContext a(List<VerificationScriptResource> list) {
        try {
            return AdSessionContext.createNativeAdSessionContext(this.f71598a, this.f71604g, list, null, null);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "Unable to create AdSessionContext.");
            return null;
        }
    }

    @Override // io.odeeo.internal.e1.b
    public void adUserInteractionClickEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Ad user interaction click event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.adUserInteraction(InteractionType.CLICK);
    }

    public final AdSession b() {
        try {
            return AdSession.createAdSession(this.f71601d, this.f71600c);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "Unable to create AdSession.");
            return null;
        }
    }

    @Override // io.odeeo.internal.e1.b
    public void bufferFinishMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Buffer finish media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.bufferFinish();
    }

    @Override // io.odeeo.internal.e1.b
    public void bufferStartMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Buffer start media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.bufferStart();
    }

    public final AdSessionConfiguration c() {
        try {
            CreativeType creativeType = CreativeType.AUDIO;
            ImpressionType impressionType = ImpressionType.AUDIBLE;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "Unable to create AdSessionConfiguration.");
            return null;
        }
    }

    @Override // io.odeeo.internal.e1.b
    public void completeMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Complete media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.complete();
    }

    public final MediaEvents d() {
        try {
            return MediaEvents.createMediaEvents(this.f71599b);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "Unable to create MediaEvents.");
            return null;
        }
    }

    @Override // io.odeeo.internal.e1.b
    public void finish() {
        io.odeeo.internal.w1.b.f76269a.d("Finishing ad session...");
        AdSession adSession = this.f71599b;
        if (adSession == null) {
            return;
        }
        adSession.finish();
    }

    @Override // io.odeeo.internal.e1.b
    public void firstQuartileMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("First quartile media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.firstQuartile();
    }

    @NotNull
    public final List<VerificationScriptResource> getVerificationResources$odeeoSdk_release(@NotNull List<io.odeeo.internal.z1.a> verifications) {
        Intrinsics.checkNotNullParameter(verifications, "verifications");
        ArrayList arrayList = new ArrayList();
        for (io.odeeo.internal.z1.a aVar : verifications) {
            String vendor = aVar.getVendor();
            io.odeeo.internal.z1.b javascriptResource = aVar.getJavascriptResource();
            VerificationScriptResource verificationScriptResource = VerificationScriptResource.createVerificationScriptResourceWithParameters(vendor, new URL(javascriptResource.getUri()), aVar.getVerificationParameters());
            Intrinsics.checkNotNullExpressionValue(verificationScriptResource, "verificationScriptResource");
            arrayList.add(verificationScriptResource);
        }
        return arrayList;
    }

    @Override // io.odeeo.internal.e1.b
    public void impressionOccurred() {
        io.odeeo.internal.w1.b.f76269a.d("Impression occurred event.");
        AdEvents adEvents = this.f71602e;
        if (adEvents == null) {
            return;
        }
        adEvents.impressionOccurred();
    }

    @Override // io.odeeo.internal.e1.b
    public void initialize(@NotNull Resources resources, @NotNull List<io.odeeo.internal.z1.a> verifications) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(verifications, "verifications");
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("Initializing OmSdkAdSessionController...");
        InputStream inputStreamOpenRawResource = resources.openRawResource(R.raw.omsdk);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "resources.openRawResource(R.raw.omsdk)");
        this.f71604g = w.f72924a.getResponse(inputStreamOpenRawResource);
        this.f71600c = a(getVerificationResources$odeeoSdk_release(verifications));
        this.f71601d = c();
        this.f71599b = b();
        this.f71602e = a();
        this.f71603f = d();
        bVar.d("OmSdkAdSessionController initialized.");
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isAdEventsInitialized() {
        return this.f71602e != null;
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isAdSessionConfigurationInitialized() {
        return this.f71601d != null;
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isAdSessionContextInitialized() {
        return this.f71600c != null;
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isAdSessionInitialized() {
        return this.f71599b != null;
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isMediaEventsInitialized() {
        return this.f71603f != null;
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isOmidJSEmpty() {
        return TextUtils.isEmpty(this.f71604g);
    }

    @Override // io.odeeo.internal.e1.b
    public boolean isPartnerCreated() {
        return this.f71598a != null;
    }

    @Override // io.odeeo.internal.e1.b
    public void loadedEvent(@NotNull VastProperties vProps) {
        Intrinsics.checkNotNullParameter(vProps, "vProps");
        io.odeeo.internal.w1.b.f76269a.d("Loaded event with properties.");
        AdEvents adEvents = this.f71602e;
        if (adEvents == null) {
            return;
        }
        adEvents.loaded(vProps);
    }

    @Override // io.odeeo.internal.e1.b
    public void midpointMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Midpoint media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.midpoint();
    }

    @Override // io.odeeo.internal.e1.b
    public void pauseMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Pause media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.pause();
    }

    @Override // io.odeeo.internal.e1.b
    public void resumeMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Resume media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.resume();
    }

    @Override // io.odeeo.internal.e1.b
    public void skippedMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Skipped media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.skipped();
    }

    @Override // io.odeeo.internal.e1.b
    public void start() {
        io.odeeo.internal.w1.b.f76269a.d("Starting ad session...");
        AdSession adSession = this.f71599b;
        if (adSession == null) {
            return;
        }
        adSession.start();
    }

    @Override // io.odeeo.internal.e1.b
    public void startMediaEvent(float f10, float f11) {
        io.odeeo.internal.w1.b.f76269a.d("Start media event with duration: " + f10 + " and silentMode: " + f11 + '.');
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.start(f10, f11);
    }

    @Override // io.odeeo.internal.e1.b
    public void thirdQuartileMediaEvent() {
        io.odeeo.internal.w1.b.f76269a.d("Third quartile media event.");
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.thirdQuartile();
    }

    @Override // io.odeeo.internal.e1.b
    public void volumeChangeMediaEvent(float f10) {
        io.odeeo.internal.w1.b.f76269a.d("Volume change media event to: " + f10 + '.');
        MediaEvents mediaEvents = this.f71603f;
        if (mediaEvents == null) {
            return;
        }
        mediaEvents.volumeChange(f10);
    }

    public final AdEvents a() {
        try {
            return AdEvents.createAdEvents(this.f71599b);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "Unable to create AdEvents.");
            return null;
        }
    }
}

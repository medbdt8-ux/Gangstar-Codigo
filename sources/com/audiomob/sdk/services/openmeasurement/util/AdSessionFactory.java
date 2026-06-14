package com.audiomob.sdk.services.openmeasurement.util;

import android.content.Context;
import android.view.View;
import com.audiomob.sdk.data.models.VerificationNode;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.services.openmeasurement.util.AdSessionFactory;
import com.iab.omid.library.audiomob.adsession.AdSession;
import com.iab.omid.library.audiomob.adsession.AdSessionConfiguration;
import com.iab.omid.library.audiomob.adsession.AdSessionContext;
import com.iab.omid.library.audiomob.adsession.CreativeType;
import com.iab.omid.library.audiomob.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.audiomob.adsession.ImpressionType;
import com.iab.omid.library.audiomob.adsession.Owner;
import com.iab.omid.library.audiomob.adsession.Partner;
import com.iab.omid.library.audiomob.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdSessionFactory {

    @NotNull
    public static final AdSessionFactory INSTANCE = new AdSessionFactory();

    private AdSessionFactory() {
    }

    private final void addFriendlyObstruction(AdSession adSession, View view, String str) {
        if (view != null) {
            adSession.addFriendlyObstruction(view, FriendlyObstructionPurpose.OTHER, str);
        }
    }

    private final List<VerificationScriptResource> getVerificationScriptResources(String str, String str2, String str3) throws Exception {
        return b0.listOf((str2 == null || str2.length() == 0) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(getURL(str)) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str3, getURL(str), str2));
    }

    private final void registerAdView(final View view, final AdSession adSession, IAMDebug iAMDebug) {
        if (view == null) {
            iAMDebug.log("Open Measurement can't find the activity's root view.");
            return;
        }
        try {
            if (view.getWidth() == 0 || view.getHeight() == 0) {
                view.post(new Runnable() { // from class: p.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdSessionFactory.registerAdView$lambda$1(view, adSession);
                    }
                });
            } else {
                adSession.registerAdView(view);
            }
        } catch (Exception e10) {
            iAMDebug.log("Failed to register view with OM SDK: " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerAdView$lambda$1(View view, AdSession adSession) {
        Intrinsics.checkNotNullParameter(adSession, "$adSession");
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        adSession.registerAdView(view);
    }

    @NotNull
    public final AdSession getNativeAdSession(@NotNull Context context, @Nullable String str, @NotNull List<VerificationNode> verificationNodes, @Nullable String str2, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, boolean z10, @NotNull IAMDebug amDebug, @Nullable View view7, @Nullable View view8) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verificationNodes, "verificationNodes");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        CreativeType creativeType = CreativeType.AUDIO;
        ImpressionType impressionType = ImpressionType.AUDIBLE;
        Owner owner = Owner.NATIVE;
        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        Partner partnerCreatePartner = Partner.createPartner("Audiomob", str2);
        ArrayList arrayList = new ArrayList();
        for (VerificationNode verificationNode : verificationNodes) {
            try {
                arrayList.addAll(getVerificationScriptResources(verificationNode.getResource(), verificationNode.getParameters(), verificationNode.getVendor()));
            } catch (Exception e10) {
                amDebug.log("Unable to instantiate session context: Failed to create verification resource for vendor. error: " + e10.getMessage());
            }
        }
        AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfigurationCreateAdSessionConfiguration, AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, JsSdkFactory.INSTANCE.getJsSdk(context, amDebug), arrayList, null, str));
        if (z10 && view != null) {
            Intrinsics.checkNotNull(adSessionCreateAdSession);
            addFriendlyObstruction(adSessionCreateAdSession, view2, "Banner skip button");
            addFriendlyObstruction(adSessionCreateAdSession, view3, "Banner countdown text");
            addFriendlyObstruction(adSessionCreateAdSession, view4, "Banner progress bar");
            addFriendlyObstruction(adSessionCreateAdSession, view5, "Banner report button");
            addFriendlyObstruction(adSessionCreateAdSession, view6, "Banner report info icon");
            addFriendlyObstruction(adSessionCreateAdSession, view7, "Mute button");
            addFriendlyObstruction(adSessionCreateAdSession, view8, "Unmute button");
            registerAdView(view, adSessionCreateAdSession, amDebug);
        }
        Intrinsics.checkNotNull(adSessionCreateAdSession);
        return adSessionCreateAdSession;
    }

    @NotNull
    public final URL getURL(@Nullable String str) throws Exception {
        return new URL(str);
    }
}

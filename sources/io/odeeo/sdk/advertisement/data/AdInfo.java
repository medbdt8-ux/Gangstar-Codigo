package io.odeeo.sdk.advertisement.data;

import io.odeeo.internal.z1.a;
import io.odeeo.internal.z1.c;
import io.odeeo.internal.z1.d;
import io.odeeo.sdk.AdUnitBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int HEIGHT = 50;
    public static final int WIDTH = 320;

    @Nullable
    private final d vast;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(l lVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String getAdm$odeeoSdk_release() {
        String adm;
        d dVar = this.vast;
        return (dVar == null || (adm = dVar.getAdm()) == null) ? "" : adm;
    }

    @Nullable
    public final String getCompanionHtml$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getCompanionHtmlResource();
    }

    @Nullable
    public final String getCompanionUrl$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getCompanionStaticResource();
    }

    @NotNull
    public final List<String> getEvent$odeeoSdk_release(@NotNull AdUnitBase.TrackEvent eventName) {
        ArrayList arrayList;
        List<c> trackingEvents;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        d dVar = this.vast;
        if (dVar == null || (trackingEvents = dVar.getTrackingEvents()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : trackingEvents) {
                if (Intrinsics.areEqual(((c) obj).getName(), eventName.getValue())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(b0.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((c) it.next()).getUri());
            }
        }
        return arrayList == null ? b0.emptyList() : arrayList;
    }

    @NotNull
    public final List<String> getImpressionTrackingUrls$odeeoSdk_release() {
        ArrayList arrayList;
        List<c> impressionTracking;
        d dVar = this.vast;
        if (dVar == null || (impressionTracking = dVar.getImpressionTracking()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(impressionTracking, 10));
            Iterator<T> it = impressionTracking.iterator();
            while (it.hasNext()) {
                arrayList2.add(((c) it.next()).getUri());
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? b0.emptyList() : arrayList;
    }

    public final float getMediaFileSpeed$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return 1.0f;
        }
        return dVar.getMediaFileSpeed();
    }

    @NotNull
    public final String getMimeType() {
        return "mp3";
    }

    @NotNull
    public final List<String> getOnClickTrackingEvents$odeeoSdk_release() {
        ArrayList arrayList;
        List<c> clickTracking;
        d dVar = this.vast;
        if (dVar == null || (clickTracking = dVar.getClickTracking()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(clickTracking, 10));
            Iterator<T> it = clickTracking.iterator();
            while (it.hasNext()) {
                arrayList2.add(((c) it.next()).getUri());
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? b0.emptyList() : arrayList;
    }

    @Nullable
    public final String getOnClickTroughEvent$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getClickThrough();
    }

    public final double getPricing$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return 0.0d;
        }
        return dVar.getCpm();
    }

    @Nullable
    public final String getRewardGrantedCallbackUrl() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getRewardGrantedCallbackUrl();
    }

    @Nullable
    public final String getRewardRejectedCallbackUrl() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getRewardRejectedCallbackUrl();
    }

    @NotNull
    public final String getTrackingEventPayload$odeeoSdk_release() {
        String payload;
        d dVar = this.vast;
        return (dVar == null || (payload = dVar.getPayload()) == null) ? "" : payload;
    }

    @NotNull
    public final String getUrl$odeeoSdk_release() {
        String mediaFile;
        d dVar = this.vast;
        return (dVar == null || (mediaFile = dVar.getMediaFile()) == null) ? "" : mediaFile;
    }

    @Nullable
    public final List<a> getVerifications$odeeoSdk_release() {
        d dVar = this.vast;
        if (dVar == null) {
            return null;
        }
        return dVar.getAdVerifications();
    }

    public final boolean getVisualiserEnabled$odeeoSdk_release() {
        return io.odeeo.internal.l2.c.f73155p.getVisualizerVisibility(this);
    }

    public final boolean isInitialized() {
        return this.vast != null;
    }

    public AdInfo(@Nullable d dVar) {
        this.vast = dVar;
    }

    public /* synthetic */ AdInfo(d dVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : dVar);
    }
}

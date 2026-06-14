package com.audiomob.sdk.services.openmeasurement;

import android.content.Context;
import android.view.View;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.data.models.VerificationNode;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.services.openmeasurement.util.AdSessionFactory;
import com.audiomob.sdk.services.openmeasurement.util.MeasurementSession;
import com.iab.omid.library.audiomob.Omid;
import com.iab.omid.library.audiomob.adsession.media.Position;
import com.iab.omid.library.audiomob.adsession.media.VastProperties;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class OpenMeasurementService {

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private String audiomobVersion;

    @NotNull
    private Context context;
    private boolean isStarted;

    @Nullable
    private MeasurementSession measurementSession;

    @NotNull
    private List<VerificationNode> verificationNodes;

    public OpenMeasurementService(@NotNull Context context, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.amDebug = amDebug;
        this.context = context;
        this.verificationNodes = new ArrayList();
    }

    private final void checkStarted() throws Exception {
        if (!this.isStarted) {
            throw new Exception("Not started.");
        }
        if (!Omid.isActive()) {
            throw new Exception("Omid is not active.");
        }
    }

    private final void executeRecordEvent(int i10) {
        try {
            TrackingEvent trackingEvent = (TrackingEvent) TrackingEvent.getEntries().get(i10);
            MeasurementSession measurementSession = this.measurementSession;
            if (measurementSession == null) {
                throw new Exception("No active measurement session.");
            }
            if (measurementSession != null) {
                measurementSession.recordEvent(trackingEvent);
            }
            this.amDebug.log("Open Measurement " + trackingEvent + " event recorded.");
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement failed to record event (" + i10 + "): " + e10.getMessage());
        }
    }

    private final void executeStart(String str) {
        try {
            if (this.isStarted) {
                throw new Exception("Already started.");
            }
            if (str == null) {
                throw new Exception("Version is null.");
            }
            if (str.length() == 0) {
                throw new Exception("Version is empty.");
            }
            this.audiomobVersion = str;
            Omid.activate(this.context);
            if (!Omid.isActive()) {
                throw new Exception("Omid didn't activate.");
            }
            this.isStarted = true;
            this.amDebug.log("Open Measurement started (SDK: " + str + ").");
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement failed to start: OM SDK failed to activate: " + e10.getMessage());
        }
    }

    private final void executeStartMeasurement(long j10, long j11, boolean z10, View view, long j12, View view2, View view3, View view4, View view5, View view6, boolean z11, View view7, View view8) {
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        try {
            checkStarted();
            if (j10 == 0) {
                throw new Exception("duration is invalid: 0.");
            }
            MeasurementSession measurementSession = new MeasurementSession(AdSessionFactory.INSTANCE.getNativeAdSession(this.context, null, this.verificationNodes, this.audiomobVersion, view, view2, view3, view4, view5, view6, z11, this.amDebug, view7, view8), j10, j12, this.amDebug);
            measurementSession.startAdSession();
            if (z10) {
                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(j11, true, Position.STANDALONE);
                Intrinsics.checkNotNull(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
            } else {
                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                Intrinsics.checkNotNull(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
            }
            measurementSession.adEventsLoaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
            this.measurementSession = measurementSession;
            this.amDebug.log("Open Measurement ad session started.");
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement failed to start measuring ad session: " + e10.getMessage());
        }
    }

    private final void executeStopMeasurement() {
        try {
            MeasurementSession measurementSession = this.measurementSession;
            if (measurementSession == null) {
                throw new Exception("No active measurement session.");
            }
            if (measurementSession != null) {
                measurementSession.finishAdSession();
            }
            this.verificationNodes.clear();
            this.amDebug.log("Open Measurement ad session finished.");
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement failed to finish ad session: " + e10.getMessage());
        }
    }

    public final boolean recordEvent(int i10) {
        try {
            executeRecordEvent(i10);
            return true;
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement record event runnable failed: " + e10.getMessage());
            return false;
        }
    }

    public final void registerVerificationNode(@NotNull String vendor, @NotNull String resource, @Nullable String str) throws Exception {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(resource, "resource");
        try {
            if (!this.isStarted) {
                this.amDebug.log("OMIDAudiomobSDK is not activated.");
            }
            this.verificationNodes.add(new VerificationNode(vendor, resource, str));
        } catch (Exception e10) {
            this.amDebug.log("Failed to register verification node: " + e10);
            throw new Exception("OM SDK failed to activate: " + e10.getMessage());
        }
    }

    public final boolean start(@Nullable String str) {
        try {
            if (this.isStarted) {
                return true;
            }
            executeStart(str);
            return true;
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement start runnable failed: " + e10.getMessage());
            return false;
        }
    }

    public final boolean startMeasurement(long j10, long j11, boolean z10, @Nullable View view, long j12, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, boolean z11, @Nullable View view7, @Nullable View view8) {
        try {
            checkStarted();
            executeStartMeasurement(j10, j11, z10, view, j12, view2, view3, view4, view5, view6, z11, view7, view8);
            return true;
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement start measurement runnable failed: " + e10.getMessage());
            return false;
        }
    }

    public final boolean stopMeasurement() {
        try {
            executeStopMeasurement();
            return true;
        } catch (Exception e10) {
            this.amDebug.log("Open Measurement stop measurement runnable failed: " + e10.getMessage());
            return false;
        }
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.core.app.NotificationCompat;
import com.moloco.sdk.acm.g;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MetricsRecorder f50691a;

    public a(@NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f50691a = metricsRecorder;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public Set<String> a() {
        return s0.setOf("metric");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public String b() {
        return "ACMHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public void a(@NotNull JSONObject event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = event.getString(NotificationCompat.CATEGORY_EVENT);
        String string2 = event.getString("metricName");
        String string3 = event.getString("type");
        JSONObject jSONObjectOptJSONObject = event.optJSONObject("tags");
        String string4 = event.getString("value");
        if (Intrinsics.areEqual(string3, "counter")) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, b(), "Count metric recorded: " + string2 + " = " + string4, false, 4, null);
            Intrinsics.checkNotNull(string2);
            com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(string2);
            Intrinsics.checkNotNull(string4);
            cVar.withCount(Integer.parseInt(string4));
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    String string5 = jSONObjectOptJSONObject.getString(next);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    cVar = cVar.withTag(next, string5);
                }
            }
            this.f50691a.recordCountEvent(cVar);
            return;
        }
        if (!Intrinsics.areEqual(string3, "timer")) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, b(), "Unknown event type: " + string, null, false, 12, null);
            return;
        }
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, b(), "Timer metric recorded: " + string2 + " = " + string4, false, 4, null);
        g.a aVar = com.moloco.sdk.acm.g.Companion;
        Intrinsics.checkNotNull(string2);
        com.moloco.sdk.acm.g gVarCreate = aVar.create(string2);
        Intrinsics.checkNotNull(string4);
        gVarCreate.withTime(Long.parseLong(string4));
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNull(next2);
                String string6 = jSONObjectOptJSONObject.getString(next2);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                gVarCreate = gVarCreate.withTag(next2, string6);
            }
        }
        this.f50691a.recordTimerEvent(gVarCreate);
    }
}

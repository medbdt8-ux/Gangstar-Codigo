package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f50704d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f50705e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f50706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MetricsRecorder f50707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f50708c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    public d(@NotNull Set<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a> eventHandlers, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(eventHandlers, "eventHandlers");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f50706a = eventHandlers;
        this.f50707b = metricsRecorder;
        this.f50708c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.f
            @Override // oc.a
            public final Object invoke() {
                return d.a(this.f50719a);
            }
        });
    }

    public final Map<String, List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a>> a() {
        return (Map) this.f50708c.getValue();
    }

    public static final Map a(d dVar) {
        Set set = dVar.f50706a;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b0.addAll(arrayList, ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) it.next()).a());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            String str = (String) obj;
            Set set2 = dVar.f50706a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : set2) {
                if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) obj2).a().contains(str)) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashMap.put(obj, arrayList2);
        }
        return linkedHashMap;
    }

    public final void a(@NotNull String event) throws JSONException {
        com.moloco.sdk.acm.g gVar;
        String str;
        com.moloco.sdk.acm.g gVar2;
        com.moloco.sdk.internal.client_metrics_data.d dVar;
        Intrinsics.checkNotNullParameter(event, "event");
        com.moloco.sdk.acm.g gVarStartTimerEvent = this.f50707b.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47960t.c());
        JSONObject jSONObject = new JSONObject(event);
        String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "CompositeEventHandler", "Event received: " + string, false, 4, null);
        List<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a> list = a().get(string);
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                gVar = gVarStartTimerEvent;
                str = LoginLogger.EVENT_EXTRAS_FAILURE;
                MolocoLogger.warn$default(molocoLogger, "CompositeEventHandler", "Found multiple event handlers for event: " + string + ", using first one", null, false, 12, null);
                MetricsRecorder metricsRecorder = this.f50707b;
                com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.M.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), str);
                Intrinsics.checkNotNull(string);
                metricsRecorder.recordCountEvent(cVarWithTag.withTag(NotificationCompat.CATEGORY_EVENT, string));
            } else {
                gVar = gVarStartTimerEvent;
                str = LoginLogger.EVENT_EXTRAS_FAILURE;
            }
            com.moloco.sdk.acm.g gVarStartTimerEvent2 = this.f50707b.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47961u.c());
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) b0.first((List) list);
            try {
                aVar.a(jSONObject);
                MolocoLogger.debug$default(molocoLogger, "CompositeEventHandler", "Event handled: " + string, false, 4, null);
                MetricsRecorder metricsRecorder2 = this.f50707b;
                Intrinsics.checkNotNull(string);
                com.moloco.sdk.acm.g gVarWithTag = gVarStartTimerEvent2.withTag(NotificationCompat.CATEGORY_EVENT, string).withTag("handler", aVar.b());
                dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                metricsRecorder2.recordTimerEvent(gVarWithTag.withTag(dVar.c(), "success"));
                this.f50707b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.L.c()).withTag(dVar.c(), "success").withTag("handler", aVar.b()).withTag(NotificationCompat.CATEGORY_EVENT, string));
                gVar2 = gVar;
            } catch (Exception e10) {
                e = e10;
                gVar2 = gVar;
            }
            try {
                this.f50707b.recordTimerEvent(gVar2.withTag(dVar.c(), "success").withTag("handler", aVar.b()).withTag(NotificationCompat.CATEGORY_EVENT, string));
                return;
            } catch (Exception e11) {
                e = e11;
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "CompositeEventHandler", "Event handling failed: " + string, e, false, 8, null);
                MetricsRecorder metricsRecorder3 = this.f50707b;
                Intrinsics.checkNotNull(string);
                com.moloco.sdk.acm.g gVarWithTag2 = gVarStartTimerEvent2.withTag(NotificationCompat.CATEGORY_EVENT, string).withTag("handler", aVar.b());
                com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                String strC = dVar2.c();
                String simpleName = e.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                com.moloco.sdk.acm.g gVarWithTag3 = gVarWithTag2.withTag(strC, simpleName);
                com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                metricsRecorder3.recordTimerEvent(gVarWithTag3.withTag(dVar3.c(), str));
                MetricsRecorder metricsRecorder4 = this.f50707b;
                com.moloco.sdk.acm.c cVarWithTag2 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.L.c()).withTag(dVar3.c(), str);
                String strC2 = dVar2.c();
                String simpleName2 = e.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                metricsRecorder4.recordCountEvent(cVarWithTag2.withTag(strC2, simpleName2).withTag("handler", aVar.b()).withTag(NotificationCompat.CATEGORY_EVENT, string));
                MetricsRecorder metricsRecorder5 = this.f50707b;
                com.moloco.sdk.acm.g gVarWithTag4 = gVar2.withTag(dVar3.c(), str);
                String strC3 = dVar2.c();
                String simpleName3 = e.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                metricsRecorder5.recordTimerEvent(gVarWithTag4.withTag(strC3, simpleName3).withTag("handler", aVar.b()).withTag(NotificationCompat.CATEGORY_EVENT, string));
                return;
            }
        }
        MolocoLogger.error$default(molocoLogger, "CompositeEventHandler", "Event not handled: " + string, null, false, 12, null);
        MetricsRecorder metricsRecorder6 = this.f50707b;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.L.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
        com.moloco.sdk.acm.c cVarWithTag3 = cVar.withTag(dVar4.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
        com.moloco.sdk.acm.c cVarWithTag4 = cVarWithTag3.withTag(dVar5.c(), "no_handler");
        Intrinsics.checkNotNull(string);
        metricsRecorder6.recordCountEvent(cVarWithTag4.withTag(NotificationCompat.CATEGORY_EVENT, string));
        this.f50707b.recordTimerEvent(gVarStartTimerEvent.withTag(dVar4.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar5.c(), "no_handler").withTag(NotificationCompat.CATEGORY_EVENT, string));
    }
}

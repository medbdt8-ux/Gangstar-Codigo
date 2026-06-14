package io.bidmachine.rendering.model;

import androidx.core.view.ViewCompat;
import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.b;
import v9.c;
import v9.o;
import v9.w;

/* JADX INFO: loaded from: classes9.dex */
public final class AdPhaseParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f64473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f64474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f64475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f64476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f64477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f64478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f64479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f64480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f64481j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64482a;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f64490i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f64483b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f64484c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f64485d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map f64486e = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f64487f = new HashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f64488g = new EnumMap(AnimationEventType.class);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List f64489h = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f64491j = ViewCompat.MEASURED_STATE_MASK;

        public a(int i10) {
            this.f64482a = i10;
        }

        @NotNull
        public final a addAdsElementParams(@NotNull AdElementParams adElementParams) {
            Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
            this.f64483b.add(adElementParams);
            return this;
        }

        @NotNull
        public final a addAnimationParams(@NotNull b params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.f64488g.put(params.getEvent(), params);
            return this;
        }

        @NotNull
        public final a addControlsElementParams(@NotNull AdElementParams adElementParams) {
            Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
            this.f64484c.add(adElementParams);
            return this;
        }

        @NotNull
        public final a addEventParams(@NotNull o eventParams) {
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            List<EventTaskParams> eventTaskParamsList = eventParams.getEventTaskParamsList();
            if (!eventTaskParamsList.isEmpty()) {
                String source = eventParams.getSource();
                Map enumMap = (Map) this.f64486e.get(source);
                if (enumMap == null) {
                    enumMap = new EnumMap(EventType.class);
                    this.f64486e.put(source, enumMap);
                }
                EventType eventType = eventParams.getEventType();
                List arrayList = (List) enumMap.get(eventType);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    enumMap.put(eventType, arrayList);
                }
                arrayList.addAll(eventTaskParamsList);
            }
            return this;
        }

        @NotNull
        public final a addMethodParams(@NotNull w methodParams) {
            Intrinsics.checkNotNullParameter(methodParams, "methodParams");
            this.f64485d.add(methodParams);
            return this;
        }

        @NotNull
        public final a addStateGroup(@NotNull String stateGroup) {
            Intrinsics.checkNotNullParameter(stateGroup, "stateGroup");
            this.f64489h.add(stateGroup);
            return this;
        }

        @NotNull
        public final AdPhaseParams build() {
            return new AdPhaseParams(this.f64482a, this.f64490i, Integer.valueOf(this.f64491j), this.f64483b, this.f64484c, this.f64485d, this.f64486e, this.f64487f, this.f64488g, this.f64489h);
        }

        @NotNull
        public final a setAdsElementParamsList(@Nullable List<AdElementParams> list) {
            UtilsKt.setSafely(this.f64483b, list);
            return this;
        }

        @NotNull
        public final a setAnimationParams(@Nullable Map<AnimationEventType, b> map) {
            UtilsKt.setSafely(this.f64488g, map);
            return this;
        }

        @NotNull
        public final a setBackground(@Nullable c cVar) {
            this.f64490i = cVar;
            return this;
        }

        @NotNull
        public final a setBackgroundColor(int i10) {
            this.f64491j = i10;
            return this;
        }

        @NotNull
        public final a setControlsElementParamsList(@Nullable List<AdElementParams> list) {
            UtilsKt.setSafely(this.f64484c, list);
            return this;
        }

        @NotNull
        public final a setCustomParams(@Nullable Map<String, String> map) {
            UtilsKt.setSafely(this.f64487f, map);
            return this;
        }

        @NotNull
        public final a setEventParamsList(@Nullable Map<String, ? extends Map<EventType, List<EventTaskParams>>> map) {
            UtilsKt.setSafely(this.f64486e, map);
            return this;
        }

        @NotNull
        public final a setMethodParamsList(@Nullable List<w> list) {
            UtilsKt.setSafely(this.f64485d, list);
            return this;
        }

        @NotNull
        public final a setStateGroups(@Nullable List<String> list) {
            UtilsKt.setSafely(this.f64489h, list);
            return this;
        }
    }

    public AdPhaseParams(int i10, @Nullable c cVar, @Nullable Integer num, @NotNull List<AdElementParams> adsList, @NotNull List<AdElementParams> controlsList, @NotNull List<w> methodParamsList, @NotNull Map<String, ? extends Map<EventType, ? extends List<EventTaskParams>>> sourceEventTypeMap, @NotNull Map<String, String> customParams, @NotNull Map<AnimationEventType, b> animationParams, @NotNull List<String> stateGroups) {
        Intrinsics.checkNotNullParameter(adsList, "adsList");
        Intrinsics.checkNotNullParameter(controlsList, "controlsList");
        Intrinsics.checkNotNullParameter(methodParamsList, "methodParamsList");
        Intrinsics.checkNotNullParameter(sourceEventTypeMap, "sourceEventTypeMap");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        this.f64472a = i10;
        this.f64473b = cVar;
        this.f64474c = num;
        this.f64475d = adsList;
        this.f64476e = controlsList;
        this.f64477f = methodParamsList;
        this.f64478g = sourceEventTypeMap;
        this.f64479h = customParams;
        this.f64480i = animationParams;
        this.f64481j = stateGroups;
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    @NotNull
    public final List<AdElementParams> getAdsList() {
        return this.f64475d;
    }

    @NotNull
    public final Map<AnimationEventType, b> getAnimationParams() {
        return this.f64480i;
    }

    @Nullable
    public final c getBackground() {
        return this.f64473b;
    }

    @Nullable
    public final Integer getBackgroundColor() {
        return this.f64474c;
    }

    @NotNull
    public final List<AdElementParams> getControlsList() {
        return this.f64476e;
    }

    @Nullable
    public final String getCustomParam(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) this.f64479h.get(key);
    }

    @NotNull
    public final Map<String, String> getCustomParams() {
        return this.f64479h;
    }

    @Nullable
    public final Map<EventType, List<EventTaskParams>> getEventTypeMap(@NotNull String sourceName) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        return (Map) this.f64478g.get(sourceName);
    }

    @NotNull
    public final List<w> getMethodParamsList() {
        return this.f64477f;
    }

    public final int getSequence() {
        return this.f64472a;
    }

    @NotNull
    public final Map<String, Map<EventType, List<EventTaskParams>>> getSourceEventTypeMap() {
        return this.f64478g;
    }

    @NotNull
    public final List<String> getStateGroups() {
        return this.f64481j;
    }

    public /* synthetic */ AdPhaseParams(int i10, c cVar, Integer num, List list, List list2, List list3, Map map, Map map2, Map map3, List list4, int i11, l lVar) {
        this(i10, (i11 & 2) != 0 ? null : cVar, (i11 & 4) != 0 ? Integer.valueOf(ViewCompat.MEASURED_STATE_MASK) : num, list, list2, list3, map, map2, map3, list4);
    }
}

package io.bidmachine.rendering.model;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u9.b;
import v9.b0;
import v9.i;
import v9.n;
import v9.v;

/* JADX INFO: loaded from: classes9.dex */
public final class AdElementParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdElementType f64450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f64451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f64452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f64453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f64454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AppearanceParams f64455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f64456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f64457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f64458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f64459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i f64460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f64461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f64462m;

    public AdElementParams(@NotNull AdElementType adElementType, @NotNull String name, @Nullable b0 b0Var, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull n elementLayoutParams, @NotNull AppearanceParams appearanceParams, @NotNull Map<String, String> customParams, @NotNull Map<AnimationEventType, v9.b> animationParams, @Nullable b bVar, @Nullable List<v> list, @Nullable i iVar) {
        Intrinsics.checkNotNullParameter(adElementType, "adElementType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(elementLayoutParams, "elementLayoutParams");
        Intrinsics.checkNotNullParameter(appearanceParams, "appearanceParams");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
        this.f64450a = adElementType;
        this.f64451b = b0Var;
        this.f64452c = str;
        this.f64453d = str2;
        this.f64454e = elementLayoutParams;
        this.f64455f = appearanceParams;
        this.f64456g = customParams;
        this.f64457h = animationParams;
        this.f64458i = bVar;
        this.f64459j = list;
        this.f64460k = iVar;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = name.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.f64461l = lowerCase;
        this.f64462m = str3 != null ? str3 : str;
    }

    public static /* synthetic */ void getSource$annotations() {
    }

    @NotNull
    public final AdElementType getAdElementType() {
        return this.f64450a;
    }

    @NotNull
    public final Map<AnimationEventType, v9.b> getAnimationParams() {
        return this.f64457h;
    }

    @NotNull
    public final AppearanceParams getAppearanceParams() {
        return this.f64455f;
    }

    @Nullable
    public final i getBrokenCreativeDetectorParams() {
        return this.f64460k;
    }

    @Nullable
    public final String getCustomParam(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) this.f64456g.get(key);
    }

    @NotNull
    public final Map<String, String> getCustomParams() {
        return this.f64456g;
    }

    @NotNull
    public final n getElementLayoutParams() {
        return this.f64454e;
    }

    @Nullable
    public final b getMeasurerFactory() {
        return this.f64458i;
    }

    @Nullable
    public final List<v> getMeasurerParamsList() {
        return this.f64459j;
    }

    @NotNull
    public final String getName() {
        return this.f64461l;
    }

    @Nullable
    public final String getPlaceholder() {
        return this.f64453d;
    }

    @Nullable
    public final b0 getResource() {
        return this.f64451b;
    }

    @Nullable
    public final String getSource() {
        return this.f64452c;
    }

    @Nullable
    public final String getText() {
        return this.f64462m;
    }

    @Nullable
    public final v9.b getAnimationParams(@NotNull AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return (v9.b) this.f64457h.get(eventType);
    }

    public /* synthetic */ AdElementParams(AdElementType adElementType, String str, b0 b0Var, String str2, String str3, String str4, n nVar, AppearanceParams appearanceParams, Map map, Map map2, b bVar, List list, i iVar, int i10, l lVar) {
        this(adElementType, str, (i10 & 4) != 0 ? null : b0Var, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, nVar, appearanceParams, (i10 & 256) != 0 ? new HashMap() : map, (i10 & 512) != 0 ? new EnumMap(AnimationEventType.class) : map2, (i10 & 1024) != 0 ? null : bVar, (i10 & 2048) != 0 ? null : list, (i10 & 4096) != 0 ? null : iVar);
    }
}

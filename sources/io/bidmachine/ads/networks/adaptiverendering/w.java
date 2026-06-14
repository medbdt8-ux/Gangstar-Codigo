package io.bidmachine.ads.networks.adaptiverendering;

import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.d1;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingFeature;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationFunctionType;
import io.bidmachine.rendering.model.AnimationStyleType;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmType;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.rendering.model.GradientDirection;
import io.bidmachine.rendering.model.GradientType;
import io.bidmachine.rendering.model.HorizontalGravity;
import io.bidmachine.rendering.model.Padding;
import io.bidmachine.rendering.model.ScaleType;
import io.bidmachine.rendering.model.SideType;
import io.bidmachine.rendering.model.StopDetectorAfter;
import io.bidmachine.util.Utils;
import io.bidmachine.utils.BMError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.a;
import v9.f0;
import v9.g0;
import v9.n;

/* JADX INFO: loaded from: classes9.dex */
public final class w extends aa.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v9.a f55520b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.values().length];
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Integer.valueOf(((Rendering.Phase) obj).getSequence()), Integer.valueOf(((Rendering.Phase) obj2).getSequence()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull aa.k unifiedMediationParams) {
        super(unifiedMediationParams);
        Intrinsics.checkNotNullParameter(unifiedMediationParams, "unifiedMediationParams");
        Object objectOrNull = unifiedMediationParams.getObjectOrNull("rendering_configuration");
        if (!(objectOrNull instanceof Rendering)) {
            this.f55520b = null;
            return;
        }
        f0.a aVar = new f0.a();
        Float floatOrNull = unifiedMediationParams.getFloatOrNull("viewability_pixel_threshold");
        if (floatOrNull != null) {
            aVar.setVisibilityPercent(floatOrNull.floatValue());
        }
        Boolean booleanOrNull = unifiedMediationParams.getBooleanOrNull("viewability_ignore_window_focus");
        if (booleanOrNull != null) {
            aVar.setIgnoreWindowFocus(booleanOrNull.booleanValue());
        }
        Boolean booleanOrNull2 = unifiedMediationParams.getBooleanOrNull("viewability_ignore_overlap");
        if (booleanOrNull2 != null) {
            aVar.setIgnoreOverlap(booleanOrNull2.booleanValue());
        }
        this.f55520b = createAdParams((Rendering) objectOrNull, aVar.build());
    }

    private final v9.j A(Rendering.Color color) {
        Pair pair;
        if (color == null || color == Rendering.Color.getDefaultInstance()) {
            return null;
        }
        if (color.hasContextColor()) {
            Integer colorRGBASafely = Utils.parseColorRGBASafely(color.getContextColor());
            if (colorRGBASafely == null) {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.v
                    @Override // ga.b
                    public final Object get() {
                        return w.B();
                    }
                });
                return null;
            }
            pair = TuplesKt.to(new v9.y(colorRGBASafely.intValue()), Boolean.TRUE);
        } else if (color.hasContextGradient()) {
            v9.p pVarH = H(color.getContextGradient());
            if (pVarH == null) {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.f
                    @Override // ga.b
                    public final Object get() {
                        return w.C();
                    }
                });
                return null;
            }
            pair = TuplesKt.to(new v9.q(pVarH), Boolean.TRUE);
        } else if (color.hasColor()) {
            Integer colorRGBASafely2 = Utils.parseColorRGBASafely(color.getColor());
            if (colorRGBASafely2 == null) {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.g
                    @Override // ga.b
                    public final Object get() {
                        return w.D();
                    }
                });
                return null;
            }
            pair = TuplesKt.to(new v9.y(colorRGBASafely2.intValue()), Boolean.FALSE);
        } else if (color.hasGradient()) {
            v9.p pVarH2 = H(color.getGradient());
            if (pVarH2 == null) {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.h
                    @Override // ga.b
                    public final Object get() {
                        return w.E();
                    }
                });
                return null;
            }
            pair = TuplesKt.to(new v9.q(pVarH2), Boolean.FALSE);
        } else {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.i
                @Override // ga.b
                public final Object get() {
                    return w.F();
                }
            });
            pair = TuplesKt.to(null, Boolean.FALSE);
        }
        v9.m mVar = (v9.m) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        if (mVar == null) {
            return null;
        }
        return new v9.j(mVar, zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B() {
        return "ColorSource don't found. Can't parse context color";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String C() {
        return "ColorSource don't found. Can't create context gradient";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D() {
        return "ColorSource don't found. Can't parse color";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String E() {
        return "ColorSource don't found. Can't create Gradient";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F() {
        return "ColorSource don't found. Set one of: color, gradient, context_color, context_gradient";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String G(Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor) {
        return "Unsupported SourceAnchor - " + anchor;
    }

    private final v9.p H(Rendering.Color.Gradient gradient) {
        if (gradient == null || gradient == Rendering.Color.Gradient.getDefaultInstance()) {
            return null;
        }
        final String type = gradient.getType();
        Intrinsics.checkNotNullExpressionValue(type, "gradient.type");
        GradientType gradientType = GradientType.f64620b.get(type);
        if (gradientType == null) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.j
                @Override // ga.b
                public final Object get() {
                    return w.I(type);
                }
            });
            return null;
        }
        final String direction = gradient.getDirection();
        Intrinsics.checkNotNullExpressionValue(direction, "gradient.direction");
        GradientDirection gradientDirection = GradientDirection.f64613b.get(direction);
        if (gradientDirection == null) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.k
                @Override // ga.b
                public final Object get() {
                    return w.J(direction);
                }
            });
            return null;
        }
        d1 colorsList = gradient.getColorsList();
        Intrinsics.checkNotNullExpressionValue(colorsList, "gradient.colorsList");
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = colorsList.iterator();
        while (it.hasNext()) {
            Integer colorRGBASafely = Utils.parseColorRGBASafely((String) it.next());
            if (colorRGBASafely != null) {
                arrayList.add(colorRGBASafely);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.l
                @Override // ga.b
                public final Object get() {
                    return w.K();
                }
            });
            return null;
        }
        if (arrayList.size() != colorsList.size()) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.m
                @Override // ga.b
                public final Object get() {
                    return w.L();
                }
            });
        }
        return new v9.p(gradientType, gradientDirection, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I(String type) {
        Intrinsics.checkNotNullParameter(type, "$type");
        return "Incorrect gradient type parameter - " + type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J(String direction) {
        Intrinsics.checkNotNullParameter(direction, "$direction");
        return "Incorrect gradient direction parameter - " + direction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K() {
        return "Failed to parse all colors. Check if colors are specified correctly.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String L() {
        return "Not all colors were parsed, check if the colors are specified correctly";
    }

    private final v9.s M(Rendering.Image image) {
        v9.b0 b0VarP;
        if (image == null || image == Rendering.Image.getDefaultInstance() || (b0VarP = P(image.getResource())) == null) {
            return null;
        }
        ScaleType scaleType = AdaptiveRenderingParamsKt.toScaleType(image.getScale());
        if (scaleType == null) {
            scaleType = ScaleType.None;
        }
        return new v9.s(scaleType, b0VarP);
    }

    private final v9.z N(Rendering.Placeholder placeholder) {
        v9.a0 uVar;
        if (placeholder == null || placeholder == Rendering.Placeholder.getDefaultInstance()) {
            return null;
        }
        if (placeholder.hasName()) {
            String name = placeholder.getName();
            Intrinsics.checkNotNullExpressionValue(name, "placeholder.name");
            uVar = new v9.x(name);
        } else if (placeholder.hasColor()) {
            v9.j jVarA = A(placeholder.getColor());
            if (jVarA == null) {
                return null;
            }
            uVar = new v9.l(jVarA);
        } else if (placeholder.hasImage()) {
            v9.s sVarM = M(placeholder.getImage());
            if (sVarM == null) {
                return null;
            }
            uVar = new v9.u(sVarM);
        } else {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.u
                @Override // ga.b
                public final Object get() {
                    return w.O();
                }
            });
            uVar = null;
        }
        if (uVar == null) {
            return null;
        }
        return new v9.z(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O() {
        return "PlaceholderSource don't found. Set one of: name, color, gradient";
    }

    private final v9.b0 P(Rendering.Resource resource) {
        v9.c0 g0Var;
        if (resource == null || resource == Rendering.Resource.getDefaultInstance()) {
            return null;
        }
        if (resource.hasBase64()) {
            String base64 = resource.getBase64();
            Intrinsics.checkNotNullExpressionValue(base64, "resource.base64");
            g0Var = new v9.e(base64);
        } else if (resource.hasUrls()) {
            d1 urlsList = resource.getUrls().getUrlsList();
            Intrinsics.checkNotNullExpressionValue(urlsList, "resource.urls.urlsList");
            g0Var = new v9.e0(urlsList);
        } else if (resource.hasUrl()) {
            String url = resource.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "resource.url");
            g0Var = new v9.e0(url);
        } else {
            if (resource.hasPayload()) {
                Rendering.Resource.Payload payload = resource.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "resource.payload");
                if (payload.hasHtml()) {
                    String html = payload.getHtml();
                    Intrinsics.checkNotNullExpressionValue(html, "payload.html");
                    g0Var = new v9.r(html);
                } else if (payload.hasXml()) {
                    String xml = payload.getXml();
                    Intrinsics.checkNotNullExpressionValue(xml, "payload.xml");
                    g0Var = new g0(xml);
                } else {
                    Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.q
                        @Override // ga.b
                        public final Object get() {
                            return w.Q();
                        }
                    });
                }
            } else {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.r
                    @Override // ga.b
                    public final Object get() {
                        return w.R();
                    }
                });
            }
            g0Var = null;
        }
        if (g0Var == null) {
            return null;
        }
        return new v9.b0(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q() {
        return "ResourceSource don't found. Set one of: html, xml";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R() {
        return "ResourceSource don't found. Set one of: base64, url, payload";
    }

    private final Map s(List list) {
        v9.b bVar;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rendering.AdaptiveAnimation adaptiveAnimation = (Rendering.AdaptiveAnimation) it.next();
            AnimationEventType animationEventType = AnimationEventType.f64499b.get(adaptiveAnimation.getEvent());
            if (animationEventType != null) {
                Rendering.AdaptiveAnimation.Style style = adaptiveAnimation.getStyle();
                Intrinsics.checkNotNullExpressionValue(style, "it.style");
                if (style.hasFade()) {
                    Rendering.AdaptiveAnimation.FadeAnimationOption fade = style.getFade();
                    Intrinsics.checkNotNullExpressionValue(fade, "style.fade");
                    Rendering.AdaptiveAnimation.Timing timing = fade.getTiming();
                    Intrinsics.checkNotNullExpressionValue(timing, "fadeAnimationOption.timing");
                    bVar = new v9.b(animationEventType, AnimationStyleType.Fade, AnimationFunctionType.f64504b.get(timing.getFunction()), AdaptiveRenderingParamsKt.getDurationMs(timing), null);
                } else if (style.hasSlide()) {
                    Rendering.AdaptiveAnimation.SlideAnimationOption slide = style.getSlide();
                    Intrinsics.checkNotNullExpressionValue(slide, "style.slide");
                    Rendering.AdaptiveAnimation.Timing timing2 = slide.getTiming();
                    Intrinsics.checkNotNullExpressionValue(timing2, "slideAnimationOption.timing");
                    bVar = new v9.b(animationEventType, AnimationStyleType.Slide, AnimationFunctionType.f64504b.get(timing2.getFunction()), AdaptiveRenderingParamsKt.getDurationMs(timing2), AnimationDirectionType.f64492b.get(slide.getDirection()));
                }
                map.put(animationEventType, bVar);
            }
        }
        return map;
    }

    private final v9.c t(Rendering.Background background) {
        v9.d tVar = null;
        if (background == null || background == Rendering.Background.getDefaultInstance()) {
            return null;
        }
        if (background.hasColor()) {
            v9.j jVarA = A(background.getColor());
            if (jVarA != null) {
                tVar = new v9.k(jVarA);
            } else {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.e
                    @Override // ga.b
                    public final Object get() {
                        return w.u();
                    }
                });
            }
        } else if (background.hasImage()) {
            v9.s sVarM = M(background.getImage());
            if (sVarM != null) {
                tVar = new v9.t(sVarM);
            } else {
                Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.n
                    @Override // ga.b
                    public final Object get() {
                        return w.v();
                    }
                });
            }
        } else {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.o
                @Override // ga.b
                public final Object get() {
                    return w.w();
                }
            });
        }
        return new v9.c((float) background.getOpacity(), tVar, N(background.getPlaceholder()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u() {
        return "BackgroundSource don't found. Can't create Color";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v() {
        return "BackgroundSource don't found. Can't create Image";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w() {
        return "BackgroundSource don't found. Set one of: color, gradient";
    }

    private final v9.i x(List list) {
        Object next;
        RenderingFeature.BrokenCreativeDetector brokenCreativeDetector;
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            RenderingFeature renderingFeature = (RenderingFeature) next;
            if (renderingFeature.hasBrokenCreativeDetector() && renderingFeature.getBrokenCreativeDetector().hasConfiguration()) {
                break;
            }
        }
        RenderingFeature renderingFeature2 = (RenderingFeature) next;
        RenderingFeature.BrokenCreativeDetector.Configuration configuration = (renderingFeature2 == null || (brokenCreativeDetector = renderingFeature2.getBrokenCreativeDetector()) == null) ? null : brokenCreativeDetector.getConfiguration();
        if (configuration == null) {
            return null;
        }
        List<RenderingFeature.BrokenCreativeDetector.Algorithm> algorithmsList = configuration.getAlgorithmsList();
        Intrinsics.checkNotNullExpressionValue(algorithmsList, "brokenCreativeDetectorConfiguration.algorithmsList");
        ArrayList arrayList = new ArrayList();
        for (RenderingFeature.BrokenCreativeDetector.Algorithm algorithm : algorithmsList) {
            BrokenCreativeAlgorithmType brokenCreativeAlgorithmType = BrokenCreativeAlgorithmType.f64536b.get(algorithm.getName());
            v9.g gVar = brokenCreativeAlgorithmType == null ? null : new v9.g(brokenCreativeAlgorithmType, (float) algorithm.getThreshold(), (float) algorithm.getWeight());
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.s
                @Override // ga.b
                public final Object get() {
                    return w.y();
                }
            });
            return null;
        }
        if (arrayList.size() != algorithmsList.size()) {
            Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.t
                @Override // ga.b
                public final Object get() {
                    return w.z();
                }
            });
        }
        long timeout = (long) configuration.getTimeout();
        double downscaleFactor = configuration.getDownscaleFactor();
        boolean errorOnly = configuration.getErrorOnly();
        boolean allowDuplicate = configuration.getAllowDuplicate();
        StopDetectorAfter stopDetectorAfter = StopDetectorAfter.f64675b.get(configuration.getStopAfter());
        if (stopDetectorAfter == null) {
            stopDetectorAfter = StopDetectorAfter.AnyCreative;
        }
        return new v9.i(timeout, downscaleFactor, errorOnly, allowDuplicate, stopDetectorAfter, configuration.getWeightThreshold(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String y() {
        return "BrokenCreativeDetector algorithms is empty";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String z() {
        return "Not all BrokenCreativeDetector algorithms were applied, check if the algorithms are specified correctly";
    }

    @VisibleForTesting
    @Nullable
    public final AdElementParams createAdElementParams(@Nullable Rendering.Phase.ViewComponent viewComponent, @Nullable u9.b bVar) {
        AdElementType adElementType;
        if (viewComponent == null || viewComponent == Rendering.Phase.ViewComponent.getDefaultInstance() || (adElementType = AdaptiveRenderingParamsKt.toAdElementType(viewComponent.getType())) == null) {
            return null;
        }
        String it = viewComponent.getText();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        String str = it.length() > 0 ? it : null;
        String name = viewComponent.getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewComponent.name");
        v9.b0 b0VarP = P(viewComponent.getResource());
        String source = viewComponent.getSource();
        String placeholder = viewComponent.getPlaceholder();
        v9.n nVarCreateElementLayoutParams = createElementLayoutParams(viewComponent.getLayout());
        AppearanceParams appearanceParamsCreateAppearanceParams = createAppearanceParams(viewComponent.getAppearance());
        Map<String, String> customParamsMap = viewComponent.getCustomParamsMap();
        Intrinsics.checkNotNullExpressionValue(customParamsMap, "viewComponent.customParamsMap");
        List<Rendering.AdaptiveAnimation> animationsList = viewComponent.getAppearance().getAnimationsList();
        Intrinsics.checkNotNullExpressionValue(animationsList, "viewComponent.appearance.animationsList");
        Map mapS = s(animationsList);
        List<v9.v> listCreateMeasurerParamsList = createMeasurerParamsList(viewComponent.getMeasurersList());
        List<RenderingFeature> featuresList = viewComponent.getFeaturesList();
        Intrinsics.checkNotNullExpressionValue(featuresList, "viewComponent.featuresList");
        return new AdElementParams(adElementType, name, b0VarP, source, placeholder, str, nVarCreateElementLayoutParams, appearanceParamsCreateAppearanceParams, customParamsMap, mapS, bVar, listCreateMeasurerParamsList, x(featuresList));
    }

    @VisibleForTesting
    @NotNull
    public final v9.a createAdParams(@NotNull Rendering rendering, @NotNull v9.f0 visibilityParams) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(visibilityParams, "visibilityParams");
        io.bidmachine.ads.networks.adaptiverendering.measurer.a aVar = new io.bidmachine.ads.networks.adaptiverendering.measurer.a();
        a.C1123a customParams = new a.C1123a().setOrientation(AdaptiveRenderingParamsKt.toOrientation(rendering.getOrientation())).setBackground(t(rendering.getBackground())).setVisibilityParams(visibilityParams).setCustomParams(rendering.getCustomParamsMap());
        CacheType cacheType = AdaptiveRenderingParamsKt.toCacheType(rendering.getCacheType());
        if (cacheType != null) {
            customParams.setCacheType(cacheType);
        }
        List<Rendering.Phase> phasesList = rendering.getPhasesList();
        Intrinsics.checkNotNullExpressionValue(phasesList, "rendering.phasesList");
        List<Rendering.Phase> mutableList = kotlin.collections.b0.toMutableList((Collection) phasesList);
        if (mutableList.size() > 1) {
            kotlin.collections.b0.sortWith(mutableList, new b());
        }
        for (Rendering.Phase phase : mutableList) {
            AdPhaseParams adPhaseParamsCreateAdPhaseParams = createAdPhaseParams(phase, aVar);
            if (adPhaseParamsCreateAdPhaseParams != null) {
                if (phase.getSequence() == -1) {
                    customParams.setPlaceholderParams(adPhaseParamsCreateAdPhaseParams);
                } else {
                    customParams.addAdPhaseParams(adPhaseParamsCreateAdPhaseParams);
                }
            }
        }
        return customParams.build();
    }

    @VisibleForTesting
    @Nullable
    public final AdPhaseParams createAdPhaseParams(@Nullable Rendering.Phase phase, @Nullable u9.b bVar) {
        if (phase == null || phase == Rendering.Phase.getDefaultInstance()) {
            return null;
        }
        AdPhaseParams.a background = new AdPhaseParams.a(phase.getSequence()).setBackground(t(phase.getBackground()));
        List<Rendering.AdaptiveAnimation> animationsList = phase.getAnimationsList();
        Intrinsics.checkNotNullExpressionValue(animationsList, "phase.animationsList");
        AdPhaseParams.a animationParams = background.setAnimationParams(o0.toMutableMap(s(animationsList)));
        d1 stateGroupsList = phase.getStateGroupsList();
        Intrinsics.checkNotNullExpressionValue(stateGroupsList, "phase.stateGroupsList");
        AdPhaseParams.a customParams = animationParams.setStateGroups(kotlin.collections.b0.toMutableList((Collection) stateGroupsList)).setCustomParams(phase.getCustomParamsMap());
        Integer colorRGBASafely = Utils.parseColorRGBASafely(phase.getBackgroundColor());
        if (colorRGBASafely != null) {
            customParams.setBackgroundColor(colorRGBASafely.intValue());
        }
        List<Rendering.Phase.ViewComponent> adsList = phase.getAdsList();
        Intrinsics.checkNotNullExpressionValue(adsList, "phase.adsList");
        Iterator<T> it = adsList.iterator();
        while (it.hasNext()) {
            AdElementParams adElementParamsCreateAdElementParams = createAdElementParams((Rendering.Phase.ViewComponent) it.next(), bVar);
            if (adElementParamsCreateAdElementParams != null) {
                customParams.addAdsElementParams(adElementParamsCreateAdElementParams);
            }
        }
        List<Rendering.Phase.ViewComponent> controlsList = phase.getControlsList();
        Intrinsics.checkNotNullExpressionValue(controlsList, "phase.controlsList");
        Iterator<T> it2 = controlsList.iterator();
        while (it2.hasNext()) {
            AdElementParams adElementParamsCreateAdElementParams2 = createAdElementParams((Rendering.Phase.ViewComponent) it2.next(), bVar);
            if (adElementParamsCreateAdElementParams2 != null) {
                customParams.addControlsElementParams(adElementParamsCreateAdElementParams2);
            }
        }
        List<Rendering.Phase.Event> eventsList = phase.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "phase.eventsList");
        Iterator<T> it3 = eventsList.iterator();
        while (it3.hasNext()) {
            v9.o oVarCreateEventParams = createEventParams((Rendering.Phase.Event) it3.next());
            if (oVarCreateEventParams != null) {
                customParams.addEventParams(oVarCreateEventParams);
            }
        }
        List<Rendering.Phase.MethodComponent> methodsList = phase.getMethodsList();
        Intrinsics.checkNotNullExpressionValue(methodsList, "phase.methodsList");
        Iterator<T> it4 = methodsList.iterator();
        while (it4.hasNext()) {
            String name = ((Rendering.Phase.MethodComponent) it4.next()).getName();
            Intrinsics.checkNotNullExpressionValue(name, "methodComponent.name");
            customParams.addMethodParams(new v9.w(name));
        }
        return customParams.build();
    }

    @VisibleForTesting
    @NotNull
    public final AppearanceParams createAppearanceParams(@Nullable Rendering.Phase.ViewComponent.Appearance appearance) {
        if (appearance == null || appearance == Rendering.Phase.ViewComponent.Appearance.getDefaultInstance()) {
            return new AppearanceParams(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        v9.c cVarT = t(appearance.getBackground());
        Integer colorRGBASafely = Utils.parseColorRGBASafely(appearance.getBackgroundColor());
        Boolean boolValueOf = Boolean.valueOf(appearance.getVisible());
        Boolean boolValueOf2 = Boolean.valueOf(appearance.getClickable());
        Float fValueOf = Float.valueOf((float) appearance.getOpacity());
        Float fValueOf2 = Float.valueOf((float) appearance.getFontSize());
        FontStyleType fontStyleType = FontStyleType.f64605c.get(appearance.getFontStyle());
        Boolean boolValueOf3 = Boolean.valueOf(appearance.getOutlined());
        Float fValueOf3 = Float.valueOf((float) appearance.getStrokeWidth());
        Integer colorRGBASafely2 = Utils.parseColorRGBASafely(appearance.getStrokeColor());
        Integer colorRGBASafely3 = Utils.parseColorRGBASafely(appearance.getFillColor());
        Integer colorRGBASafely4 = Utils.parseColorRGBASafely(appearance.getShadowColor());
        Padding padding = Padding.f64646e.parse(appearance.getPadding());
        Float fValueOf4 = Float.valueOf((float) appearance.getCornerRadius());
        Integer numValueOf = Integer.valueOf(appearance.getTextNumberOfLines());
        Float fValueOf5 = Float.valueOf((float) appearance.getTextLineSpacing());
        HorizontalGravity horizontalGravity = HorizontalGravity.f64626c.get(appearance.getTextAlignment());
        if (horizontalGravity == null) {
            horizontalGravity = HorizontalGravity.Center;
        }
        return new AppearanceParams(cVarT, colorRGBASafely, boolValueOf, boolValueOf2, fValueOf, fValueOf2, fontStyleType, boolValueOf3, fValueOf3, colorRGBASafely2, colorRGBASafely3, colorRGBASafely4, padding, fValueOf4, numValueOf, fValueOf5, horizontalGravity);
    }

    @VisibleForTesting
    @NotNull
    public final v9.n createElementLayoutParams(@Nullable Rendering.Phase.ViewComponent.Layout layout) {
        n.a aVar = new n.a();
        if (layout == null) {
            return aVar.build();
        }
        List<Rendering.Phase.ViewComponent.Layout.Constraint> constraintsList = layout.getConstraintsList();
        Intrinsics.checkNotNullExpressionValue(constraintsList, "layout.constraintsList");
        for (Rendering.Phase.ViewComponent.Layout.Constraint constraint : constraintsList) {
            final Rendering.Phase.ViewComponent.Layout.Constraint.Anchor sourceAnchor = constraint.getSourceAnchor();
            Rendering.Phase.ViewComponent.Layout.Constraint.Anchor targetAnchor = constraint.getTargetAnchor();
            String target = constraint.getTarget();
            Intrinsics.checkNotNullExpressionValue(target, "constraint.target");
            float value = (float) constraint.getValue();
            switch (sourceAnchor == null ? -1 : a.$EnumSwitchMapping$0[sourceAnchor.ordinal()]) {
                case 1:
                    aVar.setWidth(value);
                    aVar.setWidthPercent((float) constraint.getMultiplier());
                    break;
                case 2:
                    aVar.setHeight(value);
                    aVar.setHeightPercent((float) constraint.getMultiplier());
                    break;
                case 3:
                    SideType sideType = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType != null) {
                        aVar.setLeftSideBindParams(new v9.d0(sideType, target));
                    }
                    aVar.setMarginLeft(value);
                    break;
                case 4:
                    SideType sideType2 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType2 != null) {
                        aVar.setTopSideBindParams(new v9.d0(sideType2, target));
                    }
                    aVar.setMarginTop(value);
                    break;
                case 5:
                    SideType sideType3 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType3 != null) {
                        aVar.setRightSideBindParams(new v9.d0(sideType3, target));
                    }
                    aVar.setMarginRight(value);
                    break;
                case 6:
                    SideType sideType4 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType4 != null) {
                        aVar.setBottomSideBindParams(new v9.d0(sideType4, target));
                    }
                    aVar.setMarginBottom(value);
                    break;
                case 7:
                    aVar.setTranslationX(value);
                    break;
                case 8:
                    aVar.setTranslationY(value);
                    break;
                default:
                    Logger.e(new ga.b() { // from class: io.bidmachine.ads.networks.adaptiverendering.p
                        @Override // ga.b
                        public final Object get() {
                            return w.G(sourceAnchor);
                        }
                    });
                    break;
            }
        }
        return aVar.build();
    }

    @VisibleForTesting
    @Nullable
    public final v9.o createEventParams(@Nullable Rendering.Phase.Event event) {
        EventType eventType;
        if (event == null || event == Rendering.Phase.Event.getDefaultInstance() || (eventType = AdaptiveRenderingParamsKt.toEventType(event.getName())) == null) {
            return null;
        }
        List<Rendering.Phase.Event.Task> tasksList = event.getTasksList();
        Intrinsics.checkNotNullExpressionValue(tasksList, "event.tasksList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tasksList.iterator();
        while (it.hasNext()) {
            EventTaskParams eventTaskParamsCreateEventTaskParams = createEventTaskParams((Rendering.Phase.Event.Task) it.next());
            if (eventTaskParamsCreateEventTaskParams != null) {
                arrayList.add(eventTaskParamsCreateEventTaskParams);
            }
        }
        String source = event.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "event.source");
        return new v9.o(eventType, source, arrayList);
    }

    @VisibleForTesting
    @Nullable
    public final EventTaskParams createEventTaskParams(@Nullable Rendering.Phase.Event.Task task) {
        EventTaskType eventTaskType;
        if (task == null || task == Rendering.Phase.Event.Task.getDefaultInstance() || (eventTaskType = AdaptiveRenderingParamsKt.toEventTaskType(task.getName())) == null) {
            return null;
        }
        String target = task.getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "task.target");
        String value = task.getValue();
        d1 stateGroupsList = task.getStateGroupsList();
        Intrinsics.checkNotNullExpressionValue(stateGroupsList, "task.stateGroupsList");
        return new EventTaskParams(eventTaskType, target, value, kotlin.collections.b0.toList(stateGroupsList));
    }

    @VisibleForTesting
    @Nullable
    public final List<v9.v> createMeasurerParamsList(@Nullable List<Rendering.Phase.ViewComponent.Measurer> list) {
        List<Rendering.Phase.ViewComponent.Measurer> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        List<Rendering.Phase.ViewComponent.Measurer> list3 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list3, 10));
        for (Rendering.Phase.ViewComponent.Measurer measurer : list3) {
            String name = measurer.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            arrayList.add(new v9.v(name, measurer.getParametersMap()));
        }
        return arrayList;
    }

    @Nullable
    public final v9.a getAdParams() {
        return this.f55520b;
    }

    @Override // aa.o
    public boolean isValid(@NotNull aa.c callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.f55520b != null) {
            return true;
        }
        callback.onAdLoadFailed(BMError.notFound("rendering_configuration"));
        return false;
    }
}

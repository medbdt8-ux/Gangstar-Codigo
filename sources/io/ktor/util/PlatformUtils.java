package io.ktor.util;

import io.ktor.util.Platform;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class PlatformUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PlatformUtils f69832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f69833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f69834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f69835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f69836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f69837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f69838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f69839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f69840i;

    static {
        PlatformUtils platformUtils = new PlatformUtils();
        f69832a = platformUtils;
        Platform platform = PlatformUtilsJvmKt.getPlatform(platformUtils);
        boolean z10 = false;
        f69833b = !(platform instanceof Platform.Js) ? !((platform instanceof Platform.WasmJs) && ((Platform.WasmJs) platform).getJsPlatform() == Platform.JsPlatform.f69825a) : ((Platform.Js) platform).getJsPlatform() != Platform.JsPlatform.f69825a;
        Platform platform2 = PlatformUtilsJvmKt.getPlatform(platformUtils);
        if (!(platform2 instanceof Platform.Js) ? !(!(platform2 instanceof Platform.WasmJs) || ((Platform.WasmJs) platform2).getJsPlatform() != Platform.JsPlatform.f69826b) : ((Platform.Js) platform2).getJsPlatform() == Platform.JsPlatform.f69826b) {
            z10 = true;
        }
        f69834c = z10;
        f69835d = PlatformUtilsJvmKt.getPlatform(platformUtils) instanceof Platform.Js;
        f69836e = PlatformUtilsJvmKt.getPlatform(platformUtils) instanceof Platform.WasmJs;
        f69837f = Intrinsics.areEqual(PlatformUtilsJvmKt.getPlatform(platformUtils), Platform.a.f69830a);
        f69838g = Intrinsics.areEqual(PlatformUtilsJvmKt.getPlatform(platformUtils), Platform.b.f69831a);
        f69839h = PlatformUtilsJvmKt.isDevelopmentMode(platformUtils);
        f69840i = true;
    }

    private PlatformUtils() {
    }

    public static /* synthetic */ void getIS_NEW_MM_ENABLED$annotations() {
    }

    public final boolean getIS_BROWSER() {
        return f69833b;
    }

    public final boolean getIS_DEVELOPMENT_MODE() {
        return f69839h;
    }

    public final boolean getIS_JS() {
        return f69835d;
    }

    public final boolean getIS_JVM() {
        return f69837f;
    }

    public final boolean getIS_NATIVE() {
        return f69838g;
    }

    public final boolean getIS_NEW_MM_ENABLED() {
        return f69840i;
    }

    public final boolean getIS_NODE() {
        return f69834c;
    }

    public final boolean getIS_WASM_JS() {
        return f69836e;
    }
}

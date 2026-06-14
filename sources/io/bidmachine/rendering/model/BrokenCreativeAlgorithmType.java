package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum BrokenCreativeAlgorithmType implements j {
    ColorHistogram("color_histogram"),
    BrightnessVariance("brightness_variance"),
    EdgeDetection("edge_detection");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64536b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64541a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final BrokenCreativeAlgorithmType get(@Nullable String str) {
            return (BrokenCreativeAlgorithmType) UtilsKt.find(BrokenCreativeAlgorithmType.values(), str);
        }

        private a() {
        }
    }

    BrokenCreativeAlgorithmType(String str) {
        this.f64541a = str;
    }

    @Nullable
    public static final BrokenCreativeAlgorithmType get(@Nullable String str) {
        return f64536b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64541a;
    }
}

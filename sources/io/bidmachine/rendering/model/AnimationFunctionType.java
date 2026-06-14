package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum AnimationFunctionType implements j {
    Linear("linear"),
    EaseIn("ease_in"),
    EaseOut("ease_out"),
    EaseInOut("ease_in_out");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64504b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64510a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final AnimationFunctionType get(@Nullable String str) {
            return (AnimationFunctionType) UtilsKt.find(AnimationFunctionType.values(), str);
        }

        private a() {
        }
    }

    AnimationFunctionType(String str) {
        this.f64510a = str;
    }

    @Nullable
    public static final AnimationFunctionType get(@Nullable String str) {
        return f64504b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64510a;
    }
}

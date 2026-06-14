package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum AnimationStyleType implements j {
    Fade("fade"),
    Slide("slide");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64511b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64515a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final AnimationStyleType get(@Nullable String str) {
            return (AnimationStyleType) UtilsKt.find(AnimationStyleType.values(), str);
        }

        private a() {
        }
    }

    AnimationStyleType(String str) {
        this.f64515a = str;
    }

    @Nullable
    public static final AnimationStyleType get(@Nullable String str) {
        return f64511b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64515a;
    }
}

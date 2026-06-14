package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum AnimationEventType implements j {
    Appear("appear"),
    Disappear("disappear");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64499b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64503a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final AnimationEventType get(@Nullable String str) {
            return (AnimationEventType) UtilsKt.find(AnimationEventType.values(), str);
        }

        private a() {
        }
    }

    AnimationEventType(String str) {
        this.f64503a = str;
    }

    @Nullable
    public static final AnimationEventType get(@Nullable String str) {
        return f64499b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64503a;
    }
}

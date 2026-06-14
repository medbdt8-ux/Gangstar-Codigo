package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum ScaleType implements j {
    None("none"),
    ToFill("to_fill"),
    AspectFill("aspect_fill"),
    AspectFit("aspect_fit");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64661b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64667a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final ScaleType get(@Nullable String str) {
            return (ScaleType) UtilsKt.find(ScaleType.values(), str);
        }

        private a() {
        }
    }

    ScaleType(String str) {
        this.f64667a = str;
    }

    @Nullable
    public static final ScaleType get(@Nullable String str) {
        return f64661b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64667a;
    }
}

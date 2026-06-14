package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum HorizontalGravity implements j {
    Left("left", 3),
    Center("center", 1),
    Right("right", 5);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f64626c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64632b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final HorizontalGravity get(@Nullable String str) {
            return (HorizontalGravity) UtilsKt.find(HorizontalGravity.values(), str);
        }

        private a() {
        }
    }

    HorizontalGravity(String str, int i10) {
        this.f64631a = str;
        this.f64632b = i10;
    }

    @Nullable
    public static final HorizontalGravity get(@Nullable String str) {
        return f64626c.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64631a;
    }

    public final int getValue() {
        return this.f64632b;
    }
}

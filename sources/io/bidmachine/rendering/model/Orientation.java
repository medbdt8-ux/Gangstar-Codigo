package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum Orientation implements j {
    Portrait("portrait", 7),
    Landscape("landscape", 6);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f64640c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64645b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final Orientation get(@Nullable String str) {
            return (Orientation) UtilsKt.find(Orientation.values(), str);
        }

        private a() {
        }
    }

    Orientation(String str, int i10) {
        this.f64644a = str;
        this.f64645b = i10;
    }

    @Nullable
    public static final Orientation get(@Nullable String str) {
        return f64640c.get(str);
    }

    public final int getActivityOrientation() {
        return this.f64645b;
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64644a;
    }
}

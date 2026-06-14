package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum StopDetectorAfter implements j {
    ValidCreative("valid_creative"),
    BrokenCreative("broken_creative"),
    AnyCreative("any_creative"),
    Never("never");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64675b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64681a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final StopDetectorAfter get(@Nullable String str) {
            return (StopDetectorAfter) UtilsKt.find(StopDetectorAfter.values(), str);
        }

        private a() {
        }
    }

    StopDetectorAfter(String str) {
        this.f64681a = str;
    }

    @Nullable
    public static final StopDetectorAfter get(@Nullable String str) {
        return f64675b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64681a;
    }
}

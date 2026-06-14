package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum CacheType implements j {
    FullLoad("full_load"),
    PartialLoad("partial_load"),
    StreamLoad("stream_load");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64547b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64552a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final CacheType get(@Nullable String str) {
            return (CacheType) UtilsKt.find(CacheType.values(), str);
        }

        private a() {
        }
    }

    CacheType(String str) {
        this.f64552a = str;
    }

    @Nullable
    public static final CacheType get(@Nullable String str) {
        return f64547b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64552a;
    }
}

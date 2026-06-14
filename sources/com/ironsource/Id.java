package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Id implements bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Ab f35141a;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35142a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.d("Load task config is null");
        }
    }

    public Id(@Nullable Ab ab2) {
        this.f35141a = ab2;
    }

    @Override // com.ironsource.bg
    public void a() {
        a(this.f35141a != null, a.f35142a);
    }
}

package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3773w9 implements bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Ab f39739a;

    /* JADX INFO: renamed from: com.ironsource.w9$a */
    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f39740a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.b("Load task config is null");
        }
    }

    public C3773w9(@Nullable Ab ab2) {
        this.f39739a = ab2;
    }

    @Override // com.ironsource.bg
    public void a() {
        a(this.f39739a != null, a.f39740a);
    }
}

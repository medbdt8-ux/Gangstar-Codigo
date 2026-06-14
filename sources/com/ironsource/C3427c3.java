package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3427c3 implements bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Ab f36837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final AdSize f36838b;

    /* JADX INFO: renamed from: com.ironsource.c3$a */
    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36839a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.a("Load task config is null");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c3$b */
    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f36840a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C3769w5.f39730a.l();
        }
    }

    public C3427c3(@Nullable Ab ab2, @Nullable AdSize adSize) {
        this.f36837a = ab2;
        this.f36838b = adSize;
    }

    @Override // com.ironsource.bg
    public void a() {
        a(this.f36837a != null, a.f36839a);
        a(this.f36838b != null, b.f36840a);
    }
}

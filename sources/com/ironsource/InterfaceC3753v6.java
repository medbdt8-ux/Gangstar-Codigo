package com.ironsource;

import android.app.Activity;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3753v6 {

    /* JADX INFO: renamed from: com.ironsource.v6$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final c f39642a;

        public a(@NotNull c strategyType) {
            Intrinsics.checkNotNullParameter(strategyType, "strategyType");
            this.f39642a = strategyType;
        }

        @NotNull
        public final c a() {
            return this.f39642a;
        }

        @NotNull
        public final c b() {
            return this.f39642a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f39642a == ((a) obj).f39642a;
        }

        public int hashCode() {
            return this.f39642a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(strategyType=" + this.f39642a + ")";
        }

        @NotNull
        public final a a(@NotNull c strategyType) {
            Intrinsics.checkNotNullParameter(strategyType, "strategyType");
            return new a(strategyType);
        }

        public static /* synthetic */ a a(a aVar, c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = aVar.f39642a;
            }
            return aVar.a(cVar);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.v6$b */
    public static final class b {

        /* JADX INFO: renamed from: com.ironsource.v6$b$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39643a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.SINGLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.PROGRESSIVE_ON_SHOW_SUCCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.PROGRESSIVE_ON_LOAD_SUCCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f39643a = iArr;
            }
        }

        @NotNull
        public final InterfaceC3753v6 a(@NotNull C3612n0 adTools, @NotNull a config, @NotNull InterfaceC3685r6 fullscreenAdUnitFactory, @NotNull InterfaceC3719t6 fullscreenAdUnitListener, @NotNull InterfaceC3736u6 listener) {
            Intrinsics.checkNotNullParameter(adTools, "adTools");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
            Intrinsics.checkNotNullParameter(fullscreenAdUnitListener, "fullscreenAdUnitListener");
            Intrinsics.checkNotNullParameter(listener, "listener");
            int i10 = a.f39643a[config.b().ordinal()];
            if (i10 == 1) {
                return new J6(adTools, config, fullscreenAdUnitFactory, fullscreenAdUnitListener, listener);
            }
            if (i10 == 2) {
                return new C6(adTools, fullscreenAdUnitFactory, fullscreenAdUnitListener, listener);
            }
            if (i10 == 3) {
                return new C3770w6(adTools, fullscreenAdUnitFactory, fullscreenAdUnitListener, listener);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.v6$c */
    public enum c {
        SINGLE("Single"),
        PROGRESSIVE_ON_SHOW_SUCCESS("OnShowSuccess"),
        PROGRESSIVE_ON_LOAD_SUCCESS("OnLoadSuccess");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f39648a;

        c(String str) {
            this.f39648a = str;
        }

        @NotNull
        public final String b() {
            return this.f39648a;
        }
    }

    void a(@NotNull Activity activity);

    void loadAd();
}

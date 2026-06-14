package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.UInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static abstract class a {

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d$a$a, reason: collision with other inner class name */
        public static final class C0720a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0720a f52282a = new C0720a();

            public C0720a() {
                super(null);
            }
        }

        @StabilityInferred(parameters = 1)
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f52283a;

            public /* synthetic */ b(int i10, kotlin.jvm.internal.l lVar) {
                this(i10);
            }

            public final int a() {
                return this.f52283a;
            }

            public final int b() {
                return this.f52283a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f52283a == ((b) obj).f52283a;
            }

            public int hashCode() {
                return UInt.m8269hashCodeimpl(this.f52283a);
            }

            @NotNull
            public String toString() {
                return "Countdown(seconds=" + ((Object) UInt.m8270toStringimpl(this.f52283a)) + ')';
            }

            public b(int i10) {
                super(null);
                this.f52283a = i10;
            }

            @NotNull
            public final b a(int i10) {
                return new b(i10, null);
            }

            public static /* synthetic */ b a(b bVar, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = bVar.f52283a;
                }
                return bVar.a(i10);
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f52284a = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @NotNull
    kotlinx.coroutines.flow.u l();
}

package com.moloco.sdk.internal.ilrd;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.IlrdRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c {

    public interface a {

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.c$a$a, reason: collision with other inner class name */
        @StabilityInferred(parameters = 1)
        public static final class C0597a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IlrdRequest.LevelPlayImpression f48106a;

            public C0597a(@NotNull IlrdRequest.LevelPlayImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                this.f48106a = impression;
            }

            @NotNull
            public final IlrdRequest.LevelPlayImpression a() {
                return this.f48106a;
            }

            @NotNull
            public final IlrdRequest.LevelPlayImpression b() {
                return this.f48106a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0597a) && Intrinsics.areEqual(this.f48106a, ((C0597a) obj).f48106a);
            }

            public int hashCode() {
                return this.f48106a.hashCode();
            }

            @NotNull
            public String toString() {
                return "LevelPlay(impression=" + this.f48106a + ')';
            }

            @NotNull
            public final C0597a a(@NotNull IlrdRequest.LevelPlayImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                return new C0597a(impression);
            }

            public static /* synthetic */ C0597a a(C0597a c0597a, IlrdRequest.LevelPlayImpression levelPlayImpression, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    levelPlayImpression = c0597a.f48106a;
                }
                return c0597a.a(levelPlayImpression);
            }
        }

        @StabilityInferred(parameters = 1)
        public static final class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IlrdRequest.MaxImpression f48107a;

            public b(@NotNull IlrdRequest.MaxImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                this.f48107a = impression;
            }

            @NotNull
            public final IlrdRequest.MaxImpression a() {
                return this.f48107a;
            }

            @NotNull
            public final IlrdRequest.MaxImpression b() {
                return this.f48107a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f48107a, ((b) obj).f48107a);
            }

            public int hashCode() {
                return this.f48107a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Max(impression=" + this.f48107a + ')';
            }

            @NotNull
            public final b a(@NotNull IlrdRequest.MaxImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                return new b(impression);
            }

            public static /* synthetic */ b a(b bVar, IlrdRequest.MaxImpression maxImpression, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    maxImpression = bVar.f48107a;
                }
                return bVar.a(maxImpression);
            }
        }
    }

    @NotNull
    com.moloco.sdk.internal.ilrd.model.a a();

    @NotNull
    Object b();

    @NotNull
    q c();

    @NotNull
    u getState();
}

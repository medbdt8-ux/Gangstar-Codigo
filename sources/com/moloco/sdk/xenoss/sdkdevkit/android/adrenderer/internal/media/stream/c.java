package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    @StabilityInferred(parameters = 0)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f50193a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull File file) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.f50193a = file;
        }

        @NotNull
        public final File a() {
            return this.f50193a;
        }

        @NotNull
        public final File b() {
            return this.f50193a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f50193a, ((a) obj).f50193a);
        }

        public int hashCode() {
            return this.f50193a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Complete(file=" + this.f50193a + ')';
        }

        @NotNull
        public final a a(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new a(file);
        }

        public static /* synthetic */ a a(a aVar, File file, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                file = aVar.f50193a;
            }
            return aVar.a(file);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t.a.AbstractC0645a f50194a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull t.a.AbstractC0645a failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.f50194a = failure;
        }

        @NotNull
        public final t.a.AbstractC0645a a() {
            return this.f50194a;
        }

        @NotNull
        public final t.a.AbstractC0645a b() {
            return this.f50194a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f50194a, ((b) obj).f50194a);
        }

        public int hashCode() {
            return this.f50194a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(failure=" + this.f50194a + ')';
        }

        @NotNull
        public final b a(@NotNull t.a.AbstractC0645a failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new b(failure);
        }

        public static /* synthetic */ b a(b bVar, t.a.AbstractC0645a abstractC0645a, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                abstractC0645a = bVar.f50194a;
            }
            return bVar.a(abstractC0645a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c$c, reason: collision with other inner class name */
    @StabilityInferred(parameters = 0)
    public static final class C0644c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f50195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f50196b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0644c(@NotNull File file, @NotNull d progress) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(progress, "progress");
            this.f50195a = file;
            this.f50196b = progress;
        }

        @NotNull
        public final File a() {
            return this.f50195a;
        }

        @NotNull
        public final d b() {
            return this.f50196b;
        }

        @NotNull
        public final File c() {
            return this.f50195a;
        }

        @NotNull
        public final d d() {
            return this.f50196b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0644c)) {
                return false;
            }
            C0644c c0644c = (C0644c) obj;
            return Intrinsics.areEqual(this.f50195a, c0644c.f50195a) && Intrinsics.areEqual(this.f50196b, c0644c.f50196b);
        }

        public int hashCode() {
            return (this.f50195a.hashCode() * 31) + this.f50196b.hashCode();
        }

        @NotNull
        public String toString() {
            return "InProgress(file=" + this.f50195a + ", progress=" + this.f50196b + ')';
        }

        @NotNull
        public final C0644c a(@NotNull File file, @NotNull d progress) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(progress, "progress");
            return new C0644c(file, progress);
        }

        public static /* synthetic */ C0644c a(C0644c c0644c, File file, d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                file = c0644c.f50195a;
            }
            if ((i10 & 2) != 0) {
                dVar = c0644c.f50196b;
            }
            return c0644c.a(file, dVar);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f50197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f50198b;

        public d(long j10, long j11) {
            this.f50197a = j10;
            this.f50198b = j11;
        }

        public final long a() {
            return this.f50197a;
        }

        public final long b() {
            return this.f50198b;
        }

        public final long c() {
            return this.f50197a;
        }

        public final long d() {
            return this.f50198b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f50197a == dVar.f50197a && this.f50198b == dVar.f50198b;
        }

        public int hashCode() {
            return (Long.hashCode(this.f50197a) * 31) + Long.hashCode(this.f50198b);
        }

        @NotNull
        public String toString() {
            return "Progress(bytesDownloaded=" + this.f50197a + ", totalBytes=" + this.f50198b + ')';
        }

        @NotNull
        public final d a(long j10, long j11) {
            return new d(j10, j11);
        }

        public static /* synthetic */ d a(d dVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = dVar.f50197a;
            }
            if ((i10 & 2) != 0) {
                j11 = dVar.f50198b;
            }
            return dVar.a(j10, j11);
        }
    }

    public /* synthetic */ c(l lVar) {
        this();
    }

    public c() {
    }
}

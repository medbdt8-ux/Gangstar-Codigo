package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3604mb<T> {

    /* JADX INFO: renamed from: com.ironsource.mb$a */
    public static final class a<T> implements InterfaceC3604mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final IronSourceError f37765a;

        public a(@NotNull IronSourceError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.f37765a = error;
        }

        @NotNull
        public final IronSourceError a() {
            return this.f37765a;
        }

        @NotNull
        public final IronSourceError b() {
            return this.f37765a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f37765a, ((a) obj).f37765a);
        }

        public int hashCode() {
            return this.f37765a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.f37765a + ")";
        }

        @NotNull
        public final a<T> a(@NotNull IronSourceError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new a<>(error);
        }

        public static /* synthetic */ a a(a aVar, IronSourceError ironSourceError, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ironSourceError = aVar.f37765a;
            }
            return aVar.a(ironSourceError);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mb$b */
    public static final class b<T> implements InterfaceC3604mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f37766a;

        public b(T t10) {
            this.f37766a = t10;
        }

        public final T a() {
            return this.f37766a;
        }

        public final T b() {
            return this.f37766a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f37766a, ((b) obj).f37766a);
        }

        public int hashCode() {
            T t10 = this.f37766a;
            if (t10 == null) {
                return 0;
            }
            return t10.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.f37766a + ")";
        }

        @NotNull
        public final b<T> a(T t10) {
            return new b<>(t10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b a(b bVar, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = bVar.f37766a;
            }
            return bVar.a(obj);
        }
    }
}

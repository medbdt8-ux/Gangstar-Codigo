package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3414b7 {

    /* JADX INFO: renamed from: com.ironsource.b7$a */
    public static final class a implements InterfaceC3414b7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Y6 f36745a;

        public a(@NotNull Y6 failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.f36745a = failure;
        }

        @NotNull
        public final Y6 a() {
            return this.f36745a;
        }

        @NotNull
        public final Y6 b() {
            return this.f36745a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f36745a, ((a) obj).f36745a);
        }

        public int hashCode() {
            return this.f36745a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(failure=" + this.f36745a + ")";
        }

        @NotNull
        public final a a(@NotNull Y6 failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new a(failure);
        }

        public static /* synthetic */ a a(a aVar, Y6 y62, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                y62 = aVar.f36745a;
            }
            return aVar.a(y62);
        }

        @Override // com.ironsource.InterfaceC3414b7
        public void a(@NotNull InterfaceC3431c7 handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            handler.a(this.f36745a);
        }
    }

    default void a(@NotNull InterfaceC3431c7 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }
}

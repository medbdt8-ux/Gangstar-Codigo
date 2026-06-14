package com.unity3d.ironsourceads.internal.services;

import android.content.Context;
import com.ironsource.C3518h9;
import com.ironsource.EnumC3551j9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.unity3d.ironsourceads.internal.services.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0750a {

        /* JADX INFO: renamed from: com.unity3d.ironsourceads.internal.services.a$a$a, reason: collision with other inner class name */
        public static final class C0751a extends AbstractC0750a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            private final String f53909a;

            /* JADX WARN: Multi-variable type inference failed */
            public C0751a() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            @NotNull
            public final String a() {
                return this.f53909a;
            }

            @NotNull
            public final String b() {
                return this.f53909a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0751a) && Intrinsics.areEqual(this.f53909a, ((C0751a) obj).f53909a);
            }

            public int hashCode() {
                return this.f53909a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.f53909a + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0751a(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.f53909a = errorMessage;
            }

            @NotNull
            public final C0751a a(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new C0751a(errorMessage);
            }

            public /* synthetic */ C0751a(String str, int i10, l lVar) {
                this((i10 & 1) != 0 ? "" : str);
            }

            public static /* synthetic */ C0751a a(C0751a c0751a, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0751a.f53909a;
                }
                return c0751a.a(str);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ironsourceads.internal.services.a$a$b */
        public static final class b extends AbstractC0750a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f53910a = new b();

            private b() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC0750a(l lVar) {
            this();
        }

        private AbstractC0750a() {
        }
    }

    static /* synthetic */ AbstractC0750a a(a aVar, Context context, EnumC3551j9 enumC3551j9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
        }
        if ((i10 & 2) != 0) {
            enumC3551j9 = EnumC3551j9.APP_ACTIVITY;
        }
        return aVar.a(context, enumC3551j9);
    }

    @NotNull
    AbstractC0750a a(@NotNull Context context, @NotNull C3518h9 c3518h9);

    @NotNull
    AbstractC0750a a(@NotNull Context context, @NotNull EnumC3551j9 enumC3551j9);
}

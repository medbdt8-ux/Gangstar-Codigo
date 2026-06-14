package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.Hb;
import com.ironsource.InterfaceC3634o5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface o extends InterfaceC3634o5<String> {

    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f38026a;

        public a(@NotNull String rowAdm) {
            Intrinsics.checkNotNullParameter(rowAdm, "rowAdm");
            this.f38026a = rowAdm;
        }

        @Override // com.ironsource.InterfaceC3634o5
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a() {
            return this.f38026a;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.o
        public <T> T a(@NotNull Hb<String, T> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return mapper.a(this.f38026a);
        }
    }

    <T> T a(@NotNull Hb<String, T> hb2);
}

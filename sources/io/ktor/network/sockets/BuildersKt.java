package io.ktor.network.sockets;

import io.ktor.network.sockets.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BuildersKt {

    static final class a implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69706a = new a();

        a() {
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((o) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(o configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            if (configure instanceof o.e) {
                ((o.e) configure).setNoDelay(true);
            }
        }
    }

    @NotNull
    public static final n aSocket(@NotNull io.ktor.network.selector.d selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        return new n(selector, o.f69760e.create$ktor_network());
    }

    @NotNull
    public static final <T extends Configurable> T tcpNoDelay(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return (T) t10.configure(a.f69706a);
    }
}

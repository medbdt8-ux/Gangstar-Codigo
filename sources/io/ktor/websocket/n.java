package io.ktor.websocket;

import com.ironsource.D5;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f70256b;

    public n(@NotNull String name, @NotNull List<String> parameters) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f70255a = name;
        this.f70256b = parameters;
    }

    private final String b() {
        if (this.f70256b.isEmpty()) {
            return "";
        }
        return "; " + b0.joinToString$default(this.f70256b, ";", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair c(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) it, D5.T, 0, false, 6, (Object) null);
        String strSubstring = "";
        if (iIndexOf$default < 0) {
            return TuplesKt.to(it, "");
        }
        String strSubstring2 = kotlin.text.j.substring(it, kotlin.ranges.m.until(0, iIndexOf$default));
        int i10 = iIndexOf$default + 1;
        if (i10 < it.length()) {
            strSubstring = it.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return TuplesKt.to(strSubstring2, strSubstring);
    }

    @NotNull
    public final String getName() {
        return this.f70255a;
    }

    @NotNull
    public final List<String> getParameters() {
        return this.f70256b;
    }

    @NotNull
    public final kotlin.sequences.f parseParameters() {
        return kotlin.sequences.i.map(b0.asSequence(this.f70256b), new oc.l() { // from class: io.ktor.websocket.m
            @Override // oc.l
            public final Object invoke(Object obj) {
                return n.c((String) obj);
            }
        });
    }

    @NotNull
    public String toString() {
        return this.f70255a + ' ' + b();
    }
}

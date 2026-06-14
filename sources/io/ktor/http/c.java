package io.ktor.http;

import com.ironsource.C3411b4;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f69514c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f69516b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final <R> R parse(@NotNull String value, @NotNull p init) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(init, "init");
            HeaderValue headerValue = (HeaderValue) b0.last((List) HttpHeaderValueParserKt.parseHeaderValue(value));
            return (R) init.invoke(headerValue.getValue(), headerValue.getParams());
        }

        private a() {
        }
    }

    public c(@NotNull String content, @NotNull List<HeaderValueParam> parameters) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f69515a = content;
        this.f69516b = parameters;
    }

    protected final String a() {
        return this.f69515a;
    }

    @NotNull
    public final List<HeaderValueParam> getParameters() {
        return this.f69516b;
    }

    @Nullable
    public final String parameter(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int lastIndex = b0.getLastIndex(this.f69516b);
        if (lastIndex < 0) {
            return null;
        }
        int i10 = 0;
        while (true) {
            HeaderValueParam headerValueParam = (HeaderValueParam) this.f69516b.get(i10);
            if (j.equals(headerValueParam.getName(), name, true)) {
                return headerValueParam.getValue();
            }
            if (i10 == lastIndex) {
                return null;
            }
            i10++;
        }
    }

    @NotNull
    public String toString() {
        if (this.f69516b.isEmpty()) {
            return this.f69515a;
        }
        int length = this.f69515a.length();
        int i10 = 0;
        int length2 = 0;
        for (HeaderValueParam headerValueParam : this.f69516b) {
            length2 += headerValueParam.getName().length() + headerValueParam.getValue().length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length + length2);
        sb2.append(this.f69515a);
        int lastIndex = b0.getLastIndex(this.f69516b);
        if (lastIndex >= 0) {
            while (true) {
                HeaderValueParam headerValueParam2 = (HeaderValueParam) this.f69516b.get(i10);
                sb2.append("; ");
                sb2.append(headerValueParam2.getName());
                sb2.append(C3411b4.j.f36696b);
                String value = headerValueParam2.getValue();
                if (HeaderValueWithParametersKt.b(value)) {
                    sb2.append(HeaderValueWithParametersKt.quote(value));
                } else {
                    sb2.append(value);
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public /* synthetic */ c(String str, List list, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? b0.emptyList() : list);
    }
}

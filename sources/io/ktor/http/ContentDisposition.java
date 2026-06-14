package io.ktor.http;

import io.ktor.http.c;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentDisposition extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f69264d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ContentDisposition f69265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ContentDisposition f69266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ContentDisposition f69267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ContentDisposition f69268h;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final ContentDisposition getAttachment() {
            return ContentDisposition.f69267g;
        }

        @NotNull
        public final ContentDisposition getFile() {
            return ContentDisposition.f69265e;
        }

        @NotNull
        public final ContentDisposition getInline() {
            return ContentDisposition.f69268h;
        }

        @NotNull
        public final ContentDisposition getMixed() {
            return ContentDisposition.f69266f;
        }

        @NotNull
        public final ContentDisposition parse(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            c.a aVar = c.f69514c;
            HeaderValue headerValue = (HeaderValue) b0.last((List) HttpHeaderValueParserKt.parseHeaderValue(value));
            return new ContentDisposition(headerValue.getValue(), headerValue.getParams());
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i10 = 2;
        f69265e = new ContentDisposition("file", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69266f = new ContentDisposition("mixed", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69267g = new ContentDisposition("attachment", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69268h = new ContentDisposition("inline", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ContentDisposition(String str, List list, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? b0.emptyList() : list);
    }

    public static /* synthetic */ ContentDisposition withParameter$default(ContentDisposition contentDisposition, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return contentDisposition.withParameter(str, str2, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ContentDisposition) {
            ContentDisposition contentDisposition = (ContentDisposition) obj;
            if (Intrinsics.areEqual(getDisposition(), contentDisposition.getDisposition()) && Intrinsics.areEqual(getParameters(), contentDisposition.getParameters())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getDisposition() {
        return a();
    }

    @Nullable
    public final String getName() {
        return parameter("name");
    }

    public int hashCode() {
        return (getDisposition().hashCode() * 31) + getParameters().hashCode();
    }

    @NotNull
    public final ContentDisposition withParameter(@NotNull String key, @NotNull String value, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (z10) {
            value = ContentDispositionKt.a(key, value);
        }
        return new ContentDisposition(getDisposition(), b0.plus((Collection<? extends HeaderValueParam>) getParameters(), new HeaderValueParam(key, value)));
    }

    @NotNull
    public final ContentDisposition withParameters(@NotNull List<HeaderValueParam> newParameters) {
        Intrinsics.checkNotNullParameter(newParameters, "newParameters");
        return new ContentDisposition(getDisposition(), b0.plus((Collection) getParameters(), (Iterable) newParameters));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentDisposition(@NotNull String disposition, @NotNull List<HeaderValueParam> parameters) {
        super(disposition, parameters);
        Intrinsics.checkNotNullParameter(disposition, "disposition");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }
}

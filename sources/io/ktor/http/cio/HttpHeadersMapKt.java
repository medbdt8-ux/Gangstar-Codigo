package io.ktor.http.cio;

import com.google.android.material.internal.ViewUtils;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpHeadersMapKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final io.ktor.utils.io.pool.a f69541a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.utils.io.pool.a f69542b = new a();

    public static final class a extends io.ktor.utils.io.pool.a {
        a() {
            super(1000);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public HeadersData clearInstance(HeadersData instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            instance.release();
            return (HeadersData) super.clearInstance(instance);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public HeadersData produceInstance() {
            return new HeadersData();
        }
    }

    public static final class b extends io.ktor.utils.io.pool.a {
        b() {
            super(1000);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int[] clearInstance(int[] instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            kotlin.collections.n.fill$default(instance, -1, 0, 0, 6, (Object) null);
            return (int[]) super.clearInstance(instance);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public int[] produceInstance() {
            int[] iArr = new int[ViewUtils.EDGE_TO_EDGE_FLAGS];
            for (int i10 = 0; i10 < 768; i10++) {
                iArr[i10] = -1;
            }
            return iArr;
        }
    }

    public static final void dumpTo(@NotNull HttpHeadersMap httpHeadersMap, @NotNull String indent, @NotNull Appendable out) throws IOException {
        Intrinsics.checkNotNullParameter(httpHeadersMap, "<this>");
        Intrinsics.checkNotNullParameter(indent, "indent");
        Intrinsics.checkNotNullParameter(out, "out");
        Iterator<Object> it = httpHeadersMap.offsets().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            out.append(indent);
            out.append(httpHeadersMap.nameAtOffset(iIntValue));
            out.append(" => ");
            out.append(httpHeadersMap.valueAtOffset(iIntValue));
            out.append("\n");
        }
    }
}

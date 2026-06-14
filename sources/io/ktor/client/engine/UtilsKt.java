package io.ktor.client.engine;

import io.ktor.client.utils.HeadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.PlatformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.z;
import na.x;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f68702a = "ktor-client";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f68703b;

    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f68704a;

        public a(z zVar) {
            this.f68704a = zVar;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return m.f77947a;
        }

        public final void invoke(Throwable th) {
            this.f68704a.dispose();
        }
    }

    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Job f68705a;

        public b(Job job) {
            this.f68705a = job;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return m.f77947a;
        }

        public final void invoke(Throwable th) {
            if (th == null) {
                return;
            }
            this.f68705a.cancel(new CancellationException(th.getMessage()));
        }
    }

    static {
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        f68703b = s0.setOf((Object[]) new String[]{httpHeaders.getDate(), httpHeaders.getExpires(), httpHeaders.getLastModified(), httpHeaders.getIfModifiedSince(), httpHeaders.getIfUnmodifiedSince()});
    }

    @Nullable
    public static final Object attachToUserJob(@NotNull Job job, @NotNull jc.c<? super m> cVar) {
        Job job2 = (Job) cVar.getContext().get(Job.Q8);
        if (job2 == null) {
            return m.f77947a;
        }
        job.invokeOnCompletion(new a(Job.DefaultImpls.invokeOnCompletion$default(job2, true, false, new b(job), 2, null)));
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(Headers headers, OutgoingContent outgoingContent, x buildHeaders) {
        Intrinsics.checkNotNullParameter(buildHeaders, "$this$buildHeaders");
        buildHeaders.appendAll(headers);
        buildHeaders.appendAll(outgoingContent.getHeaders());
        return m.f77947a;
    }

    @Nullable
    public static final Object callContext(@NotNull jc.c<? super CoroutineContext> cVar) {
        CoroutineContext.Element element = cVar.getContext().get(h.f68730b);
        Intrinsics.checkNotNull(element);
        return ((h) element).getCallContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(p pVar, String key, List values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        if (Intrinsics.areEqual(httpHeaders.getContentLength(), key)) {
            return m.f77947a;
        }
        if (Intrinsics.areEqual(httpHeaders.getContentType(), key)) {
            return m.f77947a;
        }
        if (f68703b.contains(key)) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                pVar.invoke(key, (String) it.next());
            }
        } else {
            pVar.invoke(key, b0.joinToString$default(values, Intrinsics.areEqual(httpHeaders.getCookie(), key) ? "; " : ",", null, null, 0, null, null, 62, null));
        }
        return m.f77947a;
    }

    private static final boolean e() {
        return !PlatformUtils.f69832a.getIS_BROWSER();
    }

    @NotNull
    public static final String getKTOR_DEFAULT_USER_AGENT() {
        return f68702a;
    }

    public static /* synthetic */ void getKTOR_DEFAULT_USER_AGENT$annotations() {
    }

    public static final void mergeHeaders(@NotNull final Headers requestHeaders, @NotNull final OutgoingContent content, @NotNull final p block) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(block, "block");
        HeadersKt.buildHeaders(new l() { // from class: io.ktor.client.engine.j
            @Override // oc.l
            public final Object invoke(Object obj) {
                return UtilsKt.c(requestHeaders, content, (x) obj);
            }
        }).forEach(new p() { // from class: io.ktor.client.engine.k
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return UtilsKt.d(block, (String) obj, (List) obj2);
            }
        });
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        if (requestHeaders.get(httpHeaders.getUserAgent()) == null && content.getHeaders().get(httpHeaders.getUserAgent()) == null && e()) {
            block.invoke(httpHeaders.getUserAgent(), f68702a);
        }
        ContentType contentType = content.getContentType();
        if ((contentType == null || (string = contentType.toString()) == null) && (string = content.getHeaders().get(httpHeaders.getContentType())) == null) {
            string = requestHeaders.get(httpHeaders.getContentType());
        }
        Long contentLength = content.getContentLength();
        if ((contentLength == null || (string2 = contentLength.toString()) == null) && (string2 = content.getHeaders().get(httpHeaders.getContentLength())) == null) {
            string2 = requestHeaders.get(httpHeaders.getContentLength());
        }
        if (string != null) {
            block.invoke(httpHeaders.getContentType(), string);
        }
        if (string2 != null) {
            block.invoke(httpHeaders.getContentLength(), string2);
        }
    }
}

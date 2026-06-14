package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.util.Patterns;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.s;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt", f = "HttpRequestClient.kt", i = {}, l = {36}, m = "sendGetRequest", n = {}, s = {})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f52749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52750b;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f52749a = obj;
            this.f52750b |= Integer.MIN_VALUE;
            return e.a(null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendGetRequest$2", f = "HttpRequestClient.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ HttpClient f52752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f52753c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpClient httpClient, String str, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f52752b = httpClient;
            this.f52753c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super Boolean> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f52752b, this.f52753c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52751a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HttpClient httpClient = this.f52752b;
                String str = this.f52753c;
                io.ktor.client.request.a aVar = new io.ktor.client.request.a();
                HttpRequestKt.url(aVar, str);
                com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(aVar, 5000L);
                aVar.setMethod(HttpMethod.f69424b.getGet());
                HttpStatement httpStatement = new HttpStatement(aVar, httpClient);
                this.f52751a = 1;
                obj = httpStatement.execute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HttpStatusCode status = ((HttpResponse) obj).getStatus();
            HttpStatusCode.a aVar2 = HttpStatusCode.f69446c;
            return Boxing.boxBoolean(status.compareTo(aVar2.getOK()) >= 0 && status.compareTo(aVar2.getBadRequest()) < 0);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt", f = "HttpRequestClient.kt", i = {}, l = {52}, m = "sendPostRequest", n = {}, s = {})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f52754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52755b;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f52754a = obj;
            this.f52755b |= Integer.MIN_VALUE;
            return e.a(null, null, null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendPostRequest$2", f = "HttpRequestClient.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ HttpClient f52757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f52758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f52759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ byte[] f52760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ContentType f52761f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(HttpClient httpClient, String str, String str2, byte[] bArr, ContentType contentType, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f52757b = httpClient;
            this.f52758c = str;
            this.f52759d = str2;
            this.f52760e = bArr;
            this.f52761f = contentType;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super Boolean> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f52757b, this.f52758c, this.f52759d, this.f52760e, this.f52761f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52756a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HttpClient httpClient = this.f52757b;
                String str = this.f52758c;
                final String str2 = this.f52759d;
                byte[] bArr = this.f52760e;
                ContentType contentType = this.f52761f;
                io.ktor.client.request.a aVar = new io.ktor.client.request.a();
                aVar.setMethod(HttpMethod.f69424b.getPost());
                HttpRequestKt.url(aVar, str);
                if (str2 != null && (!kotlin.text.j.isBlank(str2))) {
                    HttpRequestKt.headers(aVar, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.i
                        @Override // oc.l
                        public final Object invoke(Object obj2) {
                            return e.d.a(str2, (x) obj2);
                        }
                    });
                }
                KType kTypeTypeOf = null;
                if (bArr == null) {
                    aVar.setBody(io.ktor.http.content.k.f69630a);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(byte[].class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(byte[].class);
                    } catch (Throwable unused) {
                    }
                    aVar.setBodyType(new ua.a(orCreateKotlinClass, kTypeTypeOf));
                } else if (bArr instanceof OutgoingContent) {
                    aVar.setBody(bArr);
                    aVar.setBodyType(null);
                } else {
                    aVar.setBody(bArr);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(byte[].class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(byte[].class);
                    } catch (Throwable unused2) {
                    }
                    aVar.setBodyType(new ua.a(orCreateKotlinClass2, kTypeTypeOf));
                }
                HttpMessagePropertiesKt.contentType(aVar, contentType);
                com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(aVar, 5000L);
                aVar.setMethod(HttpMethod.f69424b.getPost());
                HttpStatement httpStatement = new HttpStatement(aVar, httpClient);
                this.f52756a = 1;
                obj = httpStatement.execute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HttpStatusCode status = ((HttpResponse) obj).getStatus();
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "HttpClient", "Response status: " + status + " for url: " + this.f52758c, false, 4, null);
            HttpStatusCode.a aVar2 = HttpStatusCode.f69446c;
            return Boxing.boxBoolean(status.compareTo(aVar2.getOK()) >= 0 && status.compareTo(aVar2.getBadRequest()) < 0);
        }

        public static final kotlin.m a(String str, x xVar) {
            xVar.append(HttpHeaders.f69372a.getContentEncoding(), str);
            return kotlin.m.f77947a;
        }
    }

    public static final boolean a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean zMatches = Patterns.WEB_URL.matcher(str).matches();
        if (!zMatches) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "HttpRequestClient", "URL is invalid. " + str, null, false, 12, null);
        }
        return zMatches;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r7) {
        /*
            boolean r0 = r7 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a
            if (r0 == 0) goto L13
            r0 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a) r0
            int r1 = r0.f52750b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52750b = r1
            goto L18
        L13:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f52749a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f52750b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L52
            goto L4b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.moloco.sdk.internal.scheduling.a r7 = com.moloco.sdk.internal.scheduling.b.a()     // Catch: java.lang.Exception -> L52
            kotlin.coroutines.CoroutineContext r7 = r7.getIo()     // Catch: java.lang.Exception -> L52
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$b r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$b     // Catch: java.lang.Exception -> L52
            r4 = 0
            r2.<init>(r5, r6, r4)     // Catch: java.lang.Exception -> L52
            r0.f52750b = r3     // Catch: java.lang.Exception -> L52
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)     // Catch: java.lang.Exception -> L52
            if (r7 != r1) goto L4b
            return r1
        L4b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L52
            boolean r5 = r7.booleanValue()     // Catch: java.lang.Exception -> L52
            goto L53
        L52:
            r5 = 0
        L53:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a(io.ktor.client.HttpClient, java.lang.String, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r12, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull byte[] r14, @org.jetbrains.annotations.NotNull io.ktor.http.ContentType r15, @org.jetbrains.annotations.Nullable java.lang.String r16, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r17) {
        /*
            r0 = r17
            boolean r1 = r0 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c
            if (r1 == 0) goto L15
            r1 = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c) r1
            int r2 = r1.f52755b
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f52755b = r2
            goto L1a
        L15:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f52754a
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r3 = r1.f52755b
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L5b
            goto L54
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L33:
            kotlin.ResultKt.throwOnFailure(r0)
            com.moloco.sdk.internal.scheduling.a r0 = com.moloco.sdk.internal.scheduling.b.a()     // Catch: java.lang.Exception -> L5b
            kotlin.coroutines.CoroutineContext r0 = r0.getIo()     // Catch: java.lang.Exception -> L5b
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$d r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$d     // Catch: java.lang.Exception -> L5b
            r11 = 0
            r5 = r3
            r6 = r12
            r7 = r13
            r8 = r16
            r9 = r14
            r10 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L5b
            r1.f52755b = r4     // Catch: java.lang.Exception -> L5b
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r3, r1)     // Catch: java.lang.Exception -> L5b
            if (r0 != r2) goto L54
            return r2
        L54:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L5b
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L5b
            goto L5c
        L5b:
            r0 = 0
        L5c:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a(io.ktor.client.HttpClient, java.lang.String, byte[], io.ktor.http.ContentType, java.lang.String, jc.c):java.lang.Object");
    }

    public static /* synthetic */ Object a(HttpClient httpClient, String str, byte[] bArr, ContentType contentType, String str2, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return a(httpClient, str, bArr, contentType, str2, cVar);
    }
}

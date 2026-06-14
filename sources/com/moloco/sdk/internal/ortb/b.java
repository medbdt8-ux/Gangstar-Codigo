package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.l0;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.s;
import kotlinx.serialization.json.Json;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements com.moloco.sdk.internal.ortb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Json f48208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.scheduling.a f48209b;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ortb.BidResponseParserImpl$invoke$2", f = "BidResponseParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48210a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48212c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f48212c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super l0> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return b.this.new a(this.f48212c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48210a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Json json = b.this.f48208a;
                String str = this.f48212c;
                json.getSerializersModule();
                return new l0.b(d.a((com.moloco.sdk.internal.ortb.model.e) json.decodeFromString(com.moloco.sdk.internal.ortb.model.e.Companion.serializer(), str)));
            } catch (Exception e10) {
                return new l0.a(e10);
            }
        }
    }

    public b(@NotNull Json json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f48208a = json;
        this.f48209b = com.moloco.sdk.internal.scheduling.b.a();
    }

    @Override // com.moloco.sdk.internal.ortb.a
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super l0> cVar) {
        return BuildersKt.withContext(this.f48209b.getIo(), new a(str, null), cVar);
    }
}

package com.ironsource;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3697s1 {

    /* JADX INFO: renamed from: com.ironsource.s1$a */
    public static final class a implements OutcomeReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jc.c<kotlin.m> f38911a;

        /* JADX WARN: Multi-variable type inference failed */
        a(jc.c<? super kotlin.m> cVar) {
            this.f38911a = cVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(@NotNull Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            jc.c<kotlin.m> cVar = this.f38911a;
            Result.a aVar = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(error)));
        }

        public void onResult(@Nullable Object obj) {
            jc.c<kotlin.m> cVar = this.f38911a;
            Result.a aVar = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
        }
    }

    @RequiresApi(31)
    @NotNull
    public static final OutcomeReceiver a(@NotNull jc.c<? super kotlin.m> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new a(cVar);
    }
}

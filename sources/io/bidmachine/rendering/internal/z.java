package io.bidmachine.rendering.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public abstract class z {
    public static final y a(v9.c cVar, Context context, io.bidmachine.rendering.a repository) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new y(context, repository, cVar);
    }
}

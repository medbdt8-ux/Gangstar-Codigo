package com.ironsource;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import java.io.File;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class T8 implements U8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final U3 f35817a;

    /* JADX WARN: Multi-variable type inference failed */
    public T8() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final Object b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("file does not exists")));
        }
        Drawable drawableCreateFromPath = Drawable.createFromPath(file.getPath());
        if (drawableCreateFromPath != null) {
            return Result.m8231constructorimpl(drawableCreateFromPath);
        }
        Result.a aVar2 = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("failed to create a drawable")));
    }

    private final Object c(String str) {
        InputStream inputStreamA = this.f35817a.a(str);
        try {
            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamA, new File(str).getName());
            CloseableKt.closeFinally(inputStreamA, null);
            if (drawableCreateFromStream != null) {
                return Result.m8231constructorimpl(drawableCreateFromStream);
            }
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("failed to create a drawable")));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamA, th);
                throw th2;
            }
        }
    }

    private final boolean d(String str) {
        return URLUtil.isHttpsUrl(str);
    }

    @Override // com.ironsource.U8
    @NotNull
    public Object a(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return d(url) ? c(url) : b(url);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(e10));
        }
    }

    public T8(@NotNull U3 connectionFactory) {
        Intrinsics.checkNotNullParameter(connectionFactory, "connectionFactory");
        this.f35817a = connectionFactory;
    }

    public /* synthetic */ T8(U3 u32, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? I4.f35092a : u32);
    }
}

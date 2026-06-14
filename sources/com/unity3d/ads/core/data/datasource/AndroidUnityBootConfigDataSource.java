package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.ironsource.D5;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlin.text.c;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AndroidUnityBootConfigDataSource implements UnityBootConfigDataSource {

    @NotNull
    private final Context context;

    public AndroidUnityBootConfigDataSource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource
    @Nullable
    public String getValue(@NotNull String key) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.a aVar = Result.f77513a;
            final String str = key + D5.T;
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            InputStream stream = this.context.getAssets().open("bin/Data/boot.config");
            try {
                Intrinsics.checkNotNullExpressionValue(stream, "stream");
                TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(stream, c.f78271b), 8192), new l() { // from class: com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource$getValue$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return m.f77947a;
                    }

                    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
                    public final void invoke(@NotNull String line) {
                        Intrinsics.checkNotNullParameter(line, "line");
                        if (j.startsWith$default(line, str, false, 2, (Object) null)) {
                            Ref$ObjectRef<String> ref$ObjectRef2 = ref$ObjectRef;
                            ?? Substring = line.substring(str.length());
                            Intrinsics.checkNotNullExpressionValue(Substring, "this as java.lang.String).substring(startIndex)");
                            ref$ObjectRef2.element = Substring;
                        }
                    }
                });
                m mVar = m.f77947a;
                CloseableKt.closeFinally(stream, null);
                objM8231constructorimpl = Result.m8231constructorimpl((String) ref$ObjectRef.element);
            } finally {
            }
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }
}

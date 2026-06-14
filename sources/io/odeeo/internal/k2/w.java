package io.odeeo.internal.k2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72924a = new a(null);

    public static final class a {
        public a() {
        }

        @NotNull
        public final String getResponse(@NotNull InputStream inputStream) {
            BufferedReader bufferedReader;
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            StringBuilder sb2 = new StringBuilder();
            try {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } finally {
                    }
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        } finally {
                        }
                    }
                    kotlin.m mVar = kotlin.m.f77947a;
                    CloseableKt.closeFinally(bufferedReader, null);
                    CloseableKt.closeFinally(inputStreamReader, null);
                    CloseableKt.closeFinally(inputStream, null);
                } catch (Exception e10) {
                    io.odeeo.internal.w1.b.f76269a.i("Error while reading input stream from response", e10);
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
                return string;
            } finally {
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }
}

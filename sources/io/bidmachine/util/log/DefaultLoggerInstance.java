package io.bidmachine.util.log;

import android.util.Log;
import androidx.room.RoomDatabase;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultLoggerInstance implements LoggerInstance {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64941b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64942a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public DefaultLoggerInstance(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f64942a = tag;
    }

    private final String b(Throwable th) {
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sw.toString()");
        return string;
    }

    public static /* synthetic */ void prepareAndLog$default(DefaultLoggerInstance defaultLoggerInstance, int i10, Object obj, oc.a aVar, Throwable th, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareAndLog");
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if ((i11 & 8) != 0) {
            th = null;
        }
        defaultLoggerInstance.f(i10, obj, aVar, th);
    }

    protected final String a(Object obj, oc.a aVar, Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        if (obj != null) {
            sb2.append('[' + obj + "] ");
        }
        if (aVar != null) {
            sb2.append((String) aVar.invoke());
        }
        if (th != null) {
            if (!j.isBlank(sb2)) {
                sb2.append("\n");
            }
            sb2.append(b(th));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    protected final void c(int i10, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() <= 1000) {
            g(i10, this.f64942a, message);
            return;
        }
        int length = (message.length() + RoomDatabase.MAX_BIND_PARAMETER_CNT) / 1000;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str = this.f64942a;
            int i13 = i12 + 1000;
            String strSubstring = message.substring(i12, Math.min(message.length(), i13));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            g(i10, str, strSubstring);
            i11++;
            i12 = i13;
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void d(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        prepareAndLog$default(this, 3, obj, messageBuilder, null, 8, null);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        prepareAndLog$default(this, 6, obj, messageBuilder, null, 8, null);
    }

    protected final void f(int i10, Object obj, oc.a aVar, Throwable th) {
        if (isLoggable(i10)) {
            c(i10, a(obj, aVar, th));
        }
    }

    protected final void g(int i10, String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.println(i10, tag, message);
    }

    public boolean isLoggable(int i10) {
        return true;
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        prepareAndLog$default(this, 5, obj, messageBuilder, null, 8, null);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        prepareAndLog$default(this, 6, obj, null, throwable, 4, null);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        prepareAndLog$default(this, 5, obj, null, throwable, 4, null);
    }
}

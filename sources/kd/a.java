package kd;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okio.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1063a f77486c = new C1063a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f77487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f77488b;

    /* JADX INFO: renamed from: kd.a$a, reason: collision with other inner class name */
    public static final class C1063a {
        public /* synthetic */ C1063a(l lVar) {
            this();
        }

        private C1063a() {
        }
    }

    public a(@NotNull e source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f77487a = source;
        this.f77488b = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    @NotNull
    public final e getSource() {
        return this.f77487a;
    }

    @NotNull
    public final Headers readHeaders() throws IOException {
        Headers.a aVar = new Headers.a();
        while (true) {
            String line = readLine();
            if (line.length() == 0) {
                return aVar.build();
            }
            aVar.addLenient$okhttp(line);
        }
    }

    @NotNull
    public final String readLine() throws IOException {
        String utf8LineStrict = this.f77487a.readUtf8LineStrict(this.f77488b);
        this.f77488b -= (long) utf8LineStrict.length();
        return utf8LineStrict;
    }
}

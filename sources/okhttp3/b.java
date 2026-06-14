package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80494a = a.f80497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f80495b = new a.C1099a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f80496c = new gd.a(null, 1, null);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f80497a = new a();

        /* JADX INFO: renamed from: okhttp3.b$a$a, reason: collision with other inner class name */
        private static final class C1099a implements b {
            @Override // okhttp3.b
            @Nullable
            public Request authenticate(@Nullable n nVar, @NotNull Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return null;
            }
        }

        private a() {
        }
    }

    @Nullable
    Request authenticate(@Nullable n nVar, @NotNull Response response) throws IOException;
}

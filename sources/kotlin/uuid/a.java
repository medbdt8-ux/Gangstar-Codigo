package kotlin.uuid;

import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f78360a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SecureRandom f78361b = new SecureRandom();

    private a() {
    }

    @NotNull
    public final SecureRandom getInstance() {
        return f78361b;
    }
}

package q9;

import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f82004a;

    public e(Shader shader) {
        Intrinsics.checkNotNullParameter(shader, "shader");
        this.f82004a = shader;
    }

    @Override // q9.f
    public Shader a(boolean z10) {
        return this.f82004a;
    }
}

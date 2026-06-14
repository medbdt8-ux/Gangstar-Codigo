package coil.decode;

import androidx.annotation.DrawableRes;
import coil.decode.ImageSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends ImageSource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5484c;

    public i(@NotNull String str, @DrawableRes int i10, int i11) {
        this.f5482a = str;
        this.f5483b = i10;
        this.f5484c = i11;
    }

    public final int getDensity() {
        return this.f5484c;
    }

    @NotNull
    public final String getPackageName() {
        return this.f5482a;
    }

    public final int getResId() {
        return this.f5483b;
    }
}

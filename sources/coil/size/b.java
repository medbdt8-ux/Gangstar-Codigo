package coil.size;

import android.content.Context;
import android.util.DisplayMetrics;
import coil.size.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5822a;

    public b(@NotNull Context context) {
        this.f5822a = context;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f5822a, ((b) obj).f5822a);
    }

    public int hashCode() {
        return this.f5822a.hashCode();
    }

    @Override // coil.size.e
    @Nullable
    public Object size(@NotNull jc.c<? super Size> cVar) {
        DisplayMetrics displayMetrics = this.f5822a.getResources().getDisplayMetrics();
        a.C0125a c0125aDimension = Dimensions.Dimension(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new Size(c0125aDimension, c0125aDimension);
    }
}

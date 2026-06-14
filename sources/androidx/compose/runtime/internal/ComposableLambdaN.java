package androidx.compose.runtime.internal;

import androidx.compose.runtime.ComposeCompilerApi;
import androidx.compose.runtime.Stable;
import oc.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Stable
@ComposeCompilerApi
public interface ComposableLambdaN extends x {
    @Override // oc.x, kotlin.jvm.internal.n
    /* synthetic */ int getArity();

    @Override // oc.x
    /* synthetic */ Object invoke(@NotNull Object... objArr);
}

package dagger.hilt.android.flags;

import android.content.Context;
import dagger.hilt.android.EntryPointAccessors;

/* JADX INFO: loaded from: classes8.dex */
public final class FragmentGetContextFix {

    public interface a {
    }

    public static boolean isFragmentGetContextFixDisabled(Context context) {
        coil.intercept.a.a(EntryPointAccessors.fromApplication(context, a.class));
        throw null;
    }
}

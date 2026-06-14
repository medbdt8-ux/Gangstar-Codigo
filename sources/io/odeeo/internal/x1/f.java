package io.odeeo.internal.x1;

import android.content.Context;
import io.odeeo.internal.k2.r;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface f {

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Context f76302a;

        public a(@Nullable Context context) {
            this.f76302a = context;
        }

        @Override // io.odeeo.internal.x1.f
        public boolean isConnected() {
            Context context = this.f76302a;
            if (context == null) {
                return false;
            }
            return r.f72921a.isNetworkConnected(context);
        }
    }

    boolean isConnected();
}

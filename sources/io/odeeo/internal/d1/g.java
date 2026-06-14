package io.odeeo.internal.d1;

import android.content.Context;
import android.content.res.Resources;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface g {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f71550a;

        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f71550a = context;
        }

        @NotNull
        public final Context getContext() {
            return this.f71550a;
        }

        @Override // io.odeeo.internal.d1.g
        @Nullable
        public Resources getResources() {
            try {
                return this.f71550a.getResources();
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // io.odeeo.internal.d1.g
        @Nullable
        public InputStream openRawResource(int i10) {
            try {
                Resources resources = getResources();
                if (resources != null) {
                    return resources.openRawResource(i10);
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    @Nullable
    Resources getResources();

    @Nullable
    InputStream openRawResource(int i10);
}

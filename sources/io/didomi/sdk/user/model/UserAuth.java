package io.didomi.sdk.user.model;

import android.os.Parcelable;
import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface UserAuth extends Parcelable {

    @NotNull
    public static final a Companion = a.f68123a;

    @NotNull
    public static final String SUFFIX_SEPARATOR = "#";

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f68123a = new a();

        private a() {
        }
    }

    @NotNull
    String getId();
}

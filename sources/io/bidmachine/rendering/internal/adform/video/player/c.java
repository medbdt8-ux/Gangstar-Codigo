package io.bidmachine.rendering.internal.adform.video.player;

import android.content.Context;
import io.bidmachine.rendering.internal.n;
import kotlin.jvm.internal.Intrinsics;
import l9.b;
import m9.a;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f63584a = new c();

    private c() {
    }

    public static final b a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(str, "exo")) {
            n.b("PlayerFactory", "Create player (ExoPlayerImpl)", new Object[0]);
            return new a(context);
        }
        n.b("PlayerFactory", "Create player (MediaPlayerImpl)", new Object[0]);
        return new n9.a(context);
    }
}

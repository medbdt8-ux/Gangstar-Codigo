package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public static final boolean a(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        String id2 = iVar.getUser().getId();
        if (id2 == null) {
            return false;
        }
        double rate = iVar.getRate();
        try {
            if (id2.length() == 36 && !Intrinsics.areEqual(id2, "00000000-0000-0000-0000-000000000000") && rate > 0.0d && rate <= 1.0d) {
                String strSubstring = id2.substring(id2.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return ((double) a(strSubstring)) / 255.0d > rate;
            }
            return true;
        } catch (Exception e10) {
            Log.e("Error while checking user UUID in API event", e10);
            return true;
        }
    }

    private static final int a(String str) {
        return Integer.parseInt(str, kotlin.text.b.checkRadix(16));
    }
}

package com.moloco.sdk.internal.services.proto;

import com.moloco.sdk.UserIntent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.proto.a$a, reason: collision with other inner class name */
    public static final class C0619a {
        public static /* synthetic */ String a(a aVar, UserIntent.UserAdInteractionExt userAdInteractionExt, int i10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeUserAdInteractionExt");
            }
            if ((i11 & 2) != 0) {
                i10 = 10;
            }
            return aVar.a(userAdInteractionExt, i10);
        }
    }

    @NotNull
    String a(@NotNull UserIntent.UserAdInteractionExt userAdInteractionExt, int i10);
}

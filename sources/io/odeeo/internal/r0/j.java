package io.odeeo.internal.r0;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class j extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74633a;

    public j(int i10) {
        this.f74633a = i10;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof j) && ((j) cause).f74633a == 2008) {
                return true;
            }
        }
        return false;
    }

    public j(@Nullable Throwable th, int i10) {
        super(th);
        this.f74633a = i10;
    }

    public j(@Nullable String str, int i10) {
        super(str);
        this.f74633a = i10;
    }

    public j(@Nullable String str, @Nullable Throwable th, int i10) {
        super(str, th);
        this.f74633a = i10;
    }
}

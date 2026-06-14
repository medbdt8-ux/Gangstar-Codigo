package com.google.common.io;

import java.io.Flushable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class Flushables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f27814a = Logger.getLogger(Flushables.class.getName());

    public static void flush(Flushable flushable, boolean z10) throws IOException {
        try {
            flushable.flush();
        } catch (IOException e10) {
            if (!z10) {
                throw e10;
            }
            f27814a.log(Level.WARNING, "IOException thrown while flushing Flushable.", (Throwable) e10);
        }
    }

    public static void flushQuietly(Flushable flushable) {
        try {
            flush(flushable, true);
        } catch (IOException e10) {
            f27814a.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable) e10);
        }
    }
}

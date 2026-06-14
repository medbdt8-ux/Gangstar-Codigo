package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
abstract class h {
    static Executor a() {
        return new i(Executors.newSingleThreadExecutor());
    }
}

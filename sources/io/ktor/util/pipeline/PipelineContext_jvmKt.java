package io.ktor.util.pipeline;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class PipelineContext_jvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f69969a = Intrinsics.areEqual(System.getProperty("io.ktor.internal.disable.sfg"), "true");

    public static final boolean getDISABLE_SFG() {
        return f69969a;
    }
}

package io.ktor.utils.io.core;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PacketKt {
    public static final boolean isEmpty(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return source.exhausted();
    }

    public static /* synthetic */ void isEmpty$annotations(Source source) {
    }

    public static final boolean isNotEmpty(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return !source.exhausted();
    }

    public static /* synthetic */ void isNotEmpty$annotations(Source source) {
    }
}

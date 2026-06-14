package io.ktor.http.content;

import io.ktor.http.content.OutgoingContent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class OutgoingContentKt {
    public static final boolean isEmpty(@NotNull OutgoingContent outgoingContent) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        if (outgoingContent instanceof OutgoingContent.c) {
            return true;
        }
        if (outgoingContent instanceof OutgoingContent.b) {
            return isEmpty(((OutgoingContent.b) outgoingContent).delegate());
        }
        return false;
    }
}

package io.ktor.http.content;

import io.ktor.http.content.OutgoingContent;
import io.ktor.util.ContentEncoder;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CompressedContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel c(OutgoingContent outgoingContent) {
        return ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom();
    }

    @Nullable
    public static final OutgoingContent compressed(@NotNull final OutgoingContent outgoingContent, @NotNull ContentEncoder contentEncoder, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        Intrinsics.checkNotNullParameter(contentEncoder, "contentEncoder");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new f(outgoingContent, new oc.a() { // from class: io.ktor.http.content.b
                @Override // oc.a
                public final Object invoke() {
                    return CompressedContentKt.c(outgoingContent);
                }
            }, contentEncoder, coroutineContext);
        }
        if (outgoingContent instanceof OutgoingContent.e) {
            return new CompressedWriteChannelResponse((OutgoingContent.e) outgoingContent, contentEncoder, coroutineContext);
        }
        if (outgoingContent instanceof OutgoingContent.a) {
            return new f(outgoingContent, new oc.a() { // from class: io.ktor.http.content.c
                @Override // oc.a
                public final Object invoke() {
                    return CompressedContentKt.d(outgoingContent);
                }
            }, contentEncoder, coroutineContext);
        }
        if ((outgoingContent instanceof OutgoingContent.c) || (outgoingContent instanceof OutgoingContent.d)) {
            return null;
        }
        if (outgoingContent instanceof OutgoingContent.b) {
            return compressed(((OutgoingContent.b) outgoingContent).delegate(), contentEncoder, coroutineContext);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ OutgoingContent compressed$default(OutgoingContent outgoingContent, ContentEncoder contentEncoder, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        return compressed(outgoingContent, contentEncoder, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel d(OutgoingContent outgoingContent) {
        return ByteChannelCtorKt.ByteReadChannel$default(((OutgoingContent.a) outgoingContent).bytes(), 0, 0, 6, null);
    }
}

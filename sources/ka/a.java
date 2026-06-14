package ka;

import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeJvmKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.cio.FileChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends OutgoingContent.ReadChannelContent {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f77484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentType f77485c;

    public /* synthetic */ a(File file, ContentType contentType, int i10, l lVar) {
        this(file, (i10 & 2) != 0 ? FileContentTypeJvmKt.defaultForFile(ContentType.f69273f, file) : contentType);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Long getContentLength() {
        return Long.valueOf(this.f77484b.length());
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public ContentType getContentType() {
        return this.f77485c;
    }

    @NotNull
    public final File getFile() {
        return this.f77484b;
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    @NotNull
    public ByteReadChannel readFrom() {
        return FileChannelsKt.readChannel$default(this.f77484b, 0L, 0L, null, 7, null);
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    @NotNull
    public ByteReadChannel readFrom(@NotNull LongRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        return FileChannelsKt.readChannel$default(this.f77484b, range.getFirst(), range.getLast(), null, 4, null);
    }

    public a(@NotNull File file, @NotNull ContentType contentType) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f77484b = file;
        this.f77485c = contentType;
    }
}

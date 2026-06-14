package io.bidmachine.media3.exoplayer.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class v implements ParsingLoadable.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ParsingLoadable.a f60306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f60307b;

    public v(ParsingLoadable.a aVar, @Nullable List<StreamKey> list) {
        this.f60306a = aVar;
        this.f60307b = list;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.ParsingLoadable.a
    public u parse(Uri uri, InputStream inputStream) throws IOException {
        u uVar = (u) this.f60306a.parse(uri, inputStream);
        List list = this.f60307b;
        return (list == null || list.isEmpty()) ? uVar : (u) uVar.copy(this.f60307b);
    }
}

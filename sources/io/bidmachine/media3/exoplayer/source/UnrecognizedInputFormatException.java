package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.ParserException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final ImmutableList<e8.p> sniffFailures;
    public final Uri uri;

    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri) {
        this(str, uri, ImmutableList.of());
    }

    public UnrecognizedInputFormatException(String str, Uri uri, List<? extends e8.p> list) {
        super(str, null, false, 1);
        this.uri = uri;
        this.sniffFailures = ImmutableList.copyOf((Collection) list);
    }
}

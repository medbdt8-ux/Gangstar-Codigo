package io.bidmachine.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ContentMetadataMutations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f58373a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f58374b = new ArrayList();

    private ContentMetadataMutations a(String str, Object obj) {
        this.f58373a.put((String) Assertions.checkNotNull(str), Assertions.checkNotNull(obj));
        this.f58374b.remove(str);
        return this;
    }

    public static ContentMetadataMutations setContentLength(ContentMetadataMutations contentMetadataMutations, long j10) {
        return contentMetadataMutations.set(androidx.media3.datasource.cache.ContentMetadata.KEY_CONTENT_LENGTH, j10);
    }

    public static ContentMetadataMutations setRedirectedUri(ContentMetadataMutations contentMetadataMutations, @Nullable Uri uri) {
        return uri == null ? contentMetadataMutations.remove(androidx.media3.datasource.cache.ContentMetadata.KEY_REDIRECTED_URI) : contentMetadataMutations.set(androidx.media3.datasource.cache.ContentMetadata.KEY_REDIRECTED_URI, uri.toString());
    }

    public Map<String, Object> getEditedValues() {
        HashMap map = new HashMap(this.f58373a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> getRemovedValues() {
        return Collections.unmodifiableList(new ArrayList(this.f58374b));
    }

    public ContentMetadataMutations remove(String str) {
        this.f58374b.add(str);
        this.f58373a.remove(str);
        return this;
    }

    public ContentMetadataMutations set(String str, String str2) {
        return a(str, str2);
    }

    public ContentMetadataMutations set(String str, long j10) {
        return a(str, Long.valueOf(j10));
    }

    public ContentMetadataMutations set(String str, byte[] bArr) {
        return a(str, Arrays.copyOf(bArr, bArr.length));
    }
}

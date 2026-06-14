package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements ContentMetadata {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f25142c = new i(Collections.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f25144b;

    public i() {
        this(Collections.emptyMap());
    }

    private static void a(HashMap map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), c(entry.getValue()));
        }
    }

    private static Map b(Map map, ContentMetadataMutations contentMetadataMutations) {
        HashMap map2 = new HashMap(map);
        e(map2, contentMetadataMutations.getRemovedValues());
        a(map2, contentMetadataMutations.getEditedValues());
        return map2;
    }

    private static byte[] c(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(com.google.common.base.a.f26137c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    private static boolean d(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static void e(HashMap map, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.remove(list.get(i10));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    public final boolean contains(String str) {
        return this.f25144b.containsKey(str);
    }

    public i copyWithMutationsApplied(ContentMetadataMutations contentMetadataMutations) {
        Map mapB = b(this.f25144b, contentMetadataMutations);
        return d(this.f25144b, mapB) ? this : new i(mapB);
    }

    public Set<Map.Entry<String, byte[]>> entrySet() {
        return this.f25144b.entrySet();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        return d(this.f25144b, ((i) obj).f25144b);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    @Nullable
    public final byte[] get(String str, @Nullable byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f25144b.get(str);
        return bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : bArr;
    }

    public int hashCode() {
        if (this.f25143a == 0) {
            int iHashCode = 0;
            for (Map.Entry entry : this.f25144b.entrySet()) {
                iHashCode += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f25143a = iHashCode;
        }
        return this.f25143a;
    }

    public i(Map<String, byte[]> map) {
        this.f25144b = Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    @Nullable
    public final String get(String str, @Nullable String str2) {
        byte[] bArr = (byte[]) this.f25144b.get(str);
        return bArr != null ? new String(bArr, com.google.common.base.a.f26137c) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    public final long get(String str, long j10) {
        byte[] bArr = (byte[]) this.f25144b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j10;
    }
}

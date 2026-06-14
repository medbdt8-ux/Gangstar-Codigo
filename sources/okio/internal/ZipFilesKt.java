package okio.internal;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlin.text.j;
import oc.l;
import oc.p;
import okio.FileSystem;
import okio.Path;
import okio.ZipFileSystem;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ZipFilesKt {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(((c) obj).getCanonicalPath(), ((c) obj2).getCanonicalPath());
        }
    }

    private static final Map a(List list) {
        Path path = Path.Companion.get$default(Path.f81108b, "/", false, 1, (Object) null);
        Map mapMutableMapOf = o0.mutableMapOf(TuplesKt.to(path, new c(path, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        Iterator it = b0.sortedWith(list, new a()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (((c) mapMutableMapOf.put(cVar.getCanonicalPath(), cVar)) == null) {
                while (true) {
                    Path pathParent = cVar.getCanonicalPath().parent();
                    if (pathParent != null) {
                        c cVar2 = (c) mapMutableMapOf.get(pathParent);
                        if (cVar2 != null) {
                            cVar2.getChildren().add(cVar.getCanonicalPath());
                            break;
                        }
                        c cVar3 = new c(pathParent, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                        mapMutableMapOf.put(pathParent, cVar3);
                        cVar3.getChildren().add(cVar.getCanonicalPath());
                        cVar = cVar3;
                        it = it;
                    }
                }
            }
        }
        return mapMutableMapOf;
    }

    private static final String b(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, kotlin.text.b.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    private static final okio.internal.a c(e eVar) throws IOException {
        int shortLe = eVar.readShortLe() & 65535;
        int shortLe2 = eVar.readShortLe() & 65535;
        long shortLe3 = eVar.readShortLe() & 65535;
        if (shortLe3 != (eVar.readShortLe() & 65535) || shortLe != 0 || shortLe2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        eVar.skip(4L);
        return new okio.internal.a(shortLe3, 4294967295L & ((long) eVar.readIntLe()), eVar.readShortLe() & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(e eVar, int i10, p pVar) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int shortLe = eVar.readShortLe() & 65535;
            long shortLe2 = ((long) eVar.readShortLe()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j11 = j10 - ((long) 4);
            if (j11 < shortLe2) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            eVar.require(shortLe2);
            long size = eVar.getBuffer().size();
            pVar.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
            long size2 = (eVar.getBuffer().size() + shortLe2) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + shortLe);
            }
            if (size2 > 0) {
                eVar.getBuffer().skip(size2);
            }
            j10 = j11 - shortLe2;
        }
    }

    @Nullable
    public static final Long dosDateTimeToEpochMillis(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(_ZlibJvmKt.datePartsToEpochMillis(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final c e(final e eVar, c cVar) throws IOException {
        int intLe = eVar.readIntLe();
        if (intLe != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(intLe));
        }
        eVar.skip(2L);
        short shortLe = eVar.readShortLe();
        int i10 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        eVar.skip(18L);
        long shortLe2 = ((long) eVar.readShortLe()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int shortLe3 = eVar.readShortLe() & 65535;
        eVar.skip(shortLe2);
        if (cVar == null) {
            eVar.skip(shortLe3);
            return null;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        d(eVar, shortLe3, new p() { // from class: okio.internal.ZipFilesKt$readOrSkipLocalHeader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return m.f77947a;
            }

            /* JADX WARN: Type inference failed for: r10v11, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r11v4, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r11v7, types: [T, java.lang.Integer] */
            public final void invoke(int i11, long j10) throws IOException {
                if (i11 == 21589) {
                    if (j10 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte b10 = eVar.readByte();
                    boolean z10 = (b10 & 1) == 1;
                    boolean z11 = (b10 & 2) == 2;
                    boolean z12 = (b10 & 4) == 4;
                    e eVar2 = eVar;
                    long j11 = z10 ? 5L : 1L;
                    if (z11) {
                        j11 += 4;
                    }
                    if (z12) {
                        j11 += 4;
                    }
                    if (j10 < j11) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z10) {
                        ref$ObjectRef.element = Integer.valueOf(eVar2.readIntLe());
                    }
                    if (z11) {
                        ref$ObjectRef2.element = Integer.valueOf(eVar.readIntLe());
                    }
                    if (z12) {
                        ref$ObjectRef3.element = Integer.valueOf(eVar.readIntLe());
                    }
                }
            }
        });
        return cVar.copy$okio((Integer) ref$ObjectRef.element, (Integer) ref$ObjectRef2.element, (Integer) ref$ObjectRef3.element);
    }

    private static final okio.internal.a f(e eVar, okio.internal.a aVar) throws IOException {
        eVar.skip(12L);
        int intLe = eVar.readIntLe();
        int intLe2 = eVar.readIntLe();
        long longLe = eVar.readLongLe();
        if (longLe != eVar.readLongLe() || intLe != 0 || intLe2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        eVar.skip(8L);
        return new okio.internal.a(longLe, eVar.readLongLe(), aVar.getCommentByteCount());
    }

    public static final long filetimeToEpochMillis(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd A[Catch: all -> 0x00de, TRY_ENTER, TryCatch #13 {all -> 0x00de, blocks: (B:13:0x0062, B:15:0x006b, B:18:0x007c, B:44:0x00dd, B:47:0x00e1, B:48:0x00e8, B:49:0x00e9), top: B:141:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:3:0x0019, B:5:0x0027, B:6:0x0030, B:10:0x004e, B:12:0x005a, B:67:0x0109, B:61:0x00fd, B:68:0x010a, B:95:0x016a, B:99:0x0179, B:93:0x0165, B:102:0x017c, B:105:0x0188, B:106:0x018f, B:107:0x0190, B:108:0x0193, B:109:0x0194, B:110:0x01ae, B:89:0x015f, B:69:0x011b, B:72:0x0123, B:74:0x0133, B:76:0x013f, B:79:0x0146, B:80:0x014a, B:81:0x0151, B:82:0x0152, B:7:0x0038, B:9:0x0041, B:57:0x00f7), top: B:118:0x0019, inners: #1, #2, #10, #11 }] */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final okio.ZipFileSystem openZip(@org.jetbrains.annotations.NotNull okio.Path r18, @org.jetbrains.annotations.NotNull okio.FileSystem r19, @org.jetbrains.annotations.NotNull oc.l r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ZipFilesKt.openZip(okio.Path, okio.FileSystem, oc.l):okio.ZipFileSystem");
    }

    public static /* synthetic */ ZipFileSystem openZip$default(Path path, FileSystem fileSystem, l lVar, int i10, Object obj) throws IOException {
        if ((i10 & 4) != 0) {
            lVar = new l() { // from class: okio.internal.ZipFilesKt.openZip.1
                @Override // oc.l
                @NotNull
                public final Boolean invoke(@NotNull c it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            };
        }
        return openZip(path, fileSystem, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final c readCentralDirectoryZipEntry(@NotNull final e eVar) throws IOException {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        int intLe = eVar.readIntLe();
        if (intLe != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(intLe));
        }
        eVar.skip(4L);
        short shortLe = eVar.readShortLe();
        int i10 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        int shortLe2 = eVar.readShortLe() & 65535;
        int shortLe3 = eVar.readShortLe() & 65535;
        int shortLe4 = eVar.readShortLe() & 65535;
        long intLe2 = ((long) eVar.readIntLe()) & 4294967295L;
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = ((long) eVar.readIntLe()) & 4294967295L;
        final Ref$LongRef ref$LongRef2 = new Ref$LongRef();
        ref$LongRef2.element = ((long) eVar.readIntLe()) & 4294967295L;
        int shortLe5 = eVar.readShortLe() & 65535;
        int shortLe6 = eVar.readShortLe() & 65535;
        int shortLe7 = eVar.readShortLe() & 65535;
        eVar.skip(8L);
        final Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        ref$LongRef3.element = ((long) eVar.readIntLe()) & 4294967295L;
        String utf8 = eVar.readUtf8(shortLe5);
        if (j.contains$default((CharSequence) utf8, (char) 0, false, 2, (Object) null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = ref$LongRef2.element == 4294967295L ? 8 : 0L;
        if (ref$LongRef.element == 4294967295L) {
            j10 += (long) 8;
        }
        if (ref$LongRef3.element == 4294967295L) {
            j10 += (long) 8;
        }
        final long j11 = j10;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        d(eVar, shortLe6, new p() { // from class: okio.internal.ZipFilesKt.readCentralDirectoryZipEntry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return m.f77947a;
            }

            public final void invoke(int i11, long j12) throws IOException {
                if (i11 != 1) {
                    if (i11 != 10) {
                        return;
                    }
                    if (j12 < 4) {
                        throw new IOException("bad zip: NTFS extra too short");
                    }
                    eVar.skip(4L);
                    final e eVar2 = eVar;
                    final Ref$ObjectRef<Long> ref$ObjectRef4 = ref$ObjectRef;
                    final Ref$ObjectRef<Long> ref$ObjectRef5 = ref$ObjectRef2;
                    final Ref$ObjectRef<Long> ref$ObjectRef6 = ref$ObjectRef3;
                    ZipFilesKt.d(eVar2, (int) (j12 - 4), new p() { // from class: okio.internal.ZipFilesKt.readCentralDirectoryZipEntry.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // oc.p
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                            invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                            return m.f77947a;
                        }

                        /* JADX WARN: Type inference failed for: r4v12, types: [T, java.lang.Long] */
                        /* JADX WARN: Type inference failed for: r4v6, types: [T, java.lang.Long] */
                        /* JADX WARN: Type inference failed for: r4v9, types: [T, java.lang.Long] */
                        public final void invoke(int i12, long j13) throws IOException {
                            if (i12 == 1) {
                                Ref$ObjectRef<Long> ref$ObjectRef7 = ref$ObjectRef4;
                                if (ref$ObjectRef7.element != null) {
                                    throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                                }
                                if (j13 != 24) {
                                    throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                                }
                                ref$ObjectRef7.element = Long.valueOf(eVar2.readLongLe());
                                ref$ObjectRef5.element = Long.valueOf(eVar2.readLongLe());
                                ref$ObjectRef6.element = Long.valueOf(eVar2.readLongLe());
                            }
                        }
                    });
                    return;
                }
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                if (ref$BooleanRef2.element) {
                    throw new IOException("bad zip: zip64 extra repeated");
                }
                ref$BooleanRef2.element = true;
                if (j12 < j11) {
                    throw new IOException("bad zip: zip64 extra too short");
                }
                Ref$LongRef ref$LongRef4 = ref$LongRef2;
                long longLe = ref$LongRef4.element;
                if (longLe == 4294967295L) {
                    longLe = eVar.readLongLe();
                }
                ref$LongRef4.element = longLe;
                Ref$LongRef ref$LongRef5 = ref$LongRef;
                ref$LongRef5.element = ref$LongRef5.element == 4294967295L ? eVar.readLongLe() : 0L;
                Ref$LongRef ref$LongRef6 = ref$LongRef3;
                ref$LongRef6.element = ref$LongRef6.element == 4294967295L ? eVar.readLongLe() : 0L;
            }
        });
        if (j11 <= 0 || ref$BooleanRef.element) {
            return new c(Path.Companion.get$default(Path.f81108b, "/", false, 1, (Object) null).resolve(utf8), j.endsWith$default(utf8, "/", false, 2, (Object) null), eVar.readUtf8(shortLe7), intLe2, ref$LongRef.element, ref$LongRef2.element, shortLe2, ref$LongRef3.element, shortLe4, shortLe3, (Long) ref$ObjectRef.element, (Long) ref$ObjectRef2.element, (Long) ref$ObjectRef3.element, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    @NotNull
    public static final c readLocalHeader(@NotNull e eVar, @NotNull c centralDirectoryZipEntry) throws IOException {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        c cVarE = e(eVar, centralDirectoryZipEntry);
        Intrinsics.checkNotNull(cVarE);
        return cVarE;
    }

    public static final void skipLocalHeader(@NotNull e eVar) throws IOException {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        e(eVar, null);
    }
}

package ld;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.webkit.ProxyConfig;
import com.ironsource.Fb;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Header;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import okio.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f79785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Header[] f79786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f79787c;

    /* JADX INFO: renamed from: ld.a$a, reason: collision with other inner class name */
    public static final class C1080a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f79788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f79789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f79790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final okio.e f79791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Header[] f79792e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f79793f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f79794g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f79795h;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C1080a(@NotNull z source, int i10) {
            this(source, i10, 0, 4, null);
            Intrinsics.checkNotNullParameter(source, "source");
        }

        private final void a() {
            int i10 = this.f79789b;
            int i11 = this.f79795h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            n.fill$default(this.f79792e, (Object) null, 0, 0, 6, (Object) null);
            this.f79793f = this.f79792e.length - 1;
            this.f79794g = 0;
            this.f79795h = 0;
        }

        private final int c(int i10) {
            return this.f79793f + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f79792e.length;
                while (true) {
                    length--;
                    i11 = this.f79793f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    Header header = this.f79792e[length];
                    Intrinsics.checkNotNull(header);
                    int i13 = header.f80797c;
                    i10 -= i13;
                    this.f79795h -= i13;
                    this.f79794g--;
                    i12++;
                }
                Header[] headerArr = this.f79792e;
                System.arraycopy(headerArr, i11 + 1, headerArr, i11 + 1 + i12, this.f79794g);
                this.f79793f += i12;
            }
            return i12;
        }

        private final ByteString e(int i10) throws IOException {
            if (g(i10)) {
                return a.f79785a.getSTATIC_HEADER_TABLE()[i10].f80795a;
            }
            int iC = c(i10 - a.f79785a.getSTATIC_HEADER_TABLE().length);
            if (iC >= 0) {
                Header[] headerArr = this.f79792e;
                if (iC < headerArr.length) {
                    Header header = headerArr[iC];
                    Intrinsics.checkNotNull(header);
                    return header.f80795a;
                }
            }
            throw new IOException(Intrinsics.stringPlus("Header index too large ", Integer.valueOf(i10 + 1)));
        }

        private final void f(int i10, Header header) {
            this.f79790c.add(header);
            int i11 = header.f80797c;
            if (i10 != -1) {
                Header header2 = this.f79792e[c(i10)];
                Intrinsics.checkNotNull(header2);
                i11 -= header2.f80797c;
            }
            int i12 = this.f79789b;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f79795h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f79794g + 1;
                Header[] headerArr = this.f79792e;
                if (i13 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.f79793f = this.f79792e.length - 1;
                    this.f79792e = headerArr2;
                }
                int i14 = this.f79793f;
                this.f79793f = i14 - 1;
                this.f79792e[i14] = header;
                this.f79794g++;
            } else {
                this.f79792e[i10 + c(i10) + iD] = header;
            }
            this.f79795h += i11;
        }

        private final boolean g(int i10) {
            return i10 >= 0 && i10 <= a.f79785a.getSTATIC_HEADER_TABLE().length - 1;
        }

        private final int h() {
            return Util.and(this.f79791d.readByte(), 255);
        }

        private final void i(int i10) throws IOException {
            if (g(i10)) {
                this.f79790c.add(a.f79785a.getSTATIC_HEADER_TABLE()[i10]);
                return;
            }
            int iC = c(i10 - a.f79785a.getSTATIC_HEADER_TABLE().length);
            if (iC >= 0) {
                Header[] headerArr = this.f79792e;
                if (iC < headerArr.length) {
                    List list = this.f79790c;
                    Header header = headerArr[iC];
                    Intrinsics.checkNotNull(header);
                    list.add(header);
                    return;
                }
            }
            throw new IOException(Intrinsics.stringPlus("Header index too large ", Integer.valueOf(i10 + 1)));
        }

        private final void j(int i10) {
            f(-1, new Header(e(i10), readByteString()));
        }

        private final void k() {
            f(-1, new Header(a.f79785a.checkLowercase(readByteString()), readByteString()));
        }

        private final void l(int i10) throws IOException {
            this.f79790c.add(new Header(e(i10), readByteString()));
        }

        private final void m() throws IOException {
            this.f79790c.add(new Header(a.f79785a.checkLowercase(readByteString()), readByteString()));
        }

        @NotNull
        public final List<Header> getAndResetHeaderList() {
            List<Header> list = b0.toList(this.f79790c);
            this.f79790c.clear();
            return list;
        }

        public final int maxDynamicTableByteCount() {
            return this.f79789b;
        }

        @NotNull
        public final ByteString readByteString() throws IOException {
            int iH = h();
            boolean z10 = (iH & 128) == 128;
            long j10 = readInt(iH, 127);
            if (!z10) {
                return this.f79791d.readByteString(j10);
            }
            Buffer buffer = new Buffer();
            e.f79847a.decode(this.f79791d, j10, buffer);
            return buffer.readByteString();
        }

        public final void readHeaders() throws IOException {
            while (!this.f79791d.exhausted()) {
                int iAnd = Util.and(this.f79791d.readByte(), 255);
                if (iAnd == 128) {
                    throw new IOException("index == 0");
                }
                if ((iAnd & 128) == 128) {
                    i(readInt(iAnd, 127) - 1);
                } else if (iAnd == 64) {
                    k();
                } else if ((iAnd & 64) == 64) {
                    j(readInt(iAnd, 63) - 1);
                } else if ((iAnd & 32) == 32) {
                    int i10 = readInt(iAnd, 31);
                    this.f79789b = i10;
                    if (i10 < 0 || i10 > this.f79788a) {
                        throw new IOException(Intrinsics.stringPlus("Invalid dynamic table size update ", Integer.valueOf(this.f79789b)));
                    }
                    a();
                } else if (iAnd == 16 || iAnd == 0) {
                    m();
                } else {
                    l(readInt(iAnd, 15) - 1);
                }
            }
        }

        public final int readInt(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int iH = h();
                if ((iH & 128) == 0) {
                    return i11 + (iH << i13);
                }
                i11 += (iH & 127) << i13;
                i13 += 7;
            }
        }

        public C1080a(@NotNull z source, int i10, int i11) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f79788a = i10;
            this.f79789b = i11;
            this.f79790c = new ArrayList();
            this.f79791d = Okio.buffer(source);
            this.f79792e = new Header[8];
            this.f79793f = r2.length - 1;
        }

        public /* synthetic */ C1080a(z zVar, int i10, int i11, int i12, l lVar) {
            this(zVar, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f79797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Buffer f79798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f79799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f79800e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f79801f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Header[] f79802g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f79803h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f79804i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f79805j;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(int i10, @NotNull Buffer out) {
            this(i10, false, out, 2, null);
            Intrinsics.checkNotNullParameter(out, "out");
        }

        private final void a() {
            int i10 = this.f79801f;
            int i11 = this.f79805j;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            n.fill$default(this.f79802g, (Object) null, 0, 0, 6, (Object) null);
            this.f79803h = this.f79802g.length - 1;
            this.f79804i = 0;
            this.f79805j = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f79802g.length;
                while (true) {
                    length--;
                    i11 = this.f79803h;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    Header header = this.f79802g[length];
                    Intrinsics.checkNotNull(header);
                    i10 -= header.f80797c;
                    int i13 = this.f79805j;
                    Header header2 = this.f79802g[length];
                    Intrinsics.checkNotNull(header2);
                    this.f79805j = i13 - header2.f80797c;
                    this.f79804i--;
                    i12++;
                }
                Header[] headerArr = this.f79802g;
                System.arraycopy(headerArr, i11 + 1, headerArr, i11 + 1 + i12, this.f79804i);
                Header[] headerArr2 = this.f79802g;
                int i14 = this.f79803h;
                Arrays.fill(headerArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f79803h += i12;
            }
            return i12;
        }

        private final void d(Header header) {
            int i10 = header.f80797c;
            int i11 = this.f79801f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f79805j + i10) - i11);
            int i12 = this.f79804i + 1;
            Header[] headerArr = this.f79802g;
            if (i12 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.f79803h = this.f79802g.length - 1;
                this.f79802g = headerArr2;
            }
            int i13 = this.f79803h;
            this.f79803h = i13 - 1;
            this.f79802g[i13] = header;
            this.f79804i++;
            this.f79805j += i10;
        }

        public final void resizeHeaderTable(int i10) {
            this.f79796a = i10;
            int iMin = Math.min(i10, 16384);
            int i11 = this.f79801f;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.f79799d = Math.min(this.f79799d, iMin);
            }
            this.f79800e = true;
            this.f79801f = iMin;
            a();
        }

        public final void writeByteString(@NotNull ByteString data) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.f79797b) {
                e eVar = e.f79847a;
                if (eVar.encodedLength(data) < data.size()) {
                    Buffer buffer = new Buffer();
                    eVar.encode(data, buffer);
                    ByteString byteString = buffer.readByteString();
                    writeInt(byteString.size(), 127, 128);
                    this.f79798c.write(byteString);
                    return;
                }
            }
            writeInt(data.size(), 127, 0);
            this.f79798c.write(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void writeHeaders(@org.jetbrains.annotations.NotNull java.util.List<okhttp3.internal.http2.Header> r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 265
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ld.a.b.writeHeaders(java.util.List):void");
        }

        public final void writeInt(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f79798c.writeByte(i10 | i12);
                return;
            }
            this.f79798c.writeByte(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f79798c.writeByte(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f79798c.writeByte(i13);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Buffer out) {
            this(0, false, out, 3, null);
            Intrinsics.checkNotNullParameter(out, "out");
        }

        public b(int i10, boolean z10, @NotNull Buffer out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.f79796a = i10;
            this.f79797b = z10;
            this.f79798c = out;
            this.f79799d = Integer.MAX_VALUE;
            this.f79801f = i10;
            this.f79802g = new Header[8];
            this.f79803h = r2.length - 1;
        }

        public /* synthetic */ b(int i10, boolean z10, Buffer buffer, int i11, l lVar) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, buffer);
        }
    }

    static {
        a aVar = new a();
        f79785a = aVar;
        Header header = new Header(Header.f80794j, "");
        ByteString byteString = Header.f80791g;
        Header header2 = new Header(byteString, "GET");
        Header header3 = new Header(byteString, "POST");
        ByteString byteString2 = Header.f80792h;
        Header header4 = new Header(byteString2, "/");
        Header header5 = new Header(byteString2, "/index.html");
        ByteString byteString3 = Header.f80793i;
        Header header6 = new Header(byteString3, ProxyConfig.MATCH_HTTP);
        Header header7 = new Header(byteString3, "https");
        ByteString byteString4 = Header.f80790f;
        f79786b = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header(DownloadModel.ETAG, ""), new Header("expect", ""), new Header("expires", ""), new Header(TypedValues.TransitionType.S_FROM, ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header(ToolBar.REFRESH, ""), new Header("retry-after", ""), new Header(Fb.f34921a, ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        f79787c = aVar.a();
    }

    private a() {
    }

    private final Map a() {
        Header[] headerArr = f79786b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            Header[] headerArr2 = f79786b;
            if (!linkedHashMap.containsKey(headerArr2[i10].f80795a)) {
                linkedHashMap.put(headerArr2[i10].f80795a, Integer.valueOf(i10));
            }
            i10 = i11;
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    @NotNull
    public final ByteString checkLowercase(@NotNull ByteString name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = name.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            byte b10 = name.getByte(i10);
            if (65 <= b10 && b10 <= 90) {
                throw new IOException(Intrinsics.stringPlus("PROTOCOL_ERROR response malformed: mixed case name: ", name.utf8()));
            }
            i10 = i11;
        }
        return name;
    }

    @NotNull
    public final Map<ByteString, Integer> getNAME_TO_FIRST_INDEX() {
        return f79787c;
    }

    @NotNull
    public final Header[] getSTATIC_HEADER_TABLE() {
        return f79786b;
    }
}

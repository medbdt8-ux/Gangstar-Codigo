package r3;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f82109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f82111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f82112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f82113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f82114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f82115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f82116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f82117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f82118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f82119k;

    public b(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1, 0);
    }

    public List<byte[]> getByteSegments() {
        return this.f82112d;
    }

    public String getECLevel() {
        return this.f82113e;
    }

    public Integer getErasures() {
        return this.f82115g;
    }

    public Integer getErrorsCorrected() {
        return this.f82114f;
    }

    public int getNumBits() {
        return this.f82110b;
    }

    public Object getOther() {
        return this.f82116h;
    }

    public byte[] getRawBytes() {
        return this.f82109a;
    }

    public int getStructuredAppendParity() {
        return this.f82117i;
    }

    public int getStructuredAppendSequenceNumber() {
        return this.f82118j;
    }

    public int getSymbologyModifier() {
        return this.f82119k;
    }

    public String getText() {
        return this.f82111c;
    }

    public boolean hasStructuredAppend() {
        return this.f82117i >= 0 && this.f82118j >= 0;
    }

    public void setErasures(Integer num) {
        this.f82115g = num;
    }

    public void setErrorsCorrected(Integer num) {
        this.f82114f = num;
    }

    public void setNumBits(int i10) {
        this.f82110b = i10;
    }

    public void setOther(Object obj) {
        this.f82116h = obj;
    }

    public b(byte[] bArr, String str, List<byte[]> list, String str2, int i10) {
        this(bArr, str, list, str2, -1, -1, i10);
    }

    public b(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11) {
        this(bArr, str, list, str2, i10, i11, 0);
    }

    public b(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11, int i12) {
        this.f82109a = bArr;
        this.f82110b = bArr == null ? 0 : bArr.length * 8;
        this.f82111c = str;
        this.f82112d = list;
        this.f82113e = str2;
        this.f82117i = i11;
        this.f82118j = i10;
        this.f82119k = i12;
    }
}

package u3;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f82714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f82716c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f82718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f82719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f82720g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f82724k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82717d = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f82721h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f82722i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82723j = -1;

    public String getAddressee() {
        return this.f82719f;
    }

    public int getChecksum() {
        return this.f82723j;
    }

    public String getFileId() {
        return this.f82715b;
    }

    public String getFileName() {
        return this.f82720g;
    }

    public long getFileSize() {
        return this.f82721h;
    }

    @Deprecated
    public int[] getOptionalData() {
        return this.f82724k;
    }

    public int getSegmentCount() {
        return this.f82717d;
    }

    public int getSegmentIndex() {
        return this.f82714a;
    }

    public String getSender() {
        return this.f82718e;
    }

    public long getTimestamp() {
        return this.f82722i;
    }

    public boolean isLastSegment() {
        return this.f82716c;
    }

    public void setAddressee(String str) {
        this.f82719f = str;
    }

    public void setChecksum(int i10) {
        this.f82723j = i10;
    }

    public void setFileId(String str) {
        this.f82715b = str;
    }

    public void setFileName(String str) {
        this.f82720g = str;
    }

    public void setFileSize(long j10) {
        this.f82721h = j10;
    }

    public void setLastSegment(boolean z10) {
        this.f82716c = z10;
    }

    @Deprecated
    public void setOptionalData(int[] iArr) {
        this.f82724k = iArr;
    }

    public void setSegmentCount(int i10) {
        this.f82717d = i10;
    }

    public void setSegmentIndex(int i10) {
        this.f82714a = i10;
    }

    public void setSender(String str) {
        this.f82718e = str;
    }

    public void setTimestamp(long j10) {
        this.f82722i = j10;
    }
}

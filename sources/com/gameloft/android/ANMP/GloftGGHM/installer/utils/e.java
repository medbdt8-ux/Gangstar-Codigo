package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f20241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f20242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f20244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f20245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f20250m;

    public e() {
        this.f20238a = "";
        this.f20239b = "";
        this.f20240c = "";
        this.f20241d = 0L;
        this.f20242e = 0L;
        this.f20243f = 0;
        this.f20244g = 0L;
        this.f20245h = 0L;
        this.f20246i = 0L;
        this.f20247j = 0;
        this.f20248k = "";
        this.f20250m = "";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f20239b.equals(eVar.f20239b) && this.f20238a.equals(eVar.f20238a);
    }

    public long getChecksum() {
        return this.f20242e;
    }

    public String getFolder() {
        return this.f20238a;
    }

    public int getID() {
        return this.f20247j;
    }

    public long getLength() {
        return this.f20241d;
    }

    public String getMD5() {
        return this.f20250m;
    }

    public String getName() {
        return this.f20239b;
    }

    public long getOffset() {
        return this.f20244g;
    }

    public long getOffsetInNewFile() {
        return this.f20245h;
    }

    public long getOffsetInOldFile() {
        return this.f20246i;
    }

    public String getURL() {
        return this.f20248k;
    }

    public long getUnsplittedLength() {
        return this.f20249l;
    }

    public int getZipLength() {
        return this.f20243f;
    }

    public String getZipName() {
        return this.f20240c;
    }

    public int hashCode() {
        return (this.f20238a + this.f20239b).hashCode();
    }

    public void setChecksum(long j10) {
        this.f20242e = j10;
    }

    public void setFolder(String str) {
        this.f20238a = str;
    }

    public void setID(int i10) {
        this.f20247j = i10;
    }

    public void setLength(long j10) {
        this.f20241d = j10;
    }

    public void setMD5(String str) {
        this.f20250m = str;
    }

    public void setName(String str) {
        this.f20239b = str;
    }

    public void setOffset(long j10) {
        this.f20244g = j10;
    }

    public void setOffsetInNewFile(long j10) {
        this.f20245h = j10;
    }

    public void setOffsetInOldFile(long j10) {
        this.f20246i = j10;
    }

    public void setURL(String str) {
        this.f20248k = str;
    }

    public void setUnsplittedLength(long j10) {
        this.f20249l = j10;
    }

    public void setZipLength(int i10) {
        this.f20243f = i10;
    }

    public void setZipName(String str) {
        this.f20240c = str;
    }

    public e(String str, String str2, String str3, long j10, long j11, int i10, int i11, long j12, long j13, int i12) {
        this.f20238a = str;
        this.f20239b = str2;
        this.f20240c = str3;
        this.f20241d = j10;
        this.f20242e = j11;
        this.f20243f = i10;
        this.f20244g = i11;
        this.f20245h = j12;
        this.f20246i = j13;
        this.f20247j = i12;
        this.f20248k = "";
    }

    public e(String str, String str2, String str3, long j10, long j11, int i10, int i11, long j12, long j13, int i12, String str4) {
        this.f20238a = str;
        this.f20239b = str2;
        this.f20240c = str3;
        this.f20241d = j10;
        this.f20242e = j11;
        this.f20243f = i10;
        this.f20244g = i11;
        this.f20245h = j12;
        this.f20246i = j13;
        this.f20247j = i12;
        this.f20248k = str4;
    }
}

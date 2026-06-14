package com.google.zxing.datamatrix.encoder;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SymbolShapeHint f30627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.c f30628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.zxing.c f30629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f30630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f30631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SymbolInfo f30633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30634i;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f30626a = sb2.toString();
        this.f30627b = SymbolShapeHint.FORCE_NONE;
        this.f30630e = new StringBuilder(str.length());
        this.f30632g = -1;
    }

    private int a() {
        return this.f30626a.length() - this.f30634i;
    }

    public int getCodewordCount() {
        return this.f30630e.length();
    }

    public StringBuilder getCodewords() {
        return this.f30630e;
    }

    public char getCurrent() {
        return this.f30626a.charAt(this.f30631f);
    }

    public char getCurrentChar() {
        return this.f30626a.charAt(this.f30631f);
    }

    public String getMessage() {
        return this.f30626a;
    }

    public int getNewEncoding() {
        return this.f30632g;
    }

    public int getRemainingCharacters() {
        return a() - this.f30631f;
    }

    public SymbolInfo getSymbolInfo() {
        return this.f30633h;
    }

    public boolean hasMoreCharacters() {
        return this.f30631f < a();
    }

    public void resetEncoderSignal() {
        this.f30632g = -1;
    }

    public void resetSymbolInfo() {
        this.f30633h = null;
    }

    public void setSizeConstraints(com.google.zxing.c cVar, com.google.zxing.c cVar2) {
        this.f30628c = cVar;
        this.f30629d = cVar2;
    }

    public void setSkipAtEnd(int i10) {
        this.f30634i = i10;
    }

    public void setSymbolShape(SymbolShapeHint symbolShapeHint) {
        this.f30627b = symbolShapeHint;
    }

    public void signalEncoderChange(int i10) {
        this.f30632g = i10;
    }

    public void updateSymbolInfo() {
        updateSymbolInfo(getCodewordCount());
    }

    public void writeCodeword(char c10) {
        this.f30630e.append(c10);
    }

    public void writeCodewords(String str) {
        this.f30630e.append(str);
    }

    public void updateSymbolInfo(int i10) {
        SymbolInfo symbolInfo = this.f30633h;
        if (symbolInfo == null || i10 > symbolInfo.getDataCapacity()) {
            this.f30633h = SymbolInfo.lookup(i10, this.f30627b, this.f30628c, this.f30629d, true);
        }
    }
}

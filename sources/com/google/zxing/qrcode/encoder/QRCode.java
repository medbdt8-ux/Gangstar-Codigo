package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;

/* JADX INFO: loaded from: classes7.dex */
public final class QRCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Mode f30875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ErrorCorrectionLevel f30876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Version f30877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30878d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f30879e;

    public static boolean isValidMaskPattern(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public ErrorCorrectionLevel getECLevel() {
        return this.f30876b;
    }

    public int getMaskPattern() {
        return this.f30878d;
    }

    public b getMatrix() {
        return this.f30879e;
    }

    public Mode getMode() {
        return this.f30875a;
    }

    public Version getVersion() {
        return this.f30877c;
    }

    public void setECLevel(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f30876b = errorCorrectionLevel;
    }

    public void setMaskPattern(int i10) {
        this.f30878d = i10;
    }

    public void setMatrix(b bVar) {
        this.f30879e = bVar;
    }

    public void setMode(Mode mode) {
        this.f30875a = mode;
    }

    public void setVersion(Version version) {
        this.f30877c = version;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f30875a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f30876b);
        sb2.append("\n version: ");
        sb2.append(this.f30877c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f30878d);
        if (this.f30879e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f30879e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}

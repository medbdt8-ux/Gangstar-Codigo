package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f30494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f30495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f30496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f30497e;

    i(double d10, double d11, double d12, String str) {
        super(ParsedResultType.GEO);
        this.f30494b = d10;
        this.f30495c = d11;
        this.f30496d = d12;
        this.f30497e = str;
    }

    public double getAltitude() {
        return this.f30496d;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.f30494b);
        sb2.append(", ");
        sb2.append(this.f30495c);
        if (this.f30496d > 0.0d) {
            sb2.append(", ");
            sb2.append(this.f30496d);
            sb2.append('m');
        }
        if (this.f30497e != null) {
            sb2.append(" (");
            sb2.append(this.f30497e);
            sb2.append(')');
        }
        return sb2.toString();
    }

    public String getGeoURI() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("geo:");
        sb2.append(this.f30494b);
        sb2.append(',');
        sb2.append(this.f30495c);
        if (this.f30496d > 0.0d) {
            sb2.append(',');
            sb2.append(this.f30496d);
        }
        if (this.f30497e != null) {
            sb2.append('?');
            sb2.append(this.f30497e);
        }
        return sb2.toString();
    }

    public double getLatitude() {
        return this.f30494b;
    }

    public double getLongitude() {
        return this.f30495c;
    }

    public String getQuery() {
        return this.f30497e;
    }
}

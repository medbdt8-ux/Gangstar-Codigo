package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f81731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f81734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final char f81735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f81736j;

    public o(String str, String str2, String str3, String str4, String str5, String str6, int i10, char c10, String str7) {
        super(ParsedResultType.VIN);
        this.f81728b = str;
        this.f81729c = str2;
        this.f81730d = str3;
        this.f81731e = str4;
        this.f81732f = str5;
        this.f81733g = str6;
        this.f81734h = i10;
        this.f81735i = c10;
        this.f81736j = str7;
    }

    public String getCountryCode() {
        return this.f81732f;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.f81729c);
        sb2.append(' ');
        sb2.append(this.f81730d);
        sb2.append(' ');
        sb2.append(this.f81731e);
        sb2.append('\n');
        String str = this.f81732f;
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(this.f81734h);
        sb2.append(' ');
        sb2.append(this.f81735i);
        sb2.append(' ');
        sb2.append(this.f81736j);
        sb2.append('\n');
        return sb2.toString();
    }

    public int getModelYear() {
        return this.f81734h;
    }

    public char getPlantCode() {
        return this.f81735i;
    }

    public String getSequentialNumber() {
        return this.f81736j;
    }

    public String getVIN() {
        return this.f81728b;
    }

    public String getVehicleAttributes() {
        return this.f81733g;
    }

    public String getVehicleDescriptorSection() {
        return this.f81730d;
    }

    public String getVehicleIdentifierSection() {
        return this.f81731e;
    }

    public String getWorldManufacturerID() {
        return this.f81729c;
    }
}

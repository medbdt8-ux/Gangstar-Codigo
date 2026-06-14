package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;
import com.vungle.ads.internal.signals.SignalManager;
import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ParsedResult {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f81687m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long[] f81688n = {604800000, SignalManager.TWENTY_FOUR_HOURS_MILLIS, 3600000, 60000, 1000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f81689o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f81691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f81692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f81694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String[] f81697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f81698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f81699k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f81700l;

    public b(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d10, double d11) {
        super(ParsedResultType.CALENDAR);
        this.f81690b = str;
        try {
            long jB = b(str2);
            this.f81691c = jB;
            if (str3 == null) {
                long jD = d(str4);
                this.f81693e = jD < 0 ? -1L : jB + jD;
            } else {
                try {
                    this.f81693e = b(str3);
                } catch (ParseException e10) {
                    throw new IllegalArgumentException(e10.toString());
                }
            }
            boolean z10 = false;
            this.f81692d = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z10 = true;
            }
            this.f81694f = z10;
            this.f81695g = str5;
            this.f81696h = str6;
            this.f81697i = strArr;
            this.f81698j = str7;
            this.f81699k = d10;
            this.f81700l = d11;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    private static String a(boolean z10, long j10) {
        if (j10 < 0) {
            return null;
        }
        return (z10 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j10));
    }

    private static long b(String str) throws ParseException {
        if (!f81689o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return c(str);
        }
        long jC = c(str.substring(0, 15));
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long j10 = jC + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(j10));
        return j10 + ((long) gregorianCalendar.get(16));
    }

    private static long c(String str) {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    private static long d(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f81687m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j10 = 0;
        int i10 = 0;
        while (true) {
            long[] jArr = f81688n;
            if (i10 >= jArr.length) {
                return j10;
            }
            int i11 = i10 + 1;
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                j10 += jArr[i10] * ((long) Integer.parseInt(strGroup));
            }
            i10 = i11;
        }
    }

    public String[] getAttendees() {
        return this.f81697i;
    }

    public String getDescription() {
        return this.f81698j;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(100);
        ParsedResult.maybeAppend(this.f81690b, sb2);
        ParsedResult.maybeAppend(a(this.f81692d, this.f81691c), sb2);
        ParsedResult.maybeAppend(a(this.f81694f, this.f81693e), sb2);
        ParsedResult.maybeAppend(this.f81695g, sb2);
        ParsedResult.maybeAppend(this.f81696h, sb2);
        ParsedResult.maybeAppend(this.f81697i, sb2);
        ParsedResult.maybeAppend(this.f81698j, sb2);
        return sb2.toString();
    }

    @Deprecated
    public Date getEnd() {
        if (this.f81693e < 0) {
            return null;
        }
        return new Date(this.f81693e);
    }

    public long getEndTimestamp() {
        return this.f81693e;
    }

    public double getLatitude() {
        return this.f81699k;
    }

    public String getLocation() {
        return this.f81695g;
    }

    public double getLongitude() {
        return this.f81700l;
    }

    public String getOrganizer() {
        return this.f81696h;
    }

    @Deprecated
    public Date getStart() {
        return new Date(this.f81691c);
    }

    public long getStartTimestamp() {
        return this.f81691c;
    }

    public String getSummary() {
        return this.f81690b;
    }

    public boolean isEndAllDay() {
        return this.f81694f;
    }

    public boolean isStartAllDay() {
        return this.f81692d;
    }
}

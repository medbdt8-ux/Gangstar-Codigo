package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Date f56634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f56635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f56637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f56638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f56639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f56640h;

    e(String str, Date date) {
        this.f56633a = str;
        this.f56634b = date;
    }

    void a(String str) {
        this.f56635c = str;
    }

    void b(Date date) {
        this.f56637e = date;
    }

    void c(String str) {
        this.f56640h = str;
    }

    void d(String str) {
        this.f56638f = str;
    }

    void e(String str) {
        this.f56636d = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Objects.equals(this.f56633a, eVar.f56633a) && Objects.equals(this.f56634b, eVar.f56634b) && Objects.equals(this.f56635c, eVar.f56635c) && Objects.equals(this.f56636d, eVar.f56636d) && Objects.equals(this.f56637e, eVar.f56637e) && Objects.equals(this.f56638f, eVar.f56638f) && Objects.equals(this.f56639g, eVar.f56639g) && Objects.equals(this.f56640h, eVar.f56640h);
    }

    void f(String str) {
        this.f56639g = str;
    }

    @NonNull
    public String getDescription() {
        return this.f56633a;
    }

    @Nullable
    public Date getEnd() {
        return this.f56637e;
    }

    @Nullable
    public String getLocation() {
        return this.f56635c;
    }

    @Nullable
    public String getRecurrence() {
        return this.f56640h;
    }

    @NonNull
    public Date getStart() {
        return this.f56634b;
    }

    @Nullable
    public String getStatus() {
        return this.f56638f;
    }

    @Nullable
    public String getSummary() {
        return this.f56636d;
    }

    @Nullable
    public String getTransparency() {
        return this.f56639g;
    }

    public int hashCode() {
        return Objects.hash(this.f56633a, this.f56634b, this.f56635c, this.f56636d, this.f56637e, this.f56638f, this.f56639g, this.f56640h);
    }

    @NonNull
    public String toString() {
        return "MraidCalendarEvent{description='" + this.f56633a + "', start=" + this.f56634b + ", location='" + this.f56635c + "', summary='" + this.f56636d + "', end=" + this.f56637e + ", status='" + this.f56638f + "', transparency='" + this.f56639g + "', recurrence='" + this.f56640h + "'}";
    }
}

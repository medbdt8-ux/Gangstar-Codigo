package org.slf4j.event;

import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f81458b;

    public b(String str, Object obj) {
        this.f81457a = str;
        this.f81458b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f81457a, bVar.f81457a) && Objects.equals(this.f81458b, bVar.f81458b);
    }

    public int hashCode() {
        return Objects.hash(this.f81457a, this.f81458b);
    }

    public String toString() {
        return String.valueOf(this.f81457a) + "=\"" + String.valueOf(this.f81458b) + "\"";
    }
}

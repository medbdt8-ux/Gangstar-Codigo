package com.google.firebase.platforminfo;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_LibraryVersion extends LibraryVersion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30122b;

    AutoValue_LibraryVersion(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f30121a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f30122b = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion libraryVersion = (LibraryVersion) obj;
        return this.f30121a.equals(libraryVersion.getLibraryName()) && this.f30122b.equals(libraryVersion.getVersion());
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public String getLibraryName() {
        return this.f30121a;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public String getVersion() {
        return this.f30122b;
    }

    public int hashCode() {
        return ((this.f30121a.hashCode() ^ 1000003) * 1000003) ^ this.f30122b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f30121a + ", version=" + this.f30122b + "}";
    }
}

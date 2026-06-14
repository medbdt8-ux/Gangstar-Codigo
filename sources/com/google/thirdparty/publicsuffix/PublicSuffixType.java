package com.google.thirdparty.publicsuffix;

/* JADX INFO: loaded from: classes7.dex */
public enum PublicSuffixType {
    PRIVATE(':', ','),
    REGISTRY('!', '?');

    private final char innerNodeCode;
    private final char leafNodeCode;

    PublicSuffixType(char c10, char c11) {
        this.innerNodeCode = c10;
        this.leafNodeCode = c11;
    }

    static PublicSuffixType e(char c10) {
        for (PublicSuffixType publicSuffixType : values()) {
            if (publicSuffixType.g() == c10 || publicSuffixType.h() == c10) {
                return publicSuffixType;
            }
        }
        throw new IllegalArgumentException("No enum corresponding to given code: " + c10);
    }

    char g() {
        return this.innerNodeCode;
    }

    char h() {
        return this.leafNodeCode;
    }
}

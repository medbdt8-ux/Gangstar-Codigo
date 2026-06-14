package com.kpadplayer.sdk.consent.iabtcf.v2;

/* JADX INFO: loaded from: classes7.dex */
public enum SegmentType {
    DEFAULT { // from class: com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType.1
        @Override // com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType
        public int value() {
            return 0;
        }
    },
    DISCLOSED_VENDOR { // from class: com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType.2
        @Override // com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType
        public int value() {
            return 1;
        }
    },
    ALLOWED_VENDOR { // from class: com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType.3
        @Override // com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType
        public int value() {
            return 2;
        }
    },
    PUBLISHER_TC { // from class: com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType.4
        @Override // com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType
        public int value() {
            return 3;
        }
    },
    INVALID { // from class: com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType.5
        @Override // com.kpadplayer.sdk.consent.iabtcf.v2.SegmentType
        public int value() {
            return -1;
        }
    };

    public static SegmentType from(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? INVALID : PUBLISHER_TC : ALLOWED_VENDOR : DISCLOSED_VENDOR : DEFAULT;
    }

    public abstract int value();
}

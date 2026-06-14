package com.google.zxing;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    f decode(b bVar) throws NotFoundException, ChecksumException, FormatException;

    f decode(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    void reset();
}

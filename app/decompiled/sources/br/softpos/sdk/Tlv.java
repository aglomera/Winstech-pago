package br.softpos.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Tlv.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lbr/softpos/sdk/Tlv;", "", "tag", "", "value", "", "(I[B)V", "getTag", "()I", "getValue", "()[B", "softpos-sdk_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class Tlv {
    private final int tag;
    private final byte[] value;

    public Tlv(int i, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.tag = i;
        this.value = value;
    }

    public final int getTag() {
        return this.tag;
    }

    public final byte[] getValue() {
        return this.value;
    }
}

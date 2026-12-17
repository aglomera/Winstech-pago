package br.softpos.sdk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: Tlv.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001a \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u000fH\u0000¨\u0006\u0010"}, d2 = {"buildDol", "", "dol", "data", "", "", "encodeTlv", "tag", "v", "parseTlv", "", "Lbr/softpos/sdk/Tlv;", "d", "depth", "hex", "", "softpos-sdk_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TlvKt {
    public static final byte[] buildDol(byte[] dol, Map<Integer, byte[]> data) {
        int i;
        Intrinsics.checkNotNullParameter(dol, "dol");
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = 0;
        byte[] bArrPlus = new byte[0];
        while (i2 < dol.length) {
            int i3 = i2 + 1;
            int i4 = dol[i2] & UByte.MAX_VALUE;
            if ((i4 & 31) == 31) {
                do {
                    int i5 = i3 + 1;
                    int i6 = dol[i3] & UByte.MAX_VALUE;
                    i4 = (i4 << 8) | i6;
                    i = i6 & 128;
                    i3 = i5;
                } while (i != 0);
            }
            int i7 = i3 + 1;
            int i8 = dol[i3] & UByte.MAX_VALUE;
            byte[] bArr = data.get(Integer.valueOf(i4));
            if (bArr == null) {
                bArr = new byte[0];
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i8);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            bArrPlus = ArraysKt.plus(bArrPlus, bArrCopyOf);
            i2 = i7;
        }
        return bArrPlus;
    }

    public static final byte[] encodeTlv(int i, byte[] v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return ArraysKt.plus(ArraysKt.plus(CollectionsKt.toByteArray(CollectionsKt.reversed(SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(Integer.valueOf(i), new Function1<Integer, Integer>() { // from class: br.softpos.sdk.TlvKt$encodeTlv$t$1
            public final Integer invoke(int i2) {
                Integer numValueOf = Integer.valueOf(i2 >>> 8);
                if (numValueOf.intValue() > 0) {
                    return numValueOf;
                }
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        }), new Function1<Integer, Byte>() { // from class: br.softpos.sdk.TlvKt$encodeTlv$t$2
            public final Byte invoke(int i2) {
                return Byte.valueOf((byte) i2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Byte invoke(Integer num) {
                return invoke(num.intValue());
            }
        })))), v.length < 128 ? new byte[]{(byte) v.length} : v.length < 256 ? new byte[]{-127, (byte) v.length} : new byte[]{-126, (byte) (v.length >> 8), (byte) v.length}), v);
    }

    public static final byte[] hex(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List<String> listChunked = StringsKt.chunked(str, 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator<T> it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
        }
        return CollectionsKt.toByteArray(arrayList);
    }

    public static final List<Tlv> parseTlv(byte[] d, int i) {
        int tlv$next;
        Intrinsics.checkNotNullParameter(d, "d");
        if (!(i < 8)) {
            throw new IllegalArgumentException("TLV aninhado demais".toString());
        }
        ArrayList arrayList = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.element < d.length) {
            int tlv$next2 = parseTlv$next(intRef, d);
            if (tlv$next2 != 0) {
                boolean z = (tlv$next2 & 32) != 0;
                if ((tlv$next2 & 31) == 31) {
                    do {
                        tlv$next = parseTlv$next(intRef, d);
                        tlv$next2 = (tlv$next2 << 8) | tlv$next;
                    } while ((tlv$next & 128) != 0);
                }
                int tlv$next3 = parseTlv$next(intRef, d);
                if (tlv$next3 > 128) {
                    int i2 = tlv$next3 - 128;
                    if (!(i2 <= 2)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    tlv$next3 = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        tlv$next3 = (tlv$next3 << 8) | parseTlv$next(intRef, d);
                    }
                }
                if (!(intRef.element + tlv$next3 <= d.length)) {
                    throw new IllegalArgumentException("Tamanho TLV inválido".toString());
                }
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(d, intRef.element, intRef.element + tlv$next3);
                intRef.element += tlv$next3;
                arrayList.add(new Tlv(tlv$next2, bArrCopyOfRange));
                if (z) {
                    CollectionsKt.addAll(arrayList, parseTlv(bArrCopyOfRange, i + 1));
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List parseTlv$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return parseTlv(bArr, i);
    }

    private static final int parseTlv$next(Ref.IntRef intRef, byte[] bArr) {
        if (!(intRef.element < bArr.length)) {
            throw new IllegalArgumentException("TLV truncado".toString());
        }
        int i = intRef.element;
        intRef.element = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }
}

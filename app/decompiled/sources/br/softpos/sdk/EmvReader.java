package br.softpos.sdk;

import android.nfc.tech.IsoDep;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: EmvReader.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lbr/softpos/sdk/EmvReader;", "", "card", "Landroid/nfc/tech/IsoDep;", "(Landroid/nfc/tech/IsoDep;)V", "allowed", "", "", "read", "", "cents", "", "select", "name", "send", "apdu", "terminalData", "", "softpos-sdk_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class EmvReader {
    private final Set<Integer> allowed;
    private final IsoDep card;

    public EmvReader(IsoDep card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        this.allowed = SetsKt.setOf((Object[]) new Integer[]{90, 87, 24356, 24372, 130, 132, 149, 154, 156, 24362, 40706, 40707, 40720, 40730, 40742, 40743, 40755, 40756, 40757, 40758, 40759, 40814});
    }

    private static final void read$keep(LinkedHashMap<Integer, byte[]> linkedHashMap, List<Tlv> list) {
        for (Tlv tlv : list) {
            linkedHashMap.put(Integer.valueOf(tlv.getTag()), tlv.getValue());
        }
    }

    private final byte[] select(byte[] name) {
        return send(ArraysKt.plus(ArraysKt.plus(new byte[]{0, -92, 4, 0, (byte) name.length}, name), (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final byte[] send(byte[] r5) throws java.io.IOException {
        /*
            r4 = this;
            android.nfc.tech.IsoDep r0 = r4.card
            byte[] r0 = r0.transceive(r5)
            int r1 = r0.length
            r2 = 2
            if (r1 < r2) goto L1a
            int r1 = r0.length
            int r1 = r1 - r2
            r1 = r0[r1]
            r3 = -112(0xffffffffffffff90, float:NaN)
            if (r1 != r3) goto L1a
            int r1 = r0.length
            r3 = 1
            int r1 = r1 - r3
            r1 = r0[r1]
            if (r1 != 0) goto L1a
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L2c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.length
            int r1 = r1 - r2
            byte[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            return r1
        L2c:
            r1 = 0
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Cartão recusou o comando"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.softpos.sdk.EmvReader.send(byte[]):byte[]");
    }

    private final Map<Integer, byte[]> terminalData(long cents) {
        Date date = new Date();
        String str = String.format("%012d", Arrays.copyOf(new Object[]{Long.valueOf(cents)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        byte[] bArr = new byte[4];
        new SecureRandom().nextBytes(bArr);
        Unit unit = Unit.INSTANCE;
        return MapsKt.mapOf(TuplesKt.to(40806, TlvKt.hex("32804000")), TuplesKt.to(40706, TlvKt.hex(str)), TuplesKt.to(40707, new byte[6]), TuplesKt.to(40730, TlvKt.hex("0076")), TuplesKt.to(24362, TlvKt.hex("0986")), TuplesKt.to(149, new byte[5]), TuplesKt.to(154, terminalData$fmt(date, "yyMMdd")), TuplesKt.to(40737, terminalData$fmt(date, "HHmmss")), TuplesKt.to(156, new byte[]{0}), TuplesKt.to(40757, TlvKt.hex("22")), TuplesKt.to(40755, TlvKt.hex("E008C8")), TuplesKt.to(40756, TlvKt.hex("1F0000")), TuplesKt.to(40759, bArr));
    }

    private static final byte[] terminalData$fmt(Date date, String str) {
        String str2 = new SimpleDateFormat(str, Locale.US).format(date);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return TlvKt.hex(str2);
    }

    public final byte[] read(long cents) {
        byte[] value;
        Object next;
        byte[] value2;
        byte[] bArrCopyOfRange;
        int i;
        byte[] bArr;
        byte[] bArr2;
        Iterator it;
        Object next2;
        Object next3;
        EmvReader emvReader = this;
        Map<Integer, byte[]> mapTerminalData = terminalData(cents);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        byte[] bytes = "2PAY.SYS.DDF01".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        List tlv$default = TlvKt.parseTlv$default(emvReader.select(bytes), 0, 2, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tlv$default) {
            if (((Tlv) obj).getTag() == 97) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(TlvKt.parseTlv$default(((Tlv) it2.next()).getValue(), 0, 2, null));
            tlv$default = tlv$default;
        }
        Iterator it3 = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: br.softpos.sdk.EmvReader$read$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Tlv tlv;
                T next4;
                byte[] value3;
                byte[] value4;
                Iterator<T> it4 = ((List) t).iterator();
                while (true) {
                    tlv = null;
                    if (!it4.hasNext()) {
                        next4 = (T) null;
                        break;
                    }
                    next4 = it4.next();
                    if (((Tlv) next4).getTag() == 135) {
                        break;
                    }
                }
                Tlv tlv2 = next4;
                int i2 = 15;
                Integer numValueOf = Integer.valueOf((tlv2 == null || (value4 = tlv2.getValue()) == null) ? 15 : value4[0] & 15);
                Iterator<T> it5 = ((List) t2).iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    T next5 = it5.next();
                    if (((Tlv) next5).getTag() == 135) {
                        tlv = next5;
                        break;
                    }
                }
                Tlv tlv3 = tlv;
                if (tlv3 != null && (value3 = tlv3.getValue()) != null) {
                    i2 = 15 & value3[0];
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
            }
        }).iterator();
        while (true) {
            if (!it3.hasNext()) {
                value = null;
                break;
            }
            Iterator it4 = ((List) it3.next()).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
                if (((Tlv) next3).getTag() == 79) {
                    break;
                }
            }
            Tlv tlv = (Tlv) next3;
            value = tlv != null ? tlv.getValue() : null;
            if (value != null) {
                break;
            }
        }
        if (value == null) {
            throw new IllegalStateException("Nenhuma aplicação de pagamento".toString());
        }
        byte[] bArr3 = value;
        linkedHashMap.put(132, bArr3);
        Iterator it5 = TlvKt.parseTlv$default(emvReader.select(bArr3), 0, 2, null).iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (((Tlv) next).getTag() == 40760) {
                break;
            }
        }
        Tlv tlv2 = (Tlv) next;
        if (tlv2 == null || (value2 = tlv2.getValue()) == null) {
            value2 = new byte[0];
        }
        byte[] bArrEncodeTlv = TlvKt.encodeTlv(131, TlvKt.buildDol(value2, mapTerminalData));
        List tlv$default2 = TlvKt.parseTlv$default(emvReader.send(ArraysKt.plus(ArraysKt.plus(new byte[]{ByteCompanionObject.MIN_VALUE, -88, 0, 0, (byte) bArrEncodeTlv.length}, bArrEncodeTlv), (byte) 0)), 0, 2, null);
        Tlv tlv3 = (Tlv) CollectionsKt.first(tlv$default2);
        if (tlv3.getTag() == 128) {
            byte[] bArrCopyOf = Arrays.copyOf(tlv3.getValue(), 2);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            linkedHashMap.put(130, bArrCopyOf);
            bArrCopyOfRange = ArraysKt.copyOfRange(tlv3.getValue(), 2, tlv3.getValue().length);
        } else {
            read$keep(linkedHashMap, tlv$default2);
            bArrCopyOfRange = (byte[]) linkedHashMap.get(148);
            if (bArrCopyOfRange == null) {
                bArrCopyOfRange = new byte[0];
            }
        }
        byte[] value3 = null;
        List listChunked = CollectionsKt.chunked(ArraysKt.toList(bArrCopyOfRange), 4);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listChunked) {
            if (((List) obj2).size() == 4) {
                arrayList4.add(obj2);
            }
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            List list = (List) it6.next();
            int iByteValue = ((Number) list.get(0)).byteValue() & 248;
            int iByteValue2 = ((Number) list.get(1)).byteValue() & UByte.MAX_VALUE;
            int iByteValue3 = ((Number) list.get(2)).byteValue() & UByte.MAX_VALUE;
            if (iByteValue2 <= iByteValue3) {
                while (true) {
                    bArr = bArr3;
                    bArr2 = value2;
                    it = it6;
                    List tlv$default3 = TlvKt.parseTlv$default(emvReader.send(new byte[]{0, -78, (byte) iByteValue2, (byte) (iByteValue | 4), 0}), 0, 2, null);
                    read$keep(linkedHashMap, tlv$default3);
                    Iterator it7 = tlv$default3.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it7.next();
                        List list2 = tlv$default3;
                        Iterator it8 = it7;
                        if (((Tlv) next2).getTag() == 140) {
                            break;
                        }
                        tlv$default3 = list2;
                        it7 = it8;
                    }
                    Tlv tlv4 = (Tlv) next2;
                    if (tlv4 != null) {
                        value3 = tlv4.getValue();
                    }
                    if (iByteValue2 == iByteValue3) {
                        break;
                    }
                    iByteValue2++;
                    bArr3 = bArr;
                    value2 = bArr2;
                    it6 = it;
                }
                bArr3 = bArr;
                value2 = bArr2;
                it6 = it;
            }
        }
        if (!linkedHashMap.containsKey(40742)) {
            if (value3 == null) {
                throw new IllegalStateException("Cartão sem CDOL1".toString());
            }
            byte[] bArrBuildDol = TlvKt.buildDol(value3, mapTerminalData);
            List tlv$default4 = TlvKt.parseTlv$default(emvReader.send(ArraysKt.plus(ArraysKt.plus(new byte[]{ByteCompanionObject.MIN_VALUE, -82, ByteCompanionObject.MIN_VALUE, 0, (byte) bArrBuildDol.length}, bArrBuildDol), (byte) 0)), 0, 2, null);
            Tlv tlv5 = (Tlv) CollectionsKt.first(tlv$default4);
            if (tlv5.getTag() == 128) {
                linkedHashMap.put(40743, ArraysKt.copyOfRange(tlv5.getValue(), 0, 1));
                linkedHashMap.put(40758, ArraysKt.copyOfRange(tlv5.getValue(), 1, 3));
                linkedHashMap.put(40742, ArraysKt.copyOfRange(tlv5.getValue(), 3, 11));
                linkedHashMap.put(40720, ArraysKt.copyOfRange(tlv5.getValue(), 11, tlv5.getValue().length));
            } else {
                read$keep(linkedHashMap, tlv$default4);
            }
        }
        if (!(linkedHashMap.containsKey(40742) && (linkedHashMap.containsKey(87) || linkedHashMap.containsKey(90)))) {
            throw new IllegalStateException("Dados EMV incompletos".toString());
        }
        if (linkedHashMap.containsKey(40743)) {
            i = 0;
        } else {
            i = 0;
            linkedHashMap.put(40743, new byte[]{ByteCompanionObject.MIN_VALUE});
        }
        byte[] bArrPlus = new byte[i];
        Map mapPlus = MapsKt.plus(mapTerminalData, linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mapPlus.entrySet()) {
            Map<Integer, byte[]> map = mapTerminalData;
            if (emvReader.allowed.contains(Integer.valueOf(((Number) entry.getKey()).intValue()))) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
                emvReader = this;
                mapTerminalData = map;
            } else {
                emvReader = this;
                mapTerminalData = map;
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            bArrPlus = ArraysKt.plus(bArrPlus, TlvKt.encodeTlv(((Number) entry2.getKey()).intValue(), (byte[]) entry2.getValue()));
        }
        Collection<byte[]> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (byte[] bArr4 : collectionValues) {
            Intrinsics.checkNotNull(bArr4);
            ArraysKt.fill$default(bArr4, (byte) 0, 0, 0, 6, (Object) null);
        }
        return bArrPlus;
    }
}

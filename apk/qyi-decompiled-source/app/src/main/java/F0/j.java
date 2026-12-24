package F0;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import y0.p;

/* loaded from: classes.dex */
public final class j extends z0.j implements p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f182b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f183c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(List list, boolean z2) {
        super(2);
        this.f182b = list;
        this.f183c = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[EDGE_INSN: B:55:0x00cd->B:50:0x00cd BREAK  A[LOOP:0: B:24:0x0064->B:35:0x0097], EDGE_INSN: B:59:0x00cd->B:50:0x00cd BREAK  A[LOOP:2: B:38:0x009d->B:49:0x00ca]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[EDGE_INSN: B:55:0x00cd->B:50:0x00cd BREAK  A[LOOP:0: B:24:0x0064->B:35:0x0097]] */
    @Override // y0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, Object obj2) {
        Object next;
        m0.b bVar;
        Object next2;
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        z0.i.e(charSequence, "$this$$receiver");
        List list = this.f182b;
        boolean z2 = this.f183c;
        if (z2 || list.size() != 1) {
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            boolean z3 = charSequence instanceof String;
            int i2 = new C0.c(iIntValue, charSequence.length(), 1).f114c;
            if (z3) {
                if (iIntValue > i2) {
                    bVar = null;
                } else {
                    while (true) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                            String str = (String) next2;
                            if (l.J(0, iIntValue, str.length(), str, (String) charSequence, z2)) {
                                break;
                            }
                        }
                        String str2 = (String) next2;
                        if (str2 == null) {
                            if (iIntValue == i2) {
                                break;
                            }
                            iIntValue++;
                        } else {
                            bVar = new m0.b(Integer.valueOf(iIntValue), str2);
                            break;
                        }
                    }
                    bVar = null;
                }
            } else if (iIntValue <= i2) {
                while (true) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str3 = (String) next;
                        if (l.K(str3, charSequence, iIntValue, str3.length(), z2)) {
                            break;
                        }
                    }
                    String str4 = (String) next;
                    if (str4 == null) {
                        if (iIntValue == i2) {
                            break;
                        }
                        iIntValue++;
                    } else {
                        bVar = new m0.b(Integer.valueOf(iIntValue), str4);
                        break;
                    }
                }
                bVar = null;
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = (String) list.get(0);
            int iH = l.H(charSequence, str5, iIntValue, false, 4);
            if (iH >= 0) {
                bVar = new m0.b(Integer.valueOf(iH), str5);
            }
        }
        if (bVar == null) {
            return null;
        }
        return new m0.b(bVar.f2617b, Integer.valueOf(((String) bVar.f2618c).length()));
    }
}

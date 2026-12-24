package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import m.C0254d;
import m.C0256f;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f1345f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1346a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1347b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f1348c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1349d;

    /* renamed from: e, reason: collision with root package name */
    public final Q.d f1350e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public I(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f1346a = linkedHashMap;
        this.f1347b = new LinkedHashMap();
        this.f1348c = new LinkedHashMap();
        this.f1349d = new LinkedHashMap();
        this.f1350e = new androidx.activity.d(1, this);
        linkedHashMap.putAll(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Bundle a(I i2) {
        Map mapSingletonMap;
        z0.i.e(i2, "this$0");
        LinkedHashMap linkedHashMap = i2.f1347b;
        z0.i.e(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size == 0) {
            mapSingletonMap = n0.o.f2679b;
        } else if (size != 1) {
            mapSingletonMap = new LinkedHashMap(linkedHashMap);
        } else {
            z0.i.e(linkedHashMap, "<this>");
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            z0.i.d(mapSingletonMap, "with(...)");
        }
        Iterator it = mapSingletonMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap2 = i2.f1346a;
            if (!zHasNext) {
                Set<String> setKeySet = linkedHashMap2.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap2.get(str));
                }
                m0.b[] bVarArr = {new m0.b("keys", arrayList), new m0.b("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                for (int i3 = 0; i3 < 2; i3++) {
                    m0.b bVar = bVarArr[i3];
                    String str2 = (String) bVar.f2617b;
                    Object obj = bVar.f2618c;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        z0.i.b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        w.c.a(bundle, str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        w.c.b(bundle, str2, (SizeF) obj);
                    }
                }
                return bundle;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            String str3 = (String) entry2.getKey();
            Bundle bundleA = ((Q.d) entry2.getValue()).a();
            z0.i.e(str3, "key");
            if (bundleA != null) {
                Class[] clsArr = f1345f;
                for (int i4 = 0; i4 < 29; i4++) {
                    Class cls = clsArr[i4];
                    z0.i.b(cls);
                    if (!cls.isInstance(bundleA)) {
                    }
                }
                throw new IllegalArgumentException("Can't put value with type " + bundleA.getClass() + " into saved state");
            }
            Object obj2 = i2.f1348c.get(str3);
            z zVar = obj2 instanceof z ? (z) obj2 : null;
            if (zVar != null) {
                z.a("setValue");
                zVar.f1417c = bundleA;
                if (zVar.f1419e) {
                    zVar.f1420f = true;
                } else {
                    zVar.f1419e = true;
                    do {
                        zVar.f1420f = false;
                        C0256f c0256f = zVar.f1416b;
                        c0256f.getClass();
                        C0254d c0254d = new C0254d(c0256f);
                        c0256f.f2615d.put(c0254d, Boolean.FALSE);
                        while (c0254d.hasNext()) {
                            ((y) ((Map.Entry) c0254d.next()).getValue()).getClass();
                            if (zVar.f1420f) {
                                break;
                            }
                        }
                    } while (zVar.f1420f);
                    zVar.f1419e = false;
                }
            } else {
                linkedHashMap2.put(str3, bundleA);
            }
            I0.a.d(i2.f1349d.get(str3));
        }
    }

    public I() {
        this.f1346a = new LinkedHashMap();
        this.f1347b = new LinkedHashMap();
        this.f1348c = new LinkedHashMap();
        this.f1349d = new LinkedHashMap();
        this.f1350e = new androidx.activity.d(1, this);
    }
}

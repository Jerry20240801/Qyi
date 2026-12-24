package i;

import a.AbstractC0052a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import f.AbstractC0113a;
import j.p;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import k.AbstractC0221n0;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: i.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0169i extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f2051e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f2052f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f2053a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f2054b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f2055c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2056d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Class[] clsArr = {Context.class};
        f2051e = clsArr;
        f2052f = clsArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0169i(Context context) {
        super(context);
        this.f2055c = context;
        Object[] objArr = {context};
        this.f2053a = objArr;
        this.f2054b = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0272 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v15, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ?? r4;
        int i2;
        boolean z2;
        ColorStateList colorStateList;
        int resourceId;
        C0168h c0168h = new C0168h(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i2 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        String str = null;
        while (!z3) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i2) {
                if (eventType != 3) {
                    z2 = r4;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if (z4 && name2.equals(str)) {
                        z2 = r4;
                        z4 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            c0168h.f2027b = 0;
                            c0168h.f2028c = 0;
                            c0168h.f2029d = 0;
                            c0168h.f2030e = 0;
                            c0168h.f2031f = r4;
                            c0168h.f2032g = r4;
                        } else if (name2.equals("item")) {
                            if (!c0168h.h) {
                                p pVar = c0168h.f2050z;
                                if (pVar == null || !pVar.f2237b.hasSubMenu()) {
                                    c0168h.h = r4;
                                    c0168h.b(c0168h.f2026a.add(c0168h.f2027b, c0168h.f2033i, c0168h.f2034j, c0168h.f2035k));
                                } else {
                                    c0168h.h = r4;
                                    c0168h.b(c0168h.f2026a.addSubMenu(c0168h.f2027b, c0168h.f2033i, c0168h.f2034j, c0168h.f2035k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            z2 = r4;
                            z3 = z2;
                        }
                        z2 = r4;
                    }
                }
                eventType = xmlResourceParser.next();
                r4 = z2;
                i2 = 2;
                z4 = z4;
            } else {
                if (!z4) {
                    String name3 = xmlResourceParser.getName();
                    boolean zEquals = name3.equals("group");
                    C0169i c0169i = c0168h.f2025E;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = c0169i.f2055c.obtainStyledAttributes(attributeSet, AbstractC0113a.f1647p);
                        c0168h.f2027b = typedArrayObtainStyledAttributes.getResourceId(r4, 0);
                        c0168h.f2028c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c0168h.f2029d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c0168h.f2030e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c0168h.f2031f = typedArrayObtainStyledAttributes.getBoolean(2, r4);
                        c0168h.f2032g = typedArrayObtainStyledAttributes.getBoolean(0, r4);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = c0169i.f2055c;
                            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0113a.f1648q);
                            c0168h.f2033i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                            c0168h.f2034j = (typedArrayObtainStyledAttributes2.getInt(5, c0168h.f2028c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, c0168h.f2029d) & 65535);
                            c0168h.f2035k = typedArrayObtainStyledAttributes2.getText(7);
                            c0168h.f2036l = typedArrayObtainStyledAttributes2.getText(8);
                            c0168h.f2037m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes2.getString(9);
                            c0168h.f2038n = string == null ? (char) 0 : string.charAt(0);
                            c0168h.f2039o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes2.getString(10);
                            c0168h.f2040p = string2 == null ? (char) 0 : string2.charAt(0);
                            c0168h.f2041q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                                c0168h.f2042r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c0168h.f2042r = c0168h.f2030e;
                            }
                            c0168h.f2043s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                            c0168h.f2044t = typedArrayObtainStyledAttributes2.getBoolean(4, c0168h.f2031f);
                            c0168h.f2045u = typedArrayObtainStyledAttributes2.getBoolean(1, c0168h.f2032g);
                            c0168h.f2046v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                            c0168h.f2049y = typedArrayObtainStyledAttributes2.getString(12);
                            c0168h.f2047w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                            c0168h.f2048x = typedArrayObtainStyledAttributes2.getString(15);
                            String string3 = typedArrayObtainStyledAttributes2.getString(14);
                            boolean z5 = string3 != null;
                            if (z5 && c0168h.f2047w == 0 && c0168h.f2048x == null) {
                                c0168h.f2050z = (p) c0168h.a(string3, f2052f, c0169i.f2054b);
                            } else {
                                if (z5) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c0168h.f2050z = null;
                            }
                            c0168h.f2021A = typedArrayObtainStyledAttributes2.getText(17);
                            c0168h.f2022B = typedArrayObtainStyledAttributes2.getText(22);
                            if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                                c0168h.f2024D = AbstractC0221n0.b(typedArrayObtainStyledAttributes2.getInt(19, -1), c0168h.f2024D);
                            } else {
                                c0168h.f2024D = null;
                            }
                            if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC0052a.k(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                                c0168h.f2023C = colorStateList;
                            } else {
                                c0168h.f2023C = null;
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                            c0168h.h = false;
                            z2 = true;
                        } else if (name3.equals("menu")) {
                            z2 = true;
                            c0168h.h = true;
                            SubMenu subMenuAddSubMenu = c0168h.f2026a.addSubMenu(c0168h.f2027b, c0168h.f2033i, c0168h.f2034j, c0168h.f2035k);
                            c0168h.b(subMenuAddSubMenu.getItem());
                            b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                        } else {
                            z2 = true;
                            str = name3;
                            z4 = true;
                        }
                        eventType = xmlResourceParser.next();
                        r4 = z2;
                        i2 = 2;
                        z4 = z4;
                    }
                }
                z2 = r4;
            }
            eventType = xmlResourceParser.next();
            r4 = z2;
            i2 = 2;
            z4 = z4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuInflater
    public final void inflate(int i2, Menu menu) {
        if (!(menu instanceof j.m)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z2 = false;
        try {
            try {
                layout = this.f2055c.getResources().getLayout(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof j.m) {
                    j.m mVar = (j.m) menu;
                    if (!mVar.f2196p) {
                        mVar.w();
                        z2 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z2) {
                    ((j.m) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z2) {
                ((j.m) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}

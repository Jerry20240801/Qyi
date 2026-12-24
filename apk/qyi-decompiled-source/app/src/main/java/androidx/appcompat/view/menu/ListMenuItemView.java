package androidx.appcompat.view.menu;

import E.h;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.qyi.app.R;
import f.AbstractC0113a;
import j.m;
import j.o;
import j.z;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements z, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    public o f949a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f950b;

    /* renamed from: c, reason: collision with root package name */
    public RadioButton f951c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f952d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f953e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f954f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f955g;
    public ImageView h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f956i;

    /* renamed from: j, reason: collision with root package name */
    public final Drawable f957j;

    /* renamed from: k, reason: collision with root package name */
    public final int f958k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f959l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f960m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f961n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f962o;

    /* renamed from: p, reason: collision with root package name */
    public LayoutInflater f963p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f964q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h hVarN = h.n(getContext(), attributeSet, AbstractC0113a.f1649r, R.attr.listMenuViewStyle, 0);
        this.f957j = hVarN.j(5);
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        this.f958k = typedArray.getResourceId(1, -1);
        this.f960m = typedArray.getBoolean(7, false);
        this.f959l = context;
        this.f961n = hVarN.j(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f962o = typedArrayObtainStyledAttributes.hasValue(0);
        hVarN.q();
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private LayoutInflater getInflater() {
        if (this.f963p == null) {
            this.f963p = LayoutInflater.from(getContext());
        }
        return this.f963p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f955g;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        rect.top = this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // j.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(o oVar) {
        boolean z2;
        int i2;
        String string;
        boolean z3;
        this.f949a = oVar;
        setVisibility(oVar.isVisible() ? 0 : 8);
        setTitle(oVar.f2215e);
        setCheckable(oVar.isCheckable());
        if (oVar.f2223n.o()) {
            if ((oVar.f2223n.n() ? oVar.f2219j : oVar.h) != 0) {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        oVar.f2223n.n();
        if (z2) {
            o oVar2 = this.f949a;
            if (oVar2.f2223n.o()) {
                if ((oVar2.f2223n.n() ? oVar2.f2219j : oVar2.h) != 0) {
                    z3 = true;
                }
                if (z3) {
                }
            } else {
                z3 = false;
                i2 = z3 ? 0 : 8;
            }
        }
        if (i2 == 0) {
            TextView textView = this.f954f;
            o oVar3 = this.f949a;
            char c2 = oVar3.f2223n.n() ? oVar3.f2219j : oVar3.h;
            if (c2 == 0) {
                string = "";
            } else {
                m mVar = oVar3.f2223n;
                Resources resources = mVar.f2182a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(mVar.f2182a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i3 = mVar.n() ? oVar3.f2220k : oVar3.f2218i;
                o.c(sb, i3, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                o.c(sb, i3, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                o.c(sb, i3, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                o.c(sb, i3, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                o.c(sb, i3, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                o.c(sb, i3, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c2 == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c2 == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c2 != ' ') {
                    sb.append(c2);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f954f.getVisibility() != i2) {
            this.f954f.setVisibility(i2);
        }
        setIcon(oVar.getIcon());
        setEnabled(oVar.isEnabled());
        setSubMenuArrowVisible(oVar.hasSubMenu());
        setContentDescription(oVar.f2226q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.z
    public o getItemData() {
        return this.f949a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f957j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f952d = textView;
        int i2 = this.f958k;
        if (i2 != -1) {
            textView.setTextAppearance(this.f959l, i2);
        }
        this.f954f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f955g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f961n);
        }
        this.h = (ImageView) findViewById(R.id.group_divider);
        this.f956i = (LinearLayout) findViewById(R.id.content);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f950b != null && this.f960m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f950b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f951c == null && this.f953e == null) {
            return;
        }
        if ((this.f949a.f2233x & 4) != 0) {
            if (this.f951c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f951c = radioButton;
                LinearLayout linearLayout = this.f956i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f951c;
            view = this.f953e;
        } else {
            if (this.f953e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f953e = checkBox;
                LinearLayout linearLayout2 = this.f956i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f953e;
            view = this.f951c;
        }
        if (z2) {
            compoundButton.setChecked(this.f949a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f953e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f951c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f949a.f2233x & 4) != 0) {
            if (this.f951c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f951c = radioButton;
                LinearLayout linearLayout = this.f956i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f951c;
        } else {
            if (this.f953e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f953e = checkBox;
                LinearLayout linearLayout2 = this.f956i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f953e;
        }
        compoundButton.setChecked(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setForceShowIcon(boolean z2) {
        this.f964q = z2;
        this.f960m = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility((this.f962o || !z2) ? 8 : 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setIcon(Drawable drawable) {
        this.f949a.f2223n.getClass();
        boolean z2 = this.f964q;
        if (z2 || this.f960m) {
            ImageView imageView = this.f950b;
            if (imageView == null && drawable == null && !this.f960m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f950b = imageView2;
                LinearLayout linearLayout = this.f956i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f960m) {
                this.f950b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f950b;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f950b.getVisibility() != 0) {
                this.f950b.setVisibility(0);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f952d.getVisibility() != 8) {
                this.f952d.setVisibility(8);
            }
        } else {
            this.f952d.setText(charSequence);
            if (this.f952d.getVisibility() != 0) {
                this.f952d.setVisibility(0);
            }
        }
    }
}

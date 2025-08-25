package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;

public class DropDownPreference extends ListPreference {
    public final ArrayAdapter r;

    public DropDownPreference(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F03008D);  // attr:dropdownPreferenceStyle
        ArrayAdapter arrayAdapter0 = new ArrayAdapter(context0, 0x1090009);
        this.r = arrayAdapter0;
        arrayAdapter0.clear();
        CharSequence[] arr_charSequence = this.p;
        if(arr_charSequence != null) {
            for(int v = 0; v < arr_charSequence.length; ++v) {
                arrayAdapter0.add(arr_charSequence[v].toString());
            }
        }
    }

    @Override  // androidx.preference.Preference
    public final void b() {
        ArrayAdapter arrayAdapter0 = this.r;
        if(arrayAdapter0 != null) {
            arrayAdapter0.notifyDataSetChanged();
        }
    }
}


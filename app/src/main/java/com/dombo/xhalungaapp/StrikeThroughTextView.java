package com.dombo.xhalungaapp; // ajuste para seu pacote

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

public class StrikeThroughTextView extends AppCompatTextView {

    public StrikeThroughTextView(Context context) {
        super(context);
    }

    public StrikeThroughTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    public StrikeThroughTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        // Implementar lógica do strikeThrough se necessário
    }

    public void setStrikeThrough(boolean strikeThrough) {
        setPaintFlags(strikeThrough ?
                getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG :
                getPaintFlags() & ~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
    }
}
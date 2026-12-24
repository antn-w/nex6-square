package com.custom.squarefinder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

public class AspectOverlayView extends View {
    private final Paint paint = new Paint();

    public AspectOverlayView(Context context) {
        super(context);
        setBackgroundDrawable(null);
        paint.setColor(0xFF000000);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float squareSize = Math.min(width, height);
        float left = (width - squareSize) / 2f;
        float right = left + squareSize;

        canvas.drawRect(0f, 0f, left, height, paint);
        canvas.drawRect(right, 0f, width, height, paint);
    }
}

package zeev.fraiman.figurelissajous;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class LissajousView extends View {

    private float freqA = 1f;
    private float freqB = 1f;
    private float phase = (float) (Math.PI / 2);
    private float currentTime = 0f;
    
    private Paint paint;
    private Paint headPaint;
    private Path path;
    
    private long startTimeMillis = 0;
    private long totalDurationMillis = 0;
    private boolean isDrawing = false;

    public LissajousView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setColor(Color.BLUE);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5f);
        paint.setAntiAlias(true);

        headPaint = new Paint();
        headPaint.setColor(Color.RED);
        headPaint.setStyle(Paint.Style.FILL);
        headPaint.setAntiAlias(true);

        path = new Path();
    }

    public void setParameters(float a, float b) {
        this.freqA = a;
        this.freqB = b;
        stopDrawing();
    }

    public void startDrawing(long durationMillis) {
        this.totalDurationMillis = durationMillis;
        this.startTimeMillis = System.currentTimeMillis();
        this.isDrawing = true;
        this.currentTime = 0;
        path.reset();
        invalidate();
    }

    public void stopDrawing() {
        this.isDrawing = false;
        this.currentTime = 0;
        path.reset();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawToCanvas(canvas, getWidth(), getHeight(), currentTime);
        
        if (isDrawing) {
            long elapsed = System.currentTimeMillis() - startTimeMillis;
            if (elapsed >= totalDurationMillis) {
                currentTime = (float) (2 * Math.PI);
                isDrawing = false;
            } else {
                currentTime = ((float) elapsed / totalDurationMillis) * (float) (2 * Math.PI);
                invalidate();
            }
        }
    }

    private void drawToCanvas(Canvas canvas, int width, int height, float time) {
        if (time == 0 && !isDrawing) return;

        int centerX = width / 2;
        int centerY = height / 2;
        int radius = Math.min(width, height) / 2 - 50;

        path.reset();
        for (float t = 0; t <= time; t += 0.01f) {
            float x = (float) (centerX + radius * Math.sin(freqA * t + phase));
            float y = (float) (centerY + radius * Math.sin(freqB * t));
            if (t == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }
        canvas.drawPath(path, paint);

        float headX = (float) (centerX + radius * Math.sin(freqA * time + phase));
        float headY = (float) (centerY + radius * Math.sin(freqB * time));
        canvas.drawCircle(headX, headY, 10, headPaint);
    }

    public Bitmap createCaptureBitmap() {
        int width = getWidth();
        int height = getHeight();
        Bitmap bitmap = Bitmap.createBitmap(width, height + 200, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE); // Background

        // Draw the figure
        drawToCanvas(canvas, width, height, (float) (2 * Math.PI));

        // Draw formula and values
        Paint textPaint = new Paint();
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(40f);
        textPaint.setAntiAlias(true);

        String formula = "Formula: x = sin(A*t + π/2), y = sin(B*t)";
        String params = "Parameters: A = " + freqA + ", B = " + freqB;

        canvas.drawText(formula, 50, height + 80, textPaint);
        canvas.drawText(params, 50, height + 140, textPaint);

        return bitmap;
    }
}

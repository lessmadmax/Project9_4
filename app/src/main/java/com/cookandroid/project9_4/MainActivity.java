package com.cookandroid.project9_4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    static final int LINE = 1;
    static final int CIRCLE = 2;
    static final int RECT = 3;

    static int curShape = LINE;
    static int curColor = Color.RED;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(new MyGraphicView(this));
        setTitle("간단 그림판");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        Menu shapeMenu = menu.addSubMenu("도형 선택");
        shapeMenu.add(0, 1, 0, "선 그리기");
        shapeMenu.add(0, 2, 0, "원 그리기");
        shapeMenu.add(0, 3, 0, "사각형 그리기");

        Menu colorMenu = menu.addSubMenu("색상 변경");
        colorMenu.add(1, 101, 0, "빨강");
        colorMenu.add(1, 102, 0, "초록");
        colorMenu.add(1, 103, 0, "파랑");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()) {
            case 1:
                curShape = LINE;
                break;

            case 2:
                curShape = CIRCLE;
                break;

            case 3:
                curShape = RECT;
                break;

            case 101:
                curColor = Color.RED;
                break;

            case 102:
                curColor = Color.GREEN;
                break;

            case 103:
                curColor = Color.BLUE;
                break;
        }

        return super.onOptionsItemSelected(item);
    }

    private static class MyGraphicView extends View {

        int startX = -1, startY = -1;
        int stopX = -1, stopY = -1;

        public MyGraphicView(Context context) {
            super(context);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    startX = (int) event.getX();
                    startY = (int) event.getY();
                    break;

                case MotionEvent.ACTION_MOVE:
                case MotionEvent.ACTION_UP:
                    stopX = (int) event.getX();
                    stopY = (int) event.getY();
                    invalidate();
                    break;
            }

            return true;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStrokeWidth(5);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(curColor);

            switch (curShape) {
                case LINE:
                    canvas.drawLine(startX, startY, stopX, stopY, paint);
                    break;

                case CIRCLE:
                    int radius = (int) Math.sqrt(
                            Math.pow(stopX - startX, 2) +
                                    Math.pow(stopY - startY, 2));

                    canvas.drawCircle(startX, startY, radius, paint);
                    break;

                case RECT:
                    canvas.drawRect(startX, startY, stopX, stopY, paint);
                    break;
            }
        }
    }
}
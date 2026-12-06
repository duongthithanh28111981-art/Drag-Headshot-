package com.freddy.ffvndrag;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;
import android.util.DisplayMetrics;

public class DragService extends AccessibilityService {
    public static DragService instance;

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {}
    @Override public void onInterrupt() {}

    public void performDrag() {
        DisplayMetrics dm = getResources().getDisplayMetrics();
        float centerX = dm.widthPixels / 2f;
        float centerY = dm.heightPixels / 2f;

        Path path = new Path();
        path.moveTo(centerX, centerY);
        // Kéo từ tâm màn hình lên 400 pixel. Số càng lớn kéo càng cao.
        path.lineTo(centerX, centerY - 800); 

        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path, 0, 50);
        GestureDescription gesture = new GestureDescription.Builder().addStroke(stroke).build();
        
        dispatchGesture(gesture, null, null);
    }
          }

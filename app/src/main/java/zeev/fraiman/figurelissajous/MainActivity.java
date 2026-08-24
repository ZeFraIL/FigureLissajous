package zeev.fraiman.figurelissajous;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {

    private LissajousView lissajousView;
    private SeekBar sbFreqA, sbFreqB, sbDuration;
    private TextView tvFreqA, tvFreqB, tvDuration;
    private Button btnStart, btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lissajousView = findViewById(R.id.lissajousView);
        sbFreqA = findViewById(R.id.sbFreqA);
        sbFreqB = findViewById(R.id.sbFreqB);
        sbDuration = findViewById(R.id.sbDuration);
        tvFreqA = findViewById(R.id.tvFreqA);
        tvFreqB = findViewById(R.id.tvFreqB);
        tvDuration = findViewById(R.id.tvDuration);
        btnStart = findViewById(R.id.btnStart);
        btnSave = findViewById(R.id.btnSave);

        sbFreqA.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float val = progress == 0 ? 0.1f : progress;
                tvFreqA.setText("Frequency X: " + val);
                updateParameters();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        sbFreqB.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float val = progress == 0 ? 0.1f : progress;
                tvFreqB.setText("Frequency Y: " + val);
                updateParameters();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        sbDuration.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int val = progress == 0 ? 1 : progress;
                tvDuration.setText("Duration: " + val + "s");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnStart.setOnClickListener(v -> {
            int seconds = sbDuration.getProgress() == 0 ? 1 : sbDuration.getProgress();
            lissajousView.startDrawing(seconds * 1000L);
        });

        btnSave.setOnClickListener(v -> saveImage());

        updateParameters();
    }

    private void updateParameters() {
        float a = sbFreqA.getProgress() == 0 ? 0.1f : sbFreqA.getProgress();
        float b = sbFreqB.getProgress() == 0 ? 0.1f : sbFreqB.getProgress();
        lissajousView.setParameters(a, b);
    }

    private void saveImage() {
        Bitmap bitmap = lissajousView.createCaptureBitmap();
        String filename = "Lissajous_" + System.currentTimeMillis() + ".png";

        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, filename);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Lissajous");
            values.put(MediaStore.Images.Media.IS_PENDING, 1);
        }

        Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (uri != null) {
            try (OutputStream out = getContentResolver().openOutputStream(uri)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    values.clear();
                    values.put(MediaStore.Images.Media.IS_PENDING, 0);
                    getContentResolver().update(uri, values, null, null);
                }
                Toast.makeText(this, "Saved to Gallery!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }
}

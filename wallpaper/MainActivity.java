
package com.example.wallpaper;

import android.app.WallpaperManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity
{
    Button changewallpaper;

    WallpaperManager wpm;

    Timer mytimer;

    int id = 0;

    int images[] =
            {
                    R.drawable.img1,
                    R.drawable.img2,
                    R.drawable.img3,
                    R.drawable.img4,
                    R.drawable.img5
            };

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wpm = WallpaperManager.getInstance(this);

        changewallpaper = findViewById(R.id.btn_wp);

        changewallpaper.setOnClickListener(v ->
        {
            if (mytimer != null)
            {
                mytimer.cancel();
            }

            id = 0;
            mytimer = new Timer();

            setWallpaper();

            Toast.makeText(this,
                    "Wallpaper changing started",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void setWallpaper()
    {
        mytimer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                try
                {
                    wpm.setResource(images[id]);

                    id++;

                    if (id == images.length)
                    {
                        id = 0;
                    }
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }
        }, 0, 3000);
    }

    @Override
    protected void onDestroy()
    {
        if (mytimer != null)
        {
            mytimer.cancel();
        }

        super.onDestroy();
    }
}

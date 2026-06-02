package com.example.publishing123;

import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private boolean isPlaying = false;
    private boolean isLiked = false;
    private MediaPlayer music;
    private SeekBar seekBar;

    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        music = MediaPlayer.create(this, R.raw.music);
        seekBar = findViewById(R.id.seekbar);
        seekBar.setMax(music.getDuration());

        //ImageButton 객체 생성
        ImageButton play_button = findViewById(R.id.play);
        ImageButton download_button = findViewById(R.id.check);

        //Drawable 객체 생성
        Drawable play_pause = ContextCompat.getDrawable(this, R.drawable.ic_pause);
        Drawable play_play = ContextCompat.getDrawable(this, R.drawable.ic_play);
        Drawable download_add = ContextCompat.getDrawable(this, R.drawable.ic_download_add);
        Drawable download_check = ContextCompat.getDrawable(this, R.drawable.ic_check);

        //play_button 클릭 시 이벤트 처리
        play_button.setOnClickListener(v -> {
            isPlaying = !isPlaying;
            if (isPlaying) {
                play_button.setImageDrawable(play_pause);
                music.start();
            } else {
                play_button.setImageDrawable(play_play);
                music.pause();

            }
        });

        //seekBar를 움직였을 때 이벤트 처리
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            //
            public void onProgressChanged(SeekBar seekBar,int i,boolean b){
                if (b) {
                    //music의 seekbar를 i로 이동
                    music.seekTo(i);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar){

            }
            @Override
            public void onStopTrackingTouch(SeekBar seekBar){

            }
        });

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                if (music != null) {
                    seekBar.setProgress(music.getCurrentPosition());
                }
                handler.postDelayed(this, 10); //
            }
        };
        handler.postDelayed(runnable, 0);

        download_button.setOnClickListener(v -> {
            isLiked = !isLiked;
            if(isLiked) {
                Toast.makeText(getApplicationContext(), "좋아요 표시한 곡에 추가되었습니다.", Toast.LENGTH_SHORT).show();
                download_button.setImageDrawable(download_check);
            }
            else {
                Toast.makeText(getApplicationContext(),"좋아요 표시한 곡에서 제거되었습니다.",Toast.LENGTH_SHORT).show();
                download_button.setImageDrawable(download_add);
            }
        });


    }

    protected void onDestroy() {
        super.onDestroy();
        music.release();
        handler.removeCallbacksAndMessages(null);
    }
}

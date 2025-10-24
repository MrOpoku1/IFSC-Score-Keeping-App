package com.example.ifsc_score_keeper;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button subZone;
    Button subAttempt;
    Button subTop;
    Button addZone;
    Button addTop;
    Button addAttempt;
    TextView numTops;
    TextView numScore;
    TextView numAttempts;
    TextView numZone;


    Button subZone2;
    Button subAttempt2;
    Button subTop2;
    Button addZone2;
    Button addTop2;
    Button addAttempt2;
    TextView numTops2;
    TextView numScore2;
    TextView numAttempts2;
    TextView numZone2;
Button RESET;
Button RESET2;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numTops=(TextView)findViewById(R.id.numTops);
        numScore=(TextView)findViewById(R.id.numScore);
        numAttempts=(TextView)findViewById(R.id.numAttempts);
        numZone=(TextView)findViewById(R.id.numZone);
        addTop=(Button)findViewById(R.id.addTop);
        addZone=(Button)findViewById(R.id.addZone);
        addAttempt=(Button)findViewById(R.id.addAttempt);
        subTop=(Button)findViewById(R.id.subTop);
        subZone=(Button)findViewById(R.id.subZone);
        subAttempt=(Button)findViewById(R.id.subAttempt);
        RESET=(Button)findViewById(R.id.RESET);


        numTops2=(TextView)findViewById(R.id.numTops2);
        numScore2=(TextView)findViewById(R.id.numScore2);
        numAttempts2=(TextView)findViewById(R.id.numAttempts2);
        numZone2=(TextView)findViewById(R.id.numZone2);
        addTop2=(Button)findViewById(R.id.addTop2);
        addZone2=(Button)findViewById(R.id.addZone2);
        addAttempt2=(Button)findViewById(R.id.addAttempt2);
        subTop2=(Button)findViewById(R.id.subTop2);
        subZone2=(Button)findViewById(R.id.subZone2);
        subAttempt2=(Button)findViewById(R.id.subAttempt2);
        RESET2=(Button)findViewById(R.id.RESET2);



        addAttempt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { //Add Attempt Button
                String currentAttempts=numAttempts.getText().toString();
                String currentNumScore=numScore.getText().toString();
                double intNumScore= Double.parseDouble(currentNumScore);
                double intAttempt = Integer.parseInt(currentAttempts);
                intAttempt++;
                numAttempts.setText(String.valueOf(numAttempts));
                 intNumScore-=.1;
                numScore.setText(String.valueOf(intNumScore));
            }

        });
        subAttempt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){//Remove Attempt Button
                String currentAttempts=numAttempts.getText().toString();
                String currentNumScore=numScore.getText().toString();
                double intNumScore= Double.parseDouble(currentNumScore);
                double intAttempt = Integer.parseInt(currentAttempts);
                if (intAttempt==1) return;
                intNumScore+=.1;
                numScore.setText(String.valueOf(intNumScore));
                intAttempt--;
                numAttempts.setText(String.valueOf(numAttempts));

            }
        });


        addAttempt2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { //Add Attempt Button2
                String currentAttempts=numAttempts2.getText().toString();
                String currentNumScore=numScore2.getText().toString();
                double intNumScore= Double.parseDouble(currentNumScore);
                double intAttempt = Integer.parseInt(currentAttempts);
                intAttempt++;
                numAttempts2.setText(String.valueOf(numAttempts));
                intNumScore-=.1;

                numScore.setText(String.valueOf(intNumScore));
            }
        });
        subAttempt2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){//Remove Attempt Button
                String currentAttempts=numAttempts2.getText().toString();
                String currentNumScore=numScore2.getText().toString();
                double intNumScore= Double.parseDouble(currentNumScore);
                double intAttempt = Integer.parseInt(currentAttempts);
                if (intAttempt==1) return;
                intNumScore+=.1;
                numScore2.setText(String.valueOf(intNumScore));
                intAttempt--;
                numAttempts2.setText(String.valueOf(numAttempts));

            }
        });


        addTop.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore.getText().toString();
                String currentTopNum=numTops.getText().toString();
                int intNumTops=Integer.parseInt(currentTopNum);
                intNumTops++;
                numTops.setText(String.valueOf(intNumTops));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore+=15;
                numScore.setText(String.valueOf(intNumScore));
            }
        });
        subTop.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore.getText().toString();
                String currentTopNum=numTops.getText().toString();
                int intNumTops=Integer.parseInt(currentTopNum);
                if ( intNumTops==0) return;
                intNumTops--;
                numTops.setText(String.valueOf(intNumTops));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore-=15;
                numScore.setText(String.valueOf(intNumScore));
            }
        });
        addTop2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore2.getText().toString();
                String currentTopNum=numTops2.getText().toString();
                int intNumTops=Integer.parseInt(currentTopNum);
                intNumTops++;
                numTops2.setText(String.valueOf(intNumTops));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore+=15;
                numScore2.setText(String.valueOf(intNumScore));
            }
        });
        subTop2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore2.getText().toString();
                String currentTopNum=numTops2.getText().toString();
                int intNumTops=Integer.parseInt(currentTopNum);
                if ( intNumTops==0) return;
                intNumTops--;
                numTops2.setText(String.valueOf(intNumTops));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore-=15;
                numScore2.setText(String.valueOf(intNumScore));
            }
        });
        addZone.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numZone.getText().toString();
                String currentNumZone=numZone.getText().toString();
                int intNumZone=Integer.parseInt(currentNumZone);
                intNumZone++;
                addZone.setText(String.valueOf(intNumZone));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore+=5;
                numScore.setText(String.valueOf(intNumScore));
            }
        });
        subZone.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore.getText().toString();
                String currentZoneNum=numZone.getText().toString();
                int intNumZone=Integer.parseInt(currentZoneNum);
                if ( intNumZone==0) return;
                intNumZone--;
                numZone.setText(String.valueOf(intNumZone));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore-=5;
                numScore.setText(String.valueOf(intNumScore));
            }
        });
        addZone2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numZone2.getText().toString();
                String currentNumZone=numZone2.getText().toString();
                int intNumZone=Integer.parseInt(currentNumZone);
                intNumZone++;
                addZone2.setText(String.valueOf(intNumZone));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore+=5;
                numScore2.setText(String.valueOf(intNumScore));
            }
        });
        subZone2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String currentNumScore=numScore2.getText().toString();
                String currentZoneNum=numZone2.getText().toString();
                int intNumZone=Integer.parseInt(currentZoneNum);
                if ( intNumZone==0) return;
                intNumZone--;
                numZone2.setText(String.valueOf(intNumZone));
                double intNumScore= Double.parseDouble(currentNumScore);
                intNumScore-=5;
                numScore2.setText(String.valueOf(intNumScore));
            }
        });
        RESET.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                numScore.setText("0");
                numZone.setText("0");
                numTops.setText("0");
                numAttempts.setText("1");

            }
        });
        RESET2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                numScore2.setText("0");
                numZone2.setText("0");
                numTops2.setText("0");
                numAttempts2.setText("1");

            }
        });
    }
}
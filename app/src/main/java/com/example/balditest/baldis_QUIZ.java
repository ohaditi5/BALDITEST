package com.example.balditest;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.widget.RadioGroup;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class baldis_QUIZ extends AppCompatActivity
{
    private ConstraintLayout mainWindow;
    private TextView koteret;
    private TextView sign;
    private TextView number1;
    private TextView number2;
    private Button check;
    private ImageView baldi;
    private Intent intent;
    private int flag = 0;
    private int score = 0;
    private int count = 0;
    private int REQUEST_CODE;
    private boolean isbaby;
    private RadioGroup radioGroup;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_baldis_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
    }

    public void init()
    {
        System.out.println("yo im at the quiz");
        sign = findViewById(R.id.sign);
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        check = findViewById(R.id.check);
        baldi = findViewById(R.id.baldi);
        mainWindow = findViewById(R.id.main);
        koteret = findViewById(R.id.koteret);
        isbaby = getIntent().getBooleanExtra("isBaby", false);
        radioGroup = findViewById(R.id.radioGroup);
        update_eq();
        radioGroup.setOnCheckedChangeListener((group, i) ->
        {
            if (i == R.id.radioButtonBig) {
                sign.setText(">");
            } else if (i == R.id.radioButtonEqual) {
                sign.setText("=");
            } else if (i == R.id.radioButtonSmall) {
                sign.setText("<");
            }
        });
        check.setOnClickListener(new View.OnClickListener()
        {
            public void onClick(View view)
            {
                if (flag == 0) {
                    String answer = sign.getText().toString();
                    int answerInt = check_answer(answer);
                    if (answerInt == 0) {
                        flag = 1;
                        baldi.setImageResource(R.drawable.baldicorrect);
                        score++;
                        Toast.makeText(baldis_QUIZ.this, "Right sign!", Toast.LENGTH_SHORT).show();
                        next();
                    } else if (answerInt == 1) {
                        flag = 1;
                        baldi.setImageResource(R.drawable.baldifailed);
                        mainWindow.setBackgroundColor(getColor(R.color.black));
                        Toast.makeText(baldis_QUIZ.this, "Wrong sign!", Toast.LENGTH_SHORT).show();
                        next();
                    } else {
                        flag = 0;
                        Toast.makeText(baldis_QUIZ.this, "Incompatible mathematical symbol. Available: < = >", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        baldi.setOnClickListener((View view) -> {
            Toast.makeText(baldis_QUIZ.this,"HEY DONT TOUCH MY BALDI",Toast.LENGTH_SHORT).show();
        });

    }

    public void update_eq()
    {
        int rand = (int) (Math.random() * 3);
        int num1 = (int) (Math.random() * 10);
        int num2 = (int) (Math.random() * 10);
        if (!isbaby)
        {
            if (rand == 0)
            {
                if (num1 > num2)
                {
                    number1.setText(Integer.toString(num1));
                    number2.setText(Integer.toString(num2));
                }
                else
                {
                    number1.setText(Integer.toString(num2));
                    number2.setText(Integer.toString(num1));
                }
            }
            else if (rand==1)
            {
                number1.setText(Integer.toString(num1));
                number2.setText(Integer.toString(num1));
            }
            else
            {
                if (num1 > num2)
                {
                    number1.setText(Integer.toString(num2));
                    number2.setText(Integer.toString(num1));
                }
                else
                {
                    number1.setText(Integer.toString(num1));
                    number2.setText(Integer.toString(num2));
                }
            }
        }
        else
        {
            number1.setText(Integer.toString(num1));
            number2.setText(Integer.toString(num1));
        }
    }

    public int check_answer(String sign)
    {
        int num1 = parseInt(number1.getText().toString());
        int num2 = parseInt(number2.getText().toString());
        switch (sign)
        {
            case "<":
                if (num1<num2)
                    return 0;
                break;
            case ">":
                if (num1>num2)
                    return 0;
                break;
            case "=":
                if (num1==num2)
                    return 0;
                break;
            default:
                return 2;
        }
        return 1;
    }
    public void next()
    {
        if (count >= 9)
        {
            intent = new Intent(baldis_QUIZ.this, whats_the_score.class);
            intent.putExtra("score", score);
            startActivityForResult(intent, REQUEST_CODE);
            System.out.println("from some reason im back at quiz");
        }
        new CountDownTimer(3000,1000)
        {
            public void onTick(long millisecond)
            {
                koteret.setText("next question in: " +millisecond/1000);
            }
            public void onFinish()
            {
                count++;
                flag =0;
                koteret.setText("Write the right sign!");
                baldi.setImageResource(R.drawable.baldiquestion);
                update_eq();
                mainWindow.setBackgroundColor(getColor(R.color.white));

            }

        }.start();

    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {
            setResult(RESULT_OK, data);
            finish();
        }
    }

}
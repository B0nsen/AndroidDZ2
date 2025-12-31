package site.sunmeat.androiddz2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static int count = 0;
    private String[] lines;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        String text =
                "Строка 1\n" +
                        "Строка 2\n" +
                        "Строка 3";
        lines = text.split("\\n");
    }

    public void f(View view) {

        Toast.makeText(this, lines[count],Toast.LENGTH_SHORT).show();
        count++;
        if(count >= lines.length){
            count = 0;
        }
    }

}
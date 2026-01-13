package ph.me.listazadanieegzaminacyjne;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<ToDo> noteList;
    ArrayAdapter<ToDo> arrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteList = new ArrayList<>();
        noteList.add(new ToDo("Zakupy: chleb, masło, ser",(byte) 0));
        noteList.add(new ToDo("Do zrobienia: obiad, umyć podłogi",(byte) 0));
        noteList.add(new ToDo("weekend: kino, spacer z psem",(byte) 0));

        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteList);

        ListView listView = (ListView) findViewById(R.id.listView);
        listView.setAdapter(arrayAdapter);

        Button button = (Button) findViewById(R.id.button);
        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        EditText editText = (EditText) findViewById(R.id.newElement);
                        Spinner spinner = (Spinner) findViewById(R.id.spinner);
                        String note = editText.getText().toString();
                        byte priority = (byte) spinner.getSelectedItemPosition();

                        noteList.add(new ToDo(note,priority));
                        arrayAdapter.notifyDataSetChanged();
                        editText.setText("");
                    }
                }
        );
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        TextView textView = (TextView) view;
                        if (!noteList.get(i).isWykonane()){
                            view.setBackgroundColor(Color.GRAY);
                            textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                            noteList.get(i).setWykonane(true);
                        }
                        else {
                            view.setBackgroundColor(Color.WHITE);
                            textView.setPaintFlags(0);
                            noteList.get(i).setWykonane(false);
                        }
                    }
                }
        );
        listView.setOnItemLongClickListener(
                new AdapterView.OnItemLongClickListener() {
                    @Override
                    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                        if (noteList.get(i).isWykonane()){
                            noteList.remove(i);
                            arrayAdapter.notifyDataSetChanged();
                        }
                        return false;
                    }
                }
        );

    }
}
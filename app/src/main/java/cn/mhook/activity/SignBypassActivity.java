package cn.mhook.activity;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class SignBypassActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "签名强度检测模块未包含在此构建中", Toast.LENGTH_LONG).show();
        finish();
    }
}

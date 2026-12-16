package cn.mhook.license;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class LicenseActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "该功能需要授权模块", Toast.LENGTH_LONG).show();
        finish();
    }
}

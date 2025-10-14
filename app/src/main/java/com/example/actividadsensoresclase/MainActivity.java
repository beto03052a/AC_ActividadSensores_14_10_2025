package com.example.actividadsensoresclase;

import androidx.appcompat.app.AppCompatActivity;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    // Acelerómetro
    private TextView ax, ay, az, aEstado, aPrecision, aNoDisponible;
    private TextView aName, aVendor, aVersion, aMaxRange, aResolution, aPower, aMinDelay;
    // Giroscopio
    private TextView gx, gy, gz, gEstado, gPrecision, gNoDisponible;
    private TextView gName, gVendor, gVersion, gMaxRange, gResolution, gPower, gMinDelay;
    // Magnetómetro
    private TextView mx, my, mz, mEstado, mPrecision, mNoDisponible;
    private TextView mName, mVendor, mVersion, mMaxRange, mResolution, mPower, mMinDelay;

    private SensorManager sensorManager;
    private Sensor sAcelerometro, sGiroscopio, sMagnetometro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        // --- Acelerómetro
        ax = findViewById(R.id.acc_x);
        ay = findViewById(R.id.acc_y);
        az = findViewById(R.id.acc_z);
        aEstado = findViewById(R.id.acc_estado);
        aPrecision = findViewById(R.id.acc_precision);
        aNoDisponible = findViewById(R.id.acc_nd);
        // Atributos del acelerómetro
        aName = findViewById(R.id.acc_name);
        aVendor = findViewById(R.id.acc_vendor);
        aVersion = findViewById(R.id.acc_version);
        aMaxRange = findViewById(R.id.acc_max_range);
        aResolution = findViewById(R.id.acc_resolution);
        aPower = findViewById(R.id.acc_power);
        aMinDelay = findViewById(R.id.acc_min_delay);

        // --- Giroscopio
        gx = findViewById(R.id.gyr_x);
        gy = findViewById(R.id.gyr_y);
        gz = findViewById(R.id.gyr_z);
        gEstado = findViewById(R.id.gyr_estado);
        gPrecision = findViewById(R.id.gyr_precision);
        gNoDisponible = findViewById(R.id.gyr_nd);
        // Atributos del giroscopio
        gName = findViewById(R.id.gyr_name);
        gVendor = findViewById(R.id.gyr_vendor);
        gVersion = findViewById(R.id.gyr_version);
        gMaxRange = findViewById(R.id.gyr_max_range);
        gResolution = findViewById(R.id.gyr_resolution);
        gPower = findViewById(R.id.gyr_power);
        gMinDelay = findViewById(R.id.gyr_min_delay);

        // --- Magnetómetro
        mx = findViewById(R.id.mag_x);
        my = findViewById(R.id.mag_y);
        mz = findViewById(R.id.mag_z);
        mEstado = findViewById(R.id.mag_estado);
        mPrecision = findViewById(R.id.mag_precision);
        mNoDisponible = findViewById(R.id.mag_nd);
        // Atributos del magnetómetro
        mName = findViewById(R.id.mag_name);
        mVendor = findViewById(R.id.mag_vendor);
        mVersion = findViewById(R.id.mag_version);
        mMaxRange = findViewById(R.id.mag_max_range);
        mResolution = findViewById(R.id.mag_resolution);
        mPower = findViewById(R.id.mag_power);
        mMinDelay = findViewById(R.id.mag_min_delay);

        // Obtener sensores
        sAcelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        sGiroscopio   = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        sMagnetometro = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        // Mostrar aviso si faltan sensores y actualizar atributos
        checkSensorAvailability(sAcelerometro, aNoDisponible);
        checkSensorAvailability(sGiroscopio, gNoDisponible);
        checkSensorAvailability(sMagnetometro, mNoDisponible);

        // Actualizar atributos de sensores
        updateSensorAttributes(sAcelerometro, "acc");
        updateSensorAttributes(sGiroscopio, "gyr");
        updateSensorAttributes(sMagnetometro, "mag");
    }

    private void checkSensorAvailability(Sensor sensor, TextView ndView) {
        if (sensor == null) {
            ndView.setVisibility(View.VISIBLE);
        } else {
            ndView.setVisibility(View.GONE);
        }
    }

    private void updateSensorAttributes(Sensor sensor, String prefix) {
        if (sensor == null) return;

        TextView name, vendor, version, maxRange, resolution, power, minDelay;

        if (prefix.equals("acc")) {
            name = aName; vendor = aVendor; version = aVersion; maxRange = aMaxRange;
            resolution = aResolution; power = aPower; minDelay = aMinDelay;
        } else if (prefix.equals("gyr")) {
            name = gName; vendor = gVendor; version = gVersion; maxRange = gMaxRange;
            resolution = gResolution; power = gPower; minDelay = gMinDelay;
        } else if (prefix.equals("mag")) {
            name = mName; vendor = mVendor; version = mVersion; maxRange = mMaxRange;
            resolution = mResolution; power = mPower; minDelay = mMinDelay;
        } else {
            return;
        }

        // Actualizar atributos usando strings con formato
        name.setText(getString(R.string.sensor_name, sensor.getName()));
        vendor.setText(getString(R.string.sensor_vendor, sensor.getVendor()));
        version.setText(getString(R.string.sensor_version, sensor.getVersion()));
        maxRange.setText(getString(R.string.sensor_max_range, sensor.getMaximumRange()));
        resolution.setText(getString(R.string.sensor_resolution, sensor.getResolution()));
        power.setText(getString(R.string.sensor_power, sensor.getPower()));
        minDelay.setText(getString(R.string.sensor_min_delay, sensor.getMinDelay()));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sAcelerometro != null)
            sensorManager.registerListener(this, sAcelerometro, SensorManager.SENSOR_DELAY_UI);
        if (sGiroscopio != null)
            sensorManager.registerListener(this, sGiroscopio, SensorManager.SENSOR_DELAY_UI);
        if (sMagnetometro != null)
            sensorManager.registerListener(this, sMagnetometro, SensorManager.SENSOR_DELAY_UI);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        int type = event.sensor.getType();
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        if (type == Sensor.TYPE_ACCELEROMETER) {
            ax.setText(getString(R.string.acc_x_format, x));
            ay.setText(getString(R.string.acc_y_format, y));
            az.setText(getString(R.string.acc_z_format, z));

            double magnitud = Math.sqrt(x * x + y * y + z * z);
            if (magnitud > 11) {
                aEstado.setText("¡Demasiado movimiento!");
            } else if (magnitud < 9) {
                aEstado.setText("Inclinación detectada");
            } else {
                aEstado.setText("Estable");
            }

        } else if (type == Sensor.TYPE_GYROSCOPE) {
            gx.setText(getString(R.string.gyr_x_format, x));
            gy.setText(getString(R.string.gyr_y_format, y));
            gz.setText(getString(R.string.gyr_z_format, z));

            double rot = Math.sqrt(x * x + y * y + z * z);
            if (rot > 2) {
                gEstado.setText("Rotación rápida");
            } else if (rot > 0.3) {
                gEstado.setText("Rotación moderada");
            } else {
                gEstado.setText("Sin movimiento notable");
            }

        } else if (type == Sensor.TYPE_MAGNETIC_FIELD) {
            mx.setText(getString(R.string.mag_x_format, x));
            my.setText(getString(R.string.mag_y_format, y));
            mz.setText(getString(R.string.mag_z_format, z));

            double campo = Math.sqrt(x * x + y * y + z * z);
            if (campo > 80) {
                mEstado.setText("Campo magnético fuerte");
            } else if (campo > 30) {
                mEstado.setText("Campo magnético medio");
            } else {
                mEstado.setText("Campo magnético débil");
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        String texto;
        switch (accuracy) {
            case SensorManager.SENSOR_STATUS_UNRELIABLE:
                texto = "Precisión baja";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_LOW:
                texto = "Precisión media-baja";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_MEDIUM:
                texto = "Precisión media";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_HIGH:
                texto = "Precisión alta";
                break;
            default:
                texto = "Precisión desconocida";
        }

        if (sensor.getType() == Sensor.TYPE_ACCELEROMETER)
            aPrecision.setText(texto);
        else if (sensor.getType() == Sensor.TYPE_GYROSCOPE)
            gPrecision.setText(texto);
        else if (sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD)
            mPrecision.setText(texto);
    }
}

package com.example.recuperatorioparcial_tobaresblas.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;


import com.example.recuperatorioparcial_tobaresblas.R;

import java.text.DecimalFormat;
import java.util.Locale;
public class CambioViewModel extends ViewModel {

    private static final double RATE_DOLAR_A_EURO = 0.92;
    private static final double RATE_EURO_A_DOLAR = 1.0 / RATE_DOLAR_A_EURO;

    private final MutableLiveData<String> resultado = new MutableLiveData<>("");
    private final MutableLiveData<String> mensaje = new MutableLiveData<>();
    private final MutableLiveData<Boolean> dolarInputActivado = new MutableLiveData<>(true);
    // private final MutableLiveData<Boolean> limpiarDolar = new MutableLiveData<>();
    // private final MutableLiveData<Boolean> limpiarEuro = new MutableLiveData<>();

    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    public LiveData<String> getResultado() {
        return resultado;
    }

    public LiveData<String> getMensaje() {
        return mensaje;
    }

    public LiveData<Boolean> getDolarInputActivado() {
        return dolarInputActivado;
    }

    /*public LiveData<Boolean> getLimpiarDolar() {
        return limpiarDolar;
    }

    public LiveData<Boolean> getLimpiarEuro() {
        return limpiarEuro;
    }

    /* Profes: Aqui hice un metodo para que limpie los campos una vez que se apreta el otro rbutton
    y no muestre los dos valores, ya que confunde un poco. Lo comento porque no se si lo que utilizo
    en el MainActivity es considerado Logica.

    public void setDireccion(int radioId) {
        if (radioId == R.id.rbDolaresAEuros) {
            dolarInputActivado.setValue(true);
            limpiarEuro.setValue(true);
        } else if (radioId == R.id.rbEurosADolares) {
            dolarInputActivado.setValue(false);
            limpiarDolar.setValue(true);
        }
    }
    */
    public void setDireccion(int radioId) {
        if (radioId == R.id.rbDolaresAEuros) {
            dolarInputActivado.setValue(true);
        } else if (radioId == R.id.rbEurosADolares) {
            dolarInputActivado.setValue(false);
        } else {
            dolarInputActivado.setValue(true);
        }
    }

    public void convertir(int radioId, String dolarStr, String euroStr) {
        if (radioId == R.id.rbDolaresAEuros) {
            if (dolarStr == null || dolarStr.trim().isEmpty()) {
                mensaje.setValue("Ingrese un monto en dólares");
                return;
            }
            try {
                double monto = Double.parseDouble(dolarStr.trim());
                if (monto <= 0) {
                    mensaje.setValue("Ingrese un monto mayor a 0");
                    return;
                }
                double conv = monto * RATE_DOLAR_A_EURO;
                resultado.setValue(df.format(conv) + " €");
            } catch (NumberFormatException e) {
                mensaje.setValue("Monto en dólares inválido");
            }
            return;
        }

        if (radioId == R.id.rbEurosADolares) {
            if (euroStr == null || euroStr.trim().isEmpty()) {
                mensaje.setValue("Ingrese un monto en euros");
                return;
            }
            try {
                double monto = Double.parseDouble(euroStr.trim());
                if (monto <= 0) {
                    mensaje.setValue("Ingrese un monto mayor a 0");
                    return;
                }
                double conv = monto * RATE_EURO_A_DOLAR;
                resultado.setValue(df.format(conv) + " $");
            } catch (NumberFormatException e) {
                mensaje.setValue("Monto en euros inválido");
            }
            return;
        }

        mensaje.setValue("Seleccione una dirección de conversión");
    }
}


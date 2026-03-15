package com.example.calculator

class FuelCalculator {

    fun calcQWorking(comp: FuelComposition): Double {
        return (339 * comp.C +
                1030 * comp.H -
                108.8 * (comp.O - comp.S) -
                25 * comp.W) / 1000.0
    }

    fun calcQDry(Qr: Double, W: Double): Double {
        return Qr * 100.0 / (100.0 - W)
    }

    fun calcQCombustible(Qr: Double, W: Double, A: Double): Double {
        return Qr * 100.0 / (100.0 - W - A)
    }
}
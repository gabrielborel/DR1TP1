package infnet.edu.br.DR1TP1;

import org.springframework.stereotype.Service;

@Service
public class Dr1Tp1Service {
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("divisão por zero não é permitida");
        }
        return a / b;
    }

    public double power(double a, double b) {
        return Math.pow(a, b);
    }
}

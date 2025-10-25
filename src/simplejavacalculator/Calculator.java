/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import static java.lang.Double.NaN;
import static java.lang.Math.log;
import static java.lang.Math.log10;
import static java.lang.Math.pow;

public class Calculator {

    private static final double PERCENTAGE_DIVISOR = 100.0;
    private static final double DEGREES_IN_RIGHT_ANGLE = 90.0;
    private static final double DEGREES_IN_HALF_CIRCLE = 180.0;

    public enum BiOperatorModes {
        NORMAL, ADD, MINUS, MULTIPLY, DIVIDE, XPOWEROFY
    }

    public enum MonoOperatorModes {
        SQUARE, SQUARE_ROOT, ONE_DIVIDED_BY, COS, SIN, TAN, LOG, RATE, ABS, LN,
    }

    private Double num1;
    private Double num2;
    private BiOperatorModes mode = BiOperatorModes.NORMAL;

    private Double calculateBiImpl() {
        switch (mode) {
            case NORMAL -> {
                return num2;
            }
            case MINUS -> {
                return num1 - num2;
            }
            case ADD -> {
                if (num2 != 0) {
                    return num1 + num2;
                }
                return num1;
            }
            case DIVIDE -> {
                if (num2 == 0) {
                    return NaN;
                }
                return num1 / num2;
            }
            case MULTIPLY -> {
                return num1 * num2;
            }
            case XPOWEROFY -> {
                return pow(num1, num2);
            }

        }

        // never reach
        throw new IllegalArgumentException();
    }

    public Double calculateBi(BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.NORMAL)) {
            num2 = 0.0;
            num1 = num;
            mode = newMode;
            return NaN;
        } else {
            num2 = num;
            num1 = calculateBiImpl();
            mode = newMode;
            return num1;
        }
    }

    public Double calculateEqual(Double num) {
        return calculateBi(BiOperatorModes.NORMAL, num);
    }

    public Double reset() {
        num2 = 0.0;
        num1 = 0.0;
        mode = BiOperatorModes.NORMAL;

        return NaN;
    }

    
    public Double calculateMono(MonoOperatorModes newMode, Double num) {

        switch (newMode) {
            case SQUARE -> {
                return num * num;
            }
            case SQUARE_ROOT -> {
                return Math.sqrt(num);
            }
            case ONE_DIVIDED_BY -> {
                return 1 / num;
            }
            case COS -> {
                return Math.cos(Math.toRadians(num));
            }
            case SIN -> {
                return Math.sin(Math.toRadians(num));
            }
            case TAN -> {
                return calculateTangent(num);
            }
            case LOG -> {
                return log10(num);
            }
            case LN -> {
                return log(num);
            }
            case RATE -> {
                return num / PERCENTAGE_DIVISOR;
            }
            case ABS -> {
                return Math.abs(num);
            }
        }

        // never reach
        throw new IllegalArgumentException();
    }

    private Double calculateTangent(Double num) {
        if (num == 0 || num % DEGREES_IN_HALF_CIRCLE == 0) {
            return 0.0;
        }
        if (num % DEGREES_IN_RIGHT_ANGLE == 0.0 && num % DEGREES_IN_HALF_CIRCLE != 0.0) {
            return NaN;
        }
        return Math.tan(Math.toRadians(num));
    }
}


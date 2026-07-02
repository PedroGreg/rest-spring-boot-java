package br.com.PedroGreg.request.converters;

import br.com.PedroGreg.exception.UnsupportedMathOperationException;
import org.springframework.stereotype.Service;

@Service
public class NumberConverter {
    //General Functions ---------------------------------------------------------------------------------------------
    public static double convertToDouble(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty())
            throw new UnsupportedMathOperationException("Please set a numeric value");;
        String number = strNumber.replace(",", ".");
        return Double.parseDouble(number);
    }

    public static boolean isNumeric(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",", "."); //No brasil ',' para casa decimais, em outros paises '.'
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
    //--------------------------------------------------------------------------------------------- General Functions
}

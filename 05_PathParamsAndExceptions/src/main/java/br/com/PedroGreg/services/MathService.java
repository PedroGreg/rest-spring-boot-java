package br.com.PedroGreg.services;

import br.com.PedroGreg.exception.UnsupportedMathOperationException;
import br.com.PedroGreg.request.converters.NumberConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MathService {
    //SUM ---------------------------------------------------------------------------------------------
    public double sum(String numberOne, String numberTwo){
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return NumberConverter.convertToDouble(numberOne) + NumberConverter.convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- SUM
    //SUB ---------------------------------------------------------------------------------------------
    public double subtraction(String numberOne, String numberTwo){
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return NumberConverter.convertToDouble(numberOne) - NumberConverter.convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- SUB
    //DIV ---------------------------------------------------------------------------------------------
    public double division(String numberOne, String numberTwo){
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return NumberConverter.convertToDouble(numberOne) / NumberConverter.convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- DIV
    //MULT ---------------------------------------------------------------------------------------------
    public double product(String numberOne, String numberTwo){
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return NumberConverter.convertToDouble(numberOne) * NumberConverter.convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- MULT
    //MEDIA ---------------------------------------------------------------------------------------------
    public double mean(String numberOne, String numberTwo){
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return (NumberConverter.convertToDouble(numberOne) + NumberConverter.convertToDouble(numberTwo)) / 2;
    }
    //--------------------------------------------------------------------------------------------- MEDIA
    //QUAD ---------------------------------------------------------------------------------------------
    public double squadroot(String number){
        if(!NumberConverter.isNumeric(number))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return Math.sqrt(NumberConverter.convertToDouble(number));
    }
    //--------------------------------------------------------------------------------------------- QUAD
}

package br.com.PedroGreg.controllers;

import br.com.PedroGreg.exception.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    //SUM ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/sum/3/5
    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    )throws Exception {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- SUM

    //SUB ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/sub/3/5
    @RequestMapping("/sub/{numberOne}/{numberTwo}")
    public double sub(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return convertToDouble(numberOne) - convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- SUB

    //DIV ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/div/3/5
    @RequestMapping("/div/{numberOne}/{numberTwo}")
    public double div(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return convertToDouble(numberOne) / convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- DIV

    //MULT ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/mul/3/5
    @RequestMapping("/mul/{numberOne}/{numberTwo}")
    public double mul(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return convertToDouble(numberOne) * convertToDouble(numberTwo);
    }
    //--------------------------------------------------------------------------------------------- MULT

    //MEDIA ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/med/3/5
    @RequestMapping("/med/{numberOne}/{numberTwo}")
    public double med(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return (convertToDouble(numberOne) + convertToDouble(numberTwo)) / 2;
    }
    //--------------------------------------------------------------------------------------------- MEDIA

    //QUAD ---------------------------------------------------------------------------------------------
    //http://localhost:8080/math/quad/3
    @RequestMapping("/quad/{number}")
    public double quad(
            @PathVariable("number") String number
    ) throws Exception{
        if(!isNumeric(number))
            throw new UnsupportedMathOperationException("Please set a numeric value");
        return Math.sqrt(convertToDouble(number));
    }
    //--------------------------------------------------------------------------------------------- QUAD

    //General Functions ---------------------------------------------------------------------------------------------
    private double convertToDouble(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty())
            throw new UnsupportedMathOperationException("Please set a numeric value");;
        String number = strNumber.replace(",", ".");
        return Double.parseDouble(number);
    }

    private boolean isNumeric(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",", "."); //No brasil ',' para casa decimais, em outros paises '.'
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
    //--------------------------------------------------------------------------------------------- General Functions
}
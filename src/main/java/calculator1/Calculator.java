package calculator1;

public class Calculator {
    public int add(int opG,int opD){
        return opG+opD;
    }
    public int divide(int opG,int opD){
        int res=0;
        try{
            res = opG/opD;
        }catch(ArithmeticException e){
            System.out.println("you cannot divide by 0 ");
        }
        return res;
}
}

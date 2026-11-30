import com.comp1786.bmi.BmiCalculator;
public class BmiCalculatorTest {
 private static int checks;
 static void close(double actual,double expected) { checks++; if(Math.abs(actual-expected)>0.000001)throw new AssertionError(actual+" != "+expected); }
 static void reject(Runnable action) { checks++; try {action.run();}catch(IllegalArgumentException e){return;}throw new AssertionError("Expected rejection"); }
 public static void main(String[] args) {
  close(BmiCalculator.calculate(70,1.75),22.857142857142858);
  close(BmiCalculator.kilograms(100,1),45.359237);
  close(BmiCalculator.metres(70,2),1.778);
  close(BmiCalculator.metres(175,0),1.75);
  close(BmiCalculator.metres(1.75,1),1.75);
  close(BmiCalculator.number(" 1,75 "),1.75);
  for(String s:new String[]{"","abc","NaN","Infinity","-70","1.2.3","1e3"})reject(()->BmiCalculator.number(s));
  reject(()->BmiCalculator.calculate(0,1.75)); reject(()->BmiCalculator.calculate(351,1.75));
  reject(()->BmiCalculator.calculate(70,0)); reject(()->BmiCalculator.calculate(70,2.51));
  reject(()->BmiCalculator.calculate(Double.NaN,1.75));
  close(BmiCalculator.calculate(20,.8),31.25); close(BmiCalculator.calculate(350,2.5),56);
  double[] values={18.4999,18.5,24.9999,25,29.9999,30}; int[] expected={0,1,1,2,2,3};
  for(int i=0;i<values.length;i++)close(BmiCalculator.categoryIndex(values[i]),expected[i]);
  System.out.println("PASS: "+checks+" independent calculation, conversion, input and category boundary checks.");
 }
}

public class TesteCalculadora {
      public static void main(String[] args){
         // var operador de inferência de tipo
         var calc = new Calculadora();
         System.out.println(calc.somar());
         System.out.println(calc.somar(1));
         System.out.println(calc.somar(2,1));
         System.out.println(calc.somar(1, 2, 3));
         int[] v = {1, 2, 3, 4};
         System.out.println(calc.somar(v));
            
         //calc.somar(1, 2);
         //calc.somar(1, 2, 3);
         //int a = 2, b = 3, c = 2;
         //double d1 = 2.5, d2 = 3.7;
         //String s1 = '2', s2 = '3';
         //System.out.println(calc.somar(a, b));
         //System.out.println(calc.somar(c, b, a));
         //System.out.println(calc.somar(d1, d2));
         //soobrecarga pq por mais que sejam 3 métodos diferentes, somar soma 2 int, 3 int e double = sobrecarga
      }   
}
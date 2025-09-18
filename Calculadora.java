public class Calculadora {
   public int somar(int a, int b){
      return a + b;
   }

   // ... var args - método aceitará um número variável de argumenos
   public int somar(int... vetor){
      int ac = 0;
      //for each enhaced for
      for(int aux : vetor){
         ac += aux;
      }
      return ac;
   }

   public int somar(int a, int b, int c){
      return a + b + c;
   }

   public int somar(int a, int b, int c, int d){
      return a + b + c + d;
   }

   public int somar(int a, int b, int c, int d, int e){
      return a + b + c + d + e;
   }

   public double somar(double d1, double d2){
      return d1 + d2;
   }

   public int somar (String a, String b){
      return Integer.parseInt(a) + Integer.parseInt(b);
   }

   public int somar(int a, String b){
      return a + Integer.parseInt(b);
   }

   public int somar(String s, int a){
      // soma sem usar o operador +; chamar função que já faz isso
      return this.somar(a, s);
   }
}
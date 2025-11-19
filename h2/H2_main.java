package h2;

public class H2_main{
    public static void main(String[] args) {
        int n = 11;
        int digits = String.valueOf(n).length();
        int [] myArray = {0,0,0,0,0,0,0,0,0};
        
    String myString = Integer.toString(n);
    Character.getNumericValue(n);
    
    for(int x=0; x<myString.length();x++){
    char t = myString.charAt(x);
    myArray[myArray.length-myString.length()+x] = Character.getNumericValue(t);
    
    }
  
     for (int x = 0; x < myArray.length; x++) {
            System.out.print(myArray[x] + " ");
    
            }
            System.out.println( System.lineSeparator()+ "digits: " + digits);
        }
    }


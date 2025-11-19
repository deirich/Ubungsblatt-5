package h1; 

public class H1_main {
    public static void main(String[] args) {
        int [] myArray = {111,222,333,444,};
        int z = myArray[0];
        int i = myArray [1];
        int a = myArray [2];
        int b =  myArray [3];

        while (z == myArray [0]||z!=myArray[3]) {
            if(z> myArray[3]){
            z--;
            }
            else if(z<myArray[3]){
            z++;
            }
            else if(z==myArray[3]){
                break;
        }
        }

         while (i == myArray [1]||i!=myArray[2]) {
            if(i> myArray[2]){
            i--;
            }
            else if(i<myArray[2]){
            i++;
            }
            else if(i==myArray[2]){
                break;
        }
        }

         while (a == myArray [2]||a!=myArray[1]){
            if(a> myArray[1]){
            a--;
            }
            else if(a<myArray[1]){
            a++;
            }
            else if(a==myArray[1]){
                break;
        }
        }

        while (b == myArray [3]||b!=myArray[0]) {
            if(b> myArray[0]){
            b--;
            }
            else if(b<myArray[0]){
            b++;
            }
            else if(b==myArray[0]){
                break;
            }
        }
        myArray[0] = z;
        myArray[1] = i;
        myArray[2] = a;
        myArray[3] = b;
        
    for (int x = 0; x < myArray.length; x++) {
            System.out.print(myArray[x] + " ");
        }
    }
}


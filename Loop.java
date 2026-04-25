public  class Loop{
    public static void main(String[] args) {
        // For Loop
        for (int i = 1; i <= 5; i++) {
            // if(i==2){
            //     break;
            // }
            // continue statement means that skip this number and continue the loop
            if(i==2){
                continue;
            }
            System.out.println("Iteration: " + i);
        }

        // While Loop
        int count = 1;
        while (count <= 5) {
            System.out.println("Count: " + count);
            count++;
        }

        // Do-While Loop
        int j = 1;
        do {
            System.out.println("Value of j: " + j);
            j++;
        } while (j <= 5);
    }



    }

    
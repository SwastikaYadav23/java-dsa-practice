package a_basics;

public class IfExample {
    public static void main (String []args){

        /*
        if(boolean expression T or F){
           //body
        }
        else
        {
         //do this
        }
         */
        int salary=5000;
        //  if(salary>10000){
        //     salary=salary+10000;
        //}
        // else{
        //   salary =salary+20000;
        // }

        if (salary >10000){
            salary+= 20000;
        }
        else if(salary >30000){
            salary+= 30000;
        }
        else{
            salary+= 40000;
        }
        System.out.println(salary);
    }
}

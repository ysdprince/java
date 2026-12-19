package Arrays;
import java.util.*;
public class menu_bar {
    public static String linear_search(String arrays[],String key){
    for(int i=0; i<arrays.length;i++){
        if(arrays[i]==key){
            return "found";
        }
    }
    return "not FOund";
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String menu[]={" Dosa " , " Chole bhature " , " Momos "};
        System.out.print("Enter element to search: ");
        String key=sc.nextLine();
        String index=linear_search(menu,key);
        if(index == "not FOund"){
            System.out.println("The Searching key is not found... ");
        }else{
            System.out.println("The Searching key if founded on index : " + index);
        }
    }

    // 
}


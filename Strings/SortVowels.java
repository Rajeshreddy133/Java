import java.util.*;
public class SortVowels {
    static boolean isVowel(char ch){
        ch=Character.toLowerCase(ch);
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ? true:false;
    }
    public static String sortVowels(String s){
        List<Character>list=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(isVowel(ch)){
                list.add(ch);
            }
        }
        Collections.sort(list);
        int i=0;
        for(char ch:s.toCharArray()){
            if(isVowel(ch)){
                sb.append(list.get(i));
                i++;
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(sortVowels(s));
    }
}

public class LongestString {
    public static void main(String[] args){
        String st="I love to code in java programming";
        String[] words=st.split(" ");
        String longest=words[0];
        for (int i = 1; i < words.length; i++) {
            if(words[i].length()>longest.length()){
                longest=words[i];
            }
        }
        System.out.println(longest);
    }
}